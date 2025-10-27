package com.example.demowebflux.service.impl;

import com.example.demowebflux.dto.response.ProductResponse;
import com.example.demowebflux.dto.request.CreateProductRequest;
import com.example.demowebflux.dto.request.SearchProductFilterRequest;
import com.example.demowebflux.exception.CustomErrorException;
import com.example.demowebflux.model.Product;
import com.example.demowebflux.repository.ProductRepository;
import com.example.demowebflux.service.ProductService;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.r2dbc.core.R2dbcEntityTemplate;
import org.springframework.data.relational.core.query.Criteria;
import org.springframework.data.relational.core.query.Query;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private R2dbcEntityTemplate template;
    @Override
    public Mono<ProductResponse> createProduct(CreateProductRequest productRequest, String username) {
        return this.existsByProductNumber(productRequest.productNumber()).flatMap(exists -> {
            if (!exists) {
                Product product = Product.builder()
                        .productNumber(productRequest.productNumber())
                        .productName(productRequest.productName())
                        .productType(productRequest.productType())
                        .price(Double.parseDouble(productRequest.price()))
                        .createBy(username)
                        .createAt(LocalDateTime.now())
                        .updateBy(username)
                        .updateAt(LocalDateTime.now())
                        .build();
                return productRepository.save(product).map(ProductResponse::from);
            } else {
                return Mono.error(new CustomErrorException("Product already exists."));
            }
        });
    }

    @Override
    public Flux<ProductResponse> searchProduct(SearchProductFilterRequest filterRequest) {
        List<Criteria> parts = new ArrayList<>();

        if (StringUtils.isNotBlank(filterRequest.productNumber())) {
            parts.add(Criteria.where("product_number").is(filterRequest.productNumber()));
        }
        if (StringUtils.isNotBlank(filterRequest.productName())) {
            parts.add(Criteria.where("Product_name").like("%"+ filterRequest.productName() +"%"));
        }
        if (StringUtils.isNotBlank(filterRequest.productType())) {
            parts.add(Criteria.where("product_type").is(filterRequest.productType()));
        }
        if (StringUtils.isNotBlank(filterRequest.price())) {
            parts.add(Criteria.where("price").lessThan(filterRequest.price()));
        }

        // รวมเงื่อนไขทั้งหมดด้วย AND
        Criteria criteria = parts.isEmpty()
                ? Criteria.empty()
                : parts.stream().reduce(Criteria::and).orElse(Criteria.empty());

        Query query = Query.query(criteria)
                .sort(Sort.by(Sort.Direction.DESC, "create_at"))
                .limit(filterRequest.pagination().size())
                .offset((long) filterRequest.pagination().page() * filterRequest.pagination().size());

        return template.select(query, Product.class).map(ProductResponse::from);
    }

    @Override
    public Mono<String> generateProductNumber() {
        return Mono.just(UUID.randomUUID().toString());
    }

    private Mono<Boolean> existsByProductNumber(String productNumber) {
        return productRepository.findByProductNumber(productNumber).hasElement();
    }
}

package com.example.demowebflux.service.impl;

import com.example.demowebflux.dto.request.CreateCustomerRequest;
import com.example.demowebflux.dto.CustomerFilter;
import com.example.demowebflux.dto.response.CustomerResponse;
import com.example.demowebflux.exception.NotFoundException;
import com.example.demowebflux.model.Customer;
import com.example.demowebflux.repository.CustomerRepository;
import com.example.demowebflux.service.CustomerService;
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

@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private R2dbcEntityTemplate template;

    @Override
    public Mono<Customer> create(CreateCustomerRequest request, String username) {
        Customer customer = Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .mobileNo(request.mobileNo())
                .address(request.address())
                .active(true)
                .createBy(username)
                .createAt(LocalDateTime.now())
                .build();
        System.out.println(customer);
        return customerRepository.save(customer);

//        return template.selectOne(Query.query(
//                Criteria.where("firstName").is(request.firstName())
//                        .and(Criteria.where("lastName").is(request.lastName()))), Customer.class)
//                .flatMap(customer -> {
//                    if (null == customer) {
//                        customer = Customer.builder()
//                                .firstName(request.firstName())
//                                .lastName(request.lastName())
//                                .email(request.email())
//                                .mobileNo(request.mobileNo())
//                                .address(request.address())
//                                .active(true)
//                                .createBy("Admin")
//                                .createAt(LocalDateTime.now())
//                                .build();
//                    } else {
//                        customer.setEmail(request.email());
//                        customer.setMobileNo(request.mobileNo());
//                        customer.setCreateBy("Admin");
//                        customer.setCreateAt(LocalDateTime.now());
//                    }
//                    return customerRepository.save(customer);
//                });
    }

    @Override
    public Mono<Customer> getCustomer(Long id) {
        return customerRepository.findById(id)
                .switchIfEmpty(Mono.error(new NotFoundException("Customer not found.")));
    }

    @Override
    public Flux<CustomerResponse> searchCustomer(CustomerFilter f) {
        List<Criteria> parts = new ArrayList<>();

        if (StringUtils.isNotBlank(f.firstName())) {
            parts.add(Criteria.where("first_name").like("%"+ f.firstName().trim() +"%"));
        }
        if (StringUtils.isNotBlank(f.lastName())) {
            parts.add(Criteria.where("last_name").like("%"+ f.lastName().trim() +"%"));
        }
        if (StringUtils.isNotBlank(f.email())) {
            parts.add(Criteria.where("email").is(f.email()));
        }
        if (StringUtils.isNotBlank(f.mobileNo())) {
            parts.add(Criteria.where("mobile_no").is(f.mobileNo()));
        }
        if (null != f.active()) {
            boolean isActive = f.active().equals(1);
            parts.add(Criteria.where("active").is(isActive));
        }

        // รวมเงื่อนไขทั้งหมดด้วย AND
        Criteria criteria = parts.isEmpty()
                ? Criteria.empty()
                : parts.stream().reduce(Criteria::and).orElse(Criteria.empty());

        Query q = Query.query(criteria)
                .sort(Sort.by(Sort.Direction.DESC, "id","create_at"))
                .limit(f.pagination().size())
                .offset((long) f.pagination().page() * f.pagination().size());

        return template.select(q, Customer.class).map(CustomerResponse::from);
    }
}

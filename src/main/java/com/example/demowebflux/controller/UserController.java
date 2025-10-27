package com.example.demowebflux.controller;

import com.example.demowebflux.dto.CreateUserRequest;
import com.example.demowebflux.model.User;
import com.example.demowebflux.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
    private UserService userService;

//	@GetMapping("/findAll")
//    public Flux<User> getAllArticles() {
//       return articleService.findAllArticles();
//    }

    @PostMapping("/create")
    public Mono<ResponseEntity<User>> createNewUser(@RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping("/{name}")
    public Mono<ResponseEntity<User>> getArticleById(@PathVariable String name) {
        return userService.getUserByName(name)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build())
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)));
    }

//    @GetMapping("/{author}")
//    public Flux<ResponseEntity<User>> getArticleByAuthor(@PathVariable String author) {
//       return articleService.findByAuthor(author)
//             .map(article -> ResponseEntity.ok(article))
//             .defaultIfEmpty(ResponseEntity.notFound().build());
//    }
//
//    @PutMapping("/update/{id}")
//    public Mono<ResponseEntity<User>> updateArticle(@PathVariable Integer articleId,
//                                                    @RequestBody User article) {
//       return articleService.findOneArticle(articleId)
//             .flatMap(existingArticle -> {
//                  existingArticle.setTitle(article.getTitle());
//                  existingArticle.setContent(article.getContent());
//                  existingArticle.setAuthor(article.getAuthor());
//                  existingArticle.setPublishedAt(article.getPublishedAt());
//                  return articleService.saveArticle(existingArticle);
//             })
//            .map(updatedArticle -> new ResponseEntity<>(updatedArticle, HttpStatus.OK))
//            .defaultIfEmpty(new ResponseEntity<>(HttpStatus.NOT_FOUND));
//    }
//
//    @DeleteMapping("/delete/{id}")
//    public Mono<ResponseEntity<Void>> deleteArticle(@PathVariable Integer articleId) {
//       return articleService.deleteArticle(articleId)
//             .then(Mono.just(new ResponseEntity<Void>(HttpStatus.OK)))
//             .onErrorResume(error -> Mono.just(new ResponseEntity<Void>(HttpStatus.NOT_FOUND)));
//    }
}

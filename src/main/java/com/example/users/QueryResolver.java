package com.example.users;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.*;
@Controller
public class QueryResolver {
 private final UserRepository repository;
 public QueryResolver(UserRepository repository){this.repository=repository;}
 @QueryMapping public User getUser(@Argument("id") Long id){return repository.findById(id).orElse(null);}
}

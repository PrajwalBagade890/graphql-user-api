package com.example.users;
import java.util.Locale;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.dao.DataIntegrityViolationException;
@Controller
public class MutationResolver {
 private final UserRepository repository;
 public MutationResolver(UserRepository repository){this.repository=repository;}
 @MutationMapping public User createUser(@Argument("name") String name,@Argument("email") String email){
  name=name.trim(); email=email.trim().toLowerCase(Locale.ROOT);
  if(name.isEmpty() || name.length()>100) throw new IllegalArgumentException("Name must contain 1 to 100 characters");
  if(email.length()>254 || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) throw new IllegalArgumentException("Invalid email address");
  if(repository.existsByEmail(email)) throw new IllegalArgumentException("Email already exists");
  try { return repository.saveAndFlush(new User(name,email)); } catch(DataIntegrityViolationException e){throw new IllegalArgumentException("Email already exists");}
 }
}

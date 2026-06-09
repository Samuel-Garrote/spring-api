package com.Samuel.spring_api.repository;

import com.Samuel.spring_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface UserRepository extends JpaRepository<User, Long> {
//personalizamos el repositorio
  List<User> findByName(String name);
  // Query manual en JPQL
  @Query("SELECT u FROM User u WHERE u.age > :age")
  List<User> findUsersOlderThan(int age);
}
package com.emsi.demothymeleaf.repository;

import com.emsi.demothymeleaf.domain.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
}

package com.csm.registration.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.csm.registration.model.User;

public interface UserRepository extends JpaRepository<User, Long> { }

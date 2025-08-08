package com.sibinix.dev.ecom.module_user.repository;

import com.sibinix.dev.ecom.module_user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepsitory extends JpaRepository<User,Long> {
}

package com.cibertec.springcloud.msvc_users.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cibertec.springcloud.msvc_users.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {
}

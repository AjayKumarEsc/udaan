package org.wings.udaan.repository;

import org.apache.catalina.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.wings.udaan.entity.Users;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<Users, Long> {

    List<Users> findByEmail(String email);
}
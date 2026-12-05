package com.Security1.practise1.repo;


import com.Security1.practise1.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
Users findByName(String username);
}

package com.example.SpringBootProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SpringBootProject.bean.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account,Integer> {

}

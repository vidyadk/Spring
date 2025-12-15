package com.example.SpringBootProject.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringBootProject.Repository.AccountRepository;
import com.example.SpringBootProject.bean.Account;

@Service
public class AccountService {
	
	@Autowired
	private AccountRepository acctRepo;

	public Optional<Account> findbyId(int id) {
		return acctRepo.findById(id);
	}

	public List<Account> findAll() {
		
		return acctRepo.findAll();
	}

	public void save(Account account) {
		
		acctRepo.save(account);
	}

	

	public void deleteById(Integer id) {
		acctRepo.deleteById(id);
		
	}

	public void delete(Integer id) {
		acctRepo.deleteById(id);
	}

	

	

}

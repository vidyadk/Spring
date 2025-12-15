package com.example.SpringBootProject.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBootProject.Exception.UserNotFoundException;
import com.example.SpringBootProject.Service.AccountService;
import com.example.SpringBootProject.bean.Account;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	
	/*
	 * private Map<Integer, Account> map = Map.of(1,new
	 * Account("Ram","ram123","ram@gmail.com","active"), + 2, new
	 * Account("sam","sam123","sam@gmail.com","active"));
	 */
	@Autowired
	private AccountService acctService;
	
	@GetMapping(value = "/{id}")
    public Optional<Account> getAccount(@PathVariable(name="id") int id){
    		return acctService.findbyId(id);
}
	
	@GetMapping
    public List<Account> getAccounts(){
    		return (List<Account>) acctService.findAll();
}
	
	@PostMapping(value = "/create")
	public ResponseEntity<Account> createAccount(@RequestBody Account account) {
		acctService.save(account);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(account);
		
	}
	
	@PutMapping(value = "/update")
	public ResponseEntity updateAccount(@RequestBody Account account) throws UserNotFoundException{
		Optional<Account> byId = acctService.findbyId(account.getId());
		if(byId.isPresent()) {
			acctService.save(account);
		    return ResponseEntity.status(HttpStatus.OK).body(account);
		}
		else {
			//return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(null);
			throw new UserNotFoundException();
		}
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity deleteAccount(@PathVariable Integer id){
		acctService.delete(id);
		return ResponseEntity.status(HttpStatus.OK).body(null);
		}
	}


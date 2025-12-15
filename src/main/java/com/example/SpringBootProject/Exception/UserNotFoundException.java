package com.example.SpringBootProject.Exception;

public class UserNotFoundException extends Exception{
	
	public UserNotFoundException() {
		super("User not Found");
	}

}

package Services;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import dbTable.Email;
import dbTable.User;
import dbTable.UserType;
import repository.UserRepo;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



public class Services {
	
	UserRepo userRepo;
	private static List<User> UserList;
	
	public Services() {
		super();
		// Auto-generated constructor stub
	}
	
	
	public List<User> getUsers() {
		return (List<User>) userRepo.findAll();
	}

	public void addUser(User newUser) {
		userRepo.save(newUser);
	}
	
	public Optional<User> findByID(Long id) {
		 return userRepo.findById(id);
	}
	
	public void deleteUser(Long id) {
		Optional<User> user2 = userRepo.findById(id);
		userRepo.delete(user2);
	}
	
	public Optional<User> findByEmail(String email) {
		return userRepo.findByEmail(email);
	}

}

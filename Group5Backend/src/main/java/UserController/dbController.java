package UserController;

import java.util.ArrayList;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
 
import Services.Services;
import dbTable.User;
import repository.UserRepo;
@RestController
public class dbController {
	
	@Autowired
	private UserRepo userRepo;
	
	@Autowired

	
	
	@GetMapping("/getAllUsers")
	public ResponseEntity<List<User>> getAllUser()
	{
		try 
		{
			List<User> UserList =new ArrayList<>();
			userRepo.findAll().forEach(UserList::add);
			
			if(UserList.isEmpty()) 
			{
				return new ResponseEntity<>(UserList, HttpStatus.NO_CONTENT);
			}
			return new ResponseEntity<>(HttpStatus.OK);
		}
		catch(Exception e) 
		{
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		
	}
	
	@GetMapping("/getUserById/{id}")
	public  ResponseEntity<User> getUser(@PathVariable (value ="id") Long id)
	{
		Optional<User> user1 = userRepo.findById(id);
		if (user1.isPresent())
		{
			return new ResponseEntity<>(user1.get(), HttpStatus.OK);

			}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	@GetMapping("/getUserById/{email}")
	public  ResponseEntity<User> getUserByEmail(@PathVariable (value ="email") String email)
	{
		Optional<User> user1 = userRepo.findByEmail(email);
		if (user1.isPresent())
		{
			return new ResponseEntity<>(user1.get(), HttpStatus.OK);

			}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	
	@PutMapping ("/UpdateUserById/{id}")
	public ResponseEntity<User> UpdateUserById (@PathVariable (value ="id") Long id, @RequestBody User NewUser) 
	{
		Optional<User> OldUser = userRepo.findById(id);
		if (OldUser.isPresent())
		{
			User UpdatedUser = OldUser.get();
			UpdatedUser.setEmail(NewUser.getEmail());
			UpdatedUser.setfirstName(NewUser.getfirstName());
			UpdatedUser.setlastName(NewUser.getlastName());
			UpdatedUser.setId(NewUser.getId());
			UpdatedUser.setPassword(NewUser.getPassword());
			UpdatedUser.setUserType(NewUser.getUserType());
			
			User UserObject = userRepo.save(UpdatedUser);
			
			return new ResponseEntity<>(UserObject, HttpStatus.OK);

			}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);

	}
	
	@DeleteMapping ("/DeleteUserById/{id}")
	public ResponseEntity<User> deleteUserById(@PathVariable(value ="id") Long id) 
	{
		userRepo.deleteById(id);
		return new ResponseEntity<>( HttpStatus.OK);
	}
	
	@PostMapping ("/CreateUser")
	public ResponseEntity<User>createUser(@RequestBody User user) 
	{
		User UserObject = userRepo.save(user);
		
		return new ResponseEntity<>(UserObject, HttpStatus.OK);
	}

}

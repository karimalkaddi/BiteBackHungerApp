package RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import DataTransferObject.DataTransfer;
import Tables.UserTable;
import jakarta.validation.Valid;
import services.UserService;

@RestController
@RequestMapping("/NormalUsers")
public class UserController {
    @Autowired
	UserService userService;
    
        @Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    // Get All Users
    @GetMapping("/AllUsers")
    public List<UserTable> getUsers() {
        return userService.getUsers();
    }


    //Post a User
	@PostMapping("/AddUser")
    public ResponseEntity<?> addUser(@Valid @RequestBody DataTransfer data, BindingResult result) {
        // ✅ Handle Validation Errors from the Model
        
        if (result.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError error : result.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        // ✅ Hash Password using Bcrypt
        String encryptedPassword = passwordEncoder.encode(data.getPassword());
        System.out.println("Encrypted Password: " + encryptedPassword); // Debugging Log


        // ✅ Create User Object
        UserTable newUser = new UserTable(data.getName(), data.getEmail(), encryptedPassword, data.getUserType());

        try {
            // ✅ Try Saving User
            userService.addUser(newUser);
            return ResponseEntity.status(201).body(Optional.of(newUser));
        } catch (DataIntegrityViolationException ex) {
            // ✅ Handle Unique Constraint Violation (Duplicate Email)
            return ResponseEntity.badRequest().body(Map.of("error", "Email already exists. Please use a different email."));
        } catch (Exception ex) {
            // ✅ Handle Other Unexpected Exceptions
            return ResponseEntity.internalServerError().body(Map.of("error", "Something went wrong. Please try again."));
        }

	}
    
    
    //Get User by ID
    @GetMapping("/{id}")
    public ResponseEntity<UserTable>getUserById(@PathVariable(value = "id") long id) {
    	Optional<UserTable> user1 = userService.findByID(id);
		if (user1.isPresent())
		{
			return new ResponseEntity<>(user1.get(), HttpStatus.OK);

			}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    
    //Delete a User by ID
    @DeleteMapping("/Delete/{id}")
    public ResponseEntity<UserTable>  deleteUser(@PathVariable(value = "id") long id) {
        userService.deleteUser(id);
        String Deleted = "User Deleted"; 
        return new ResponseEntity<>( HttpStatus.OK);
    }
    
    //Get User by Email
    @PostMapping("/findByEmail")
    public ResponseEntity<String> getUserByEmail(@RequestBody DataTransfer data) {
        if (data.getEmail() == null || data.getPassword() == null) {
            return ResponseEntity.badRequest().body("Email and password are required");
        }

        // ✅ Fetch user by email
        UserTable user = userService.findByEmail(data.getEmail());
		var paswrd =  user.getPassword();

		System.out.println("stored Password : " + paswrd);

        if (user != null) {
            System.out.println("Entered Password: " + data.getPassword());
            System.out.println("Stored Encrypted Password: " + user.getPassword());
 
	
			boolean isMatch = passwordEncoder.matches(data.getPassword(), user.getPassword());
			System.out.println("Password Match Result: " + isMatch);

            if (isMatch) {
                return new ResponseEntity<>("Login Successful!", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Invalid Credentials", HttpStatus.UNAUTHORIZED);
            }
        }
        return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
    }


    @PutMapping ("/Update/{email}")
	public ResponseEntity<UserTable> UpdateUserByEmail (@PathVariable (value ="email") String email, @RequestBody UserTable NewUser) 
	{
		Optional<UserTable> OldUser = Optional.ofNullable(userService.findByEmail(email));
		if (OldUser.isPresent())
		{
			UserTable UpdatedUser = OldUser.get();
			UpdatedUser.setEmail(NewUser.getEmail());
			UpdatedUser.setName(NewUser.getName());
			UpdatedUser.setPassword(NewUser.getPassword());
			
			UserTable UserObject = userService.save(UpdatedUser);
			
			return new ResponseEntity<>(UserObject, HttpStatus.OK);

			}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);

	}
   
}

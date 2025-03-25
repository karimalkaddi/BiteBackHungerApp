package RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import Utils.HashUtil;
import jakarta.validation.Valid;
import services.UserService;

@RestController
@RequestMapping("/NormalUsers")
public class UserController {
    @Autowired
	UserService userService;
    
    // Get All Users
    @GetMapping("/AllUsers")
    public List<UserTable> getUsers() {
        return userService.getUsers();
    }


    //Post a User
	// Post a User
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

        // ✅ Hash Password
        String hashedPassword = HashUtil.hashPassword(data.getPassword());

        // ✅ Create User Object
        UserTable newUser = new UserTable(data.getName(), data.getEmail(), hashedPassword, data.getUserType());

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
    @GetMapping("/findByEmail/{email}")
	public ResponseEntity<?> getUserByEmail(@PathVariable(value = "email") String email) {
		if (email == null || email.trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("error", "Email is required"));
		}
	
		// ✅ Check if the user exists
		Optional<UserTable> user = Optional.ofNullable(userService.findByEmail(email));
	
		if (user.isPresent()) {
			return ResponseEntity.ok(user.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "User not found with this email"));
		}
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

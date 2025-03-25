package RestController;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Map;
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

import DataTransferObject.DTORestaurants;
import Tables.RestaurantTable;
import Utils.HashUtil;
import jakarta.validation.Valid;
import services.RestaurantServices;

@RestController
@RequestMapping("/Restaurant")
public class RestaurantController {
    @Autowired
	RestaurantServices restaurantService;
    
    // Get All Users
    @GetMapping("/AllUsers")
    public List<RestaurantTable> getUsers() {
        return restaurantService.getUsers();
    }


@PostMapping("/AddUser")
public ResponseEntity<?> addUser(@Valid @RequestBody DTORestaurants data, BindingResult result) {

    // ✅ Check for Validation Errors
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
    RestaurantTable newUser = new RestaurantTable(data.getName(), data.getEmail(), hashedPassword, data.getUserType());

    try {
        // ✅ Try Saving User
        restaurantService.addUser(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(Optional.of(newUser));
    } catch (DataIntegrityViolationException ex) {
        // ✅ Handle Unique Constraint Violation (Duplicate Email)
        return ResponseEntity.badRequest().body(Map.of("error", "Email already exists. Please use a different email."));
    } catch (Exception ex) {
        // ✅ Handle Other Unexpected Exceptions
        return ResponseEntity.internalServerError().body(Map.of("error", "Something went wrong. Please try again."));
    }
}
    
    //Get User by ID
    @GetMapping("/id/{id}")
    public ResponseEntity<RestaurantTable>getUserById(@PathVariable(value = "id") long id) {
    	Optional<RestaurantTable> user1 = restaurantService.findByID(id);
		if (user1.isPresent())
		{
			return new ResponseEntity<>(user1.get(), HttpStatus.OK);

			}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    
    //Delete a User by ID
    @DeleteMapping("/id/{id}")
    public ResponseEntity<RestaurantTable>  deleteUser(@PathVariable(value = "id") long id) {
    	restaurantService.deleteUser(id);
        String Deleted = "User Deleted"; 
        return new ResponseEntity<>( HttpStatus.OK);
    }
    
	@GetMapping("/email/{email}")
	public ResponseEntity<?> getUserByEmail(@PathVariable(value = "email") String email) {
	
		// ✅ Check if email is empty
		if (email == null || email.trim().isEmpty()) {
			return ResponseEntity.badRequest().body(Map.of("error", "Email is required"));
		}
	
		// ✅ Check if user exists
		Optional<RestaurantTable> user = Optional.ofNullable(restaurantService.findByEmail(email));
	
		if (user.isPresent()) {
			return ResponseEntity.ok(user.get());
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "User not found with this email"));
		}
	}

    @PutMapping ("/Update/{email}")
	public ResponseEntity<RestaurantTable> UpdateUserByEmail (@PathVariable (value ="email") String email, @RequestBody RestaurantTable NewUser) 
	{
		Optional<RestaurantTable> OldUser = Optional.ofNullable(restaurantService.findByEmail(email));
		if (OldUser.isPresent())
		{
			RestaurantTable UpdatedUser = OldUser.get();
			UpdatedUser.setEmail(NewUser.getEmail());
			UpdatedUser.setName(NewUser.getName());
			UpdatedUser.setPassword(NewUser.getPassword());
			
			RestaurantTable UserObject = restaurantService.save(UpdatedUser);
			
			return new ResponseEntity<>(UserObject, HttpStatus.OK);

			}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);

	}
   
}

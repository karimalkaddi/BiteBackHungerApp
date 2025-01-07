package repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import dbTable.User;

@Repository
	public interface  UserRepo extends JpaRepository<User,Long>{
		User findByID(int id);
		
		  long count();

		  void delete(User entity);

		  boolean exists(User id);
		
		  @Query
		  ("select u from User u where u.firstname = :firstname or u.lastname = :lastname")
		  User findByLastnameOrFirstname(@Param("lastname") String lastname,
		                                 @Param("firstname") String firstname);

		Optional<User> findByEmail(String email);

		void delete(Optional<User> user2);


		}

	

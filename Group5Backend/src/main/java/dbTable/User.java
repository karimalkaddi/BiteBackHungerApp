package dbTable;

import java.io.Serializable;
import java.util.Date;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;




	// User Table class
	@Entity
	@Table(name = "User")
	@EntityListeners(AuditingEntityListener.class)
	public class User implements Serializable {
		private static final long serialVersionUID = 1;

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id;
		
		@NotBlank
		String firstname;
		
		@NotBlank
		String lastname;
		
		@NotBlank
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(unique=true)
		String email;
		
		@NotBlank
		String password;
		
		@Enumerated(EnumType.STRING) // Stores the enum as a string in the database
		@Column(nullable = false)
		UserType userType;
		
		@Column(nullable = false, updatable = false)
		@Temporal(TemporalType.TIMESTAMP)
		@CreatedDate
		private Date createdAt;
	
		 
		 public User(String firstname,String lastname, String email, String password, UserType userType, long id) {
			super();
			this.id = id;
			this.firstname = firstname;
			this.lastname = lastname;
			this.email = email;
			this.password = password;
			this.userType = userType;
		}
		
		


		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}


		public String getfirstName() {
			return firstname;
		}


		public void setfirstName(String firstname) {
			this.firstname = firstname;
		}

		public String getlastName() {
			return lastname;
		}


		public void setlastName(String lastname) {
			this.lastname = lastname;
		}


		public String getPassword() {
			return password;
		}


		public void setPassword(String password) {
			this.password = password;
		}


		public UserType getUserType() {
			return userType;
		}


		public void setUserType(UserType userType) {
			this.userType = userType;
		}



		@Override
		public String toString() {
			return "User [id=" + id + ", first name=" + firstname +  ", last name=" + lastname+", email=" + email + ", password=" + password + ", userType="
					+ userType + "]";
		}
		
		
	}


package dbTable;

import java.io.Serializable;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;




	// User class
	@Entity
	@Table(name = "Email")
	@EntityListeners(AuditingEntityListener.class)
	public class Email implements Serializable {
		private static final long serialVersionUID = 1L;

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(unique=true)
		String email;
		
		@NotBlank
		String firstname;
		
		@NotBlank
		String lastname;
		
		@NotBlank
		String password;
		
		@OneToOne(mappedBy = "Email")
		private User user;
		
		
		 public Email(String email, String firstname,String lastname, String password) {
			super();
			this.firstname = firstname;
			this.lastname = lastname;
			this.email = email;
			this.password = password;
		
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

		@Override
		public String toString() {
			return "User [email=" + email + ", first name=" + firstname +  ", last name=" + lastname+ ", password=" + password + ", userType="
					+ "]";
		}
		
		
	}


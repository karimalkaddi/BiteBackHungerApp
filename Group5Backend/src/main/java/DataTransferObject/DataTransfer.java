package DataTransferObject;

import dbTable.UserType;

public class DataTransfer {
	String name;
	String email;
	String password;
	UserType userType;
	
	public DataTransfer(String name, String email, String password, Boolean buyer, Boolean seller) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.userType = convertType(buyer,seller);
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


	public UserType getUserType() {
		return userType;
	}

	public void setUserType(UserType userType) {
		this.userType = userType;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserType convertType(Boolean User, Boolean Business) {

		
		if(User==true && Business==false)
			return UserType.USER;
		
		if(User == false && Business== true)
			return UserType.BUSINESS;
		return userType;
	
		
		
	}
}

//package com.primedrive.bean;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "users")
//public class User {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//    @Column(name = "first_name", length = 50)
//    private String firstName;
//    @Column(name = "last_name",length = 50)
//    private String lastName;
//    @Column(name = "email",length = 100)
//    private String email;
//    @Column(name = "password",length = 255)
//    private String password;
//    @Column(name = "contact",length = 15)
//    private String contact;
//    @Column(name = "street", length = 100)
//
//    private String street;
//    @Column(name = "city", length = 50)
//
//    private String city;
//    @Column(name = "pincode",length = 10)
//    private String pincode;
//	
//    public User()
//    {
//		super();
//		
//	}
//    
//    
//
//	public Long getId() {
//		return id;
//	}
//
//
//
//	public void setId(Long id) {
//		this.id = id;
//	}
//
//
//
//	public String getFirstName() {
//		return firstName;
//	}
//
//
//
//	public void setFirstName(String firstName) {
//		this.firstName = firstName;
//	}
//
//
//
//	public String getLastName() {
//		return lastName;
//	}
//
//
//
//	public void setLastName(String lastName) {
//		this.lastName = lastName;
//	}
//
//
//
//	public String getEmail() {
//		return email;
//	}
//
//
//
//	public void setEmail(String email) {
//		this.email = email;
//	}
//
//
//
//	public String getPassword() {
//		return password;
//	}
//
//
//
//	public void setPassword(String password) {
//		this.password = password;
//	}
//
//
//
//	public String getContact() {
//		return contact;
//	}
//
//
//
//	public void setContact(String contact) {
//		this.contact = contact;
//	}
//
//
//
//	public String getStreet() {
//		return street;
//	}
//
//
//
//	public void setStreet(String street) {
//		this.street = street;
//	}
//
//
//
//	public String getCity() {
//		return city;
//	}
//
//
//
//	public void setCity(String city) {
//		this.city = city;
//	}
//
//
//
//	public String getPincode() {
//		return pincode;
//	}
//
//
//
//	public void setPincode(String pincode) {
//		this.pincode = pincode;
//	}
//
//
//
//	@Override
//	public String toString() {
//		return "User [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
//				+ ", password=" + password + ", contact=" + contact + ", street=" + street + ", city=" + city
//				+ ", pincode=" + pincode + "]";
//	}
//
//}

package com.primedrive.bean;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", length = 50)
    private String firstName;

    @Column(name = "last_name", length = 50)
    private String lastName;

    @Column(name = "email", length = 100)
    private String email;

    @Column(name = "password", length = 255)
    private String password;

    @Column(name = "contact", length = 15)
    private String contact;

    @Column(name = "street", length = 100)
    private String street;

    @Column(name = "city", length = 50)
    private String city;

    @Column(name = "pincode", length = 10)
    private String pincode;

    @Column(name = "role", length = 20)
    private String role = "USER";

    public User() {
        super();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + ", email=" + email
                + ", password=" + password + ", contact=" + contact + ", street=" + street + ", city=" + city
                + ", pincode=" + pincode + ", role=" + role + "]";
    }
}

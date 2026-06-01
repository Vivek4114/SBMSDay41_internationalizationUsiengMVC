package com.nit.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.nit.model.User;
import com.nit.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userRepo;

	public String registerUser(User user) {
		userRepo.save(user);
		return "User is register successfully";
	}

	public String loginUser(String email, String password) {
		List<User> users = userRepo.findByEmail(email);
	    if (!users.isEmpty() && users.get(0).getPassword().equals(password)) {
	        return "Login Successfully";
	    }
	    return "Invalid credentials";
	}

	public List<User> getAllUsers() {
		List<User> all = userRepo.findAll();
		return all;

	}


	public String deleteUser(int id) {
		if (userRepo.findById(id).isPresent()) {
			userRepo.deleteById(id);
			return "User is Deleted Successfully";
		} else {
			return "id is not found";
		}
	}

	public List<User> getUsersByCountry(String country) {
		List<User> byCountry = userRepo.findByCountry(country);
		return byCountry;

	}
	
	public List<User> findByEmail(String email){
		List<User> byEmail = userRepo.findByEmail(email);
		return byEmail;
	}

}

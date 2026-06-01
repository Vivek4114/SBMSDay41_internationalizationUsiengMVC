package com.nit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.model.User;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	public List<User> findByEmail(String email);

	public List<User> findByCountry(String country);

	public boolean   existsByEmail(String email);

}

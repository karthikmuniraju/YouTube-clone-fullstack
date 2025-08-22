package com.karthik.dev.YouTube_clone.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.karthik.dev.YouTube_clone.model.User;

public interface UserRepository extends MongoRepository<User, String> {
	Optional<User>findBySub(String sub);

}

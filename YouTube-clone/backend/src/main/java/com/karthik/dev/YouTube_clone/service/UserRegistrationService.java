package com.karthik.dev.YouTube_clone.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.karthik.dev.YouTube_clone.DTO.UserInfoDTO;
import com.karthik.dev.YouTube_clone.model.User;
import com.karthik.dev.YouTube_clone.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserRegistrationService {
	private final UserRepository userRepository;
	
	@Value("${auth0.userinfoEndpoint}")
	private String userInfoEndpoint;
	
	public String registerUser(String tokenValue) {
		// make a call to user endpoint 
	HttpRequest httpRequest=	HttpRequest.newBuilder()
		.GET()
		.uri(URI.create(userInfoEndpoint))
		.setHeader("Authorization", String.format("Bearer %s", tokenValue))
		.build();
		
	HttpClient httpClient=  HttpClient.newBuilder()
	.version(HttpClient.Version.HTTP_2)
	.build();
		
	try {
	HttpResponse<String>responseString=	httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
	String body= responseString.body();
	
	ObjectMapper objectMapper= new ObjectMapper();
	objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
	UserInfoDTO userInfoDTO=objectMapper.readValue(body,UserInfoDTO.class);
	Optional<User> userBySubject= userRepository.findBySub(userInfoDTO.getSub());
	if(userBySubject.isPresent()) {
		return userBySubject.get().getId();
	}else {
	User user= new User();
	user.setFirstName(userInfoDTO.getGivenName());
	user.setLastname(userInfoDTO.getFamilyName());
	user.setFullName(userInfoDTO.getName());
	user.setEmailAdress(userInfoDTO.getEmail());
	user.setSub(userInfoDTO.getSub());
	
	return userRepository.save(user).getId();
	}
	
	} catch (Exception e) {
		// TODO: handle exception
		throw new RuntimeException("Exception Occured While Registering User",e);
	}
	}

}

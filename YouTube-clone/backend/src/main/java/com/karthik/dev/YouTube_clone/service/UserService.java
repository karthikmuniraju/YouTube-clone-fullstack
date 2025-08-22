package com.karthik.dev.YouTube_clone.service;

import java.util.Set;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import com.karthik.dev.YouTube_clone.model.User;
import com.karthik.dev.YouTube_clone.model.Video;
import com.karthik.dev.YouTube_clone.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	public final UserRepository userRepository;
	
	
	public User getCurrentUser() {
		String sub = ((Jwt) (SecurityContextHolder.getContext().getAuthentication().getPrincipal())).getClaim("sub");

        return userRepository.findBySub(sub)
                .orElseThrow(() -> new IllegalArgumentException("Cannot find user with sub - " + sub));
	}


	public void addToLikedVideos(String videoId) {
		// TODO Auto-generated method stub
		User currentUser=getCurrentUser();
		currentUser.addToLikedVideo(videoId);
		userRepository.save(currentUser);
		
	}
	
	public boolean ifLikedVideo(String videoId) {
		return getCurrentUser().getLikedVideos().stream().anyMatch(likedVideo->likedVideo.equals(videoId));
	}
	public boolean ifDisLikedVideo(String videoId) {
		return getCurrentUser().getDislikedVideos().stream().anyMatch(likedVideo->likedVideo.equals(videoId));
	}


	public void removeFromLikesVideo(String videoId) {
		// TODO Auto-generated method stub
		User currentUser=getCurrentUser();
		currentUser.removeFromLikedVideos(videoId);
		userRepository.save(currentUser);
		
		
	}


	public void removeFromDislikedVideos(String videoId) {
		// TODO Auto-generated method stub
		User currentUser=getCurrentUser();
		currentUser.removeFromDislikedVideos(videoId);
		userRepository.save(currentUser);
		
	}


	public void addDislikedVideos(String videoId) {
		// TODO Auto-generated method stub
		User currentUser=getCurrentUser();
		currentUser.addToDisliked(videoId);
		userRepository.save(currentUser);
		
		
	}


	public void addVideoToHistory(String videoTd) {
		// TODO Auto-generated method stub
		User currentUser = getCurrentUser();
		currentUser.addToVideoHistory(videoTd);
		userRepository.save(currentUser);
		
	}


	public void subscribeUser(String userId) {
		// TODO Auto-generated method stub
		
		//retive the current user and add the user id to subscribed to user set 
		
		//retrive the target user and add the current user to subscribers list
		
		User currentUser = getCurrentUser();
		 currentUser.addToSubscribedToUsers(userId);
		 User user=userRepository.findById(userId.toString()).
		orElseThrow(()->new IllegalArgumentException("No users found with the id "+currentUser.getId()));
		
		 user.addToSubscribers(currentUser.getId());
		
		 userRepository.save(currentUser);
		 userRepository.save(user);
	}
	public void unSubscribeUser(String userId) {
		// TODO Auto-generated method stub
		
		//retive the current user and add the user id to subscribed to user set 
		
		//retrive the target user and add the current user to subscribers list
		
		User currentUser = getCurrentUser();
		 currentUser.removeFromSubscribedToUsers(userId);
		 User user=userRepository.findById(userId).
		orElseThrow(()->new IllegalArgumentException("No users found with the id "+userId));
		
		 user.removeFromSubscribers(currentUser.getId());
		
		 userRepository.save(currentUser);
		 userRepository.save(user);
	}


	public Set<String> userHistory(String userId) {
		// TODO Auto-generated method stub
		User user=getUserById(userId);
		return user.getVideoHistory();
		
		
	}


	private User getUserById(String userId) {
		return userRepository.findById(userId).
				orElseThrow(()->new IllegalArgumentException("No users found with the id "+userId));
	}


	


	
}

package com.karthik.dev.YouTube_clone.model;



import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(value="User")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
	
	@Id
	private String Id;
	private String FirstName;
	private String Lastname;
	private String fullName;
	private String emailAdress;
	private String sub;
	private Set<String> subscribedToUsers= ConcurrentHashMap.newKeySet();
	private Set<String>subscribers=ConcurrentHashMap.newKeySet();
	private Set<String> videoHistory = ConcurrentHashMap.newKeySet();
	private Set<String> likedVideos =ConcurrentHashMap.newKeySet();
	private Set<String> dislikedVideos = ConcurrentHashMap.newKeySet();
	
	
	public void addToLikedVideo(String videoId) {
		// TODO Auto-generated method stub
		likedVideos.add(videoId);
		
	}


	public void removeFromLikedVideos(String videoId) {
		// TODO Auto-generated method stub
		likedVideos.remove(videoId);
		
	}


	public void removeFromDislikedVideos(String videoId) {
		// TODO Auto-generated method stub
		dislikedVideos.remove(videoId);
		
	}


	public void addToDisliked(String videoId) {
		// TODO Auto-generated method stub
		dislikedVideos.add(videoId);
		
	}


	public void addToVideoHistory(String videoId) {
		// TODO Auto-generated method stub
		videoHistory.add(videoId);
		
		
	}


	public void addToSubscribedToUsers(String userId) {
		// TODO Auto-generated method stub
		subscribedToUsers.add(userId);
	}


	public void addToSubscribers(String userId) {
		// TODO Auto-generated method stub
		subscribers.add(userId);
		
	}


	public void removeFromSubscribedToUsers(String userId) {
		// TODO Auto-generated method stub
		subscribedToUsers.remove(userId);
	}


	public void removeFromSubscribers(String userId) {
		// TODO Auto-generated method stub
		subscribers.remove(userId);
		
	}
	
	

}

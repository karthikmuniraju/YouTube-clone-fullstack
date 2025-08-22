package com.karthik.dev.YouTube_clone.service;

import java.util.List;
import java.util.function.Function;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.karthik.dev.YouTube_clone.DTO.CommentDto;
import com.karthik.dev.YouTube_clone.DTO.UploadVideoResponse;
import com.karthik.dev.YouTube_clone.DTO.VideoDto;
import com.karthik.dev.YouTube_clone.model.Comment;
import com.karthik.dev.YouTube_clone.model.Video;
import com.karthik.dev.YouTube_clone.repository.VideoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VideoService {

private final S3Service s3Service;

private final VideoRepository videoRepository;

private final UserService userservice;


	public UploadVideoResponse uploadVideo(MultipartFile multipartFile) {
		
		String videoUrl=s3Service.uploadFile(multipartFile);
		
		var video = new Video();
		video.setVideoUrl(videoUrl);
		
		var savedVideo=videoRepository.save(video);
		
		return new UploadVideoResponse(savedVideo.getId(),savedVideo.getVideoUrl());
		
	}


	public VideoDto editVideo(VideoDto videoDto) {
		// TODO Auto-generated method stub
		// Find the video by videoId
	Video savedVideo= getVideoById(videoDto.getId());
		
		// Map the videoDto field to video
		savedVideo.setTitle(videoDto.getTitle());
		savedVideo.setDescriptString(videoDto.getDescription());
		savedVideo.setTags(videoDto.getTags());
		savedVideo.setThumbnailUrl(videoDto.getThumbnailUrl());
		savedVideo.setVideoStatus(videoDto.getVideoStatus());
		
		//save the video to database
		
		videoRepository.save(savedVideo);
		return videoDto;
		
		
	}


	public String uploadVideoThumbnai(MultipartFile file, String videoId) {
		// TODO Auto-generated method stub
		var savedVideo=getVideoById(videoId);
		String thumbnailUrl=s3Service.uploadFile(file);
		
		savedVideo.setThumbnailUrl(thumbnailUrl);
		
		videoRepository.save(savedVideo);
		
		return thumbnailUrl;
	
		
	}
	Video getVideoById(String videoId) {
		return videoRepository.findById(videoId).
				orElseThrow(()-> new IllegalArgumentException("Cannot find the id - "+videoId));
	}


	public VideoDto getVideoDetails(String videoId) {
		// TODO Auto-generated method stub
		Video savedVideo=getVideoById(videoId);
		increaseVideoCount(savedVideo);
		userservice.addVideoToHistory(videoId);
		
		VideoDto videoDto=new VideoDto();
		videoDto.setVideoUrl(savedVideo.getVideoUrl());
		videoDto.setThumbnailUrl(savedVideo.getThumbnailUrl());
		videoDto.setId(savedVideo.getId());
		videoDto.setTitle(savedVideo.getTitle());
		videoDto.setDescription(savedVideo.getDescriptString());
		videoDto.setTags(savedVideo.getTags());
		videoDto.setVideoStatus(savedVideo.getVideoStatus());
		videoDto.setLikeCount(savedVideo.getLikes().get());
		videoDto.setDislikeCout(savedVideo.getDisLikes().get());
		videoDto.setViewCount(savedVideo.getViewCount().get());
		
		return videoDto;
		

	}


	private void increaseVideoCount(Video savedVideo) {
		// TODO Auto-generated method stub
		savedVideo.IncrementVideoCount();
		videoRepository.save(savedVideo);
		
	}


	public VideoDto likeVideo(String videoId) {
		// TODO Auto-generated method stub
		//get video bu id
		Video videoById=getVideoById(videoId);
		
		if(userservice.ifLikedVideo(videoId)) {
			videoById.decrementLikes();
			userservice.removeFromLikesVideo(videoId);
		}
		else if(userservice.ifDisLikedVideo(videoId)) {
			videoById.decrementLikes();
			userservice.removeFromDislikedVideos(videoId);
			videoById.incrementLikes();
			userservice.addToLikedVideos(videoId);
		}else {
			videoById.incrementLikes();
			userservice.addToLikedVideos(videoId);
		}
		
		videoRepository.save(videoById);
		VideoDto videoDto=new VideoDto();
		videoDto.setVideoUrl(videoById.getVideoUrl());
		videoDto.setThumbnailUrl(videoById.getThumbnailUrl());
		videoDto.setId(videoById.getId());
		videoDto.setTitle(videoById.getTitle());
		videoDto.setDescription(videoById.getDescriptString());
		videoDto.setTags(videoById.getTags());
		videoDto.setVideoStatus(videoById.getVideoStatus());
		videoDto.setLikeCount(videoById.getLikes().get());
		videoDto.setDislikeCout(videoById.getDisLikes().get());
		
		
		
		//if user liked increment like count 
		//if he is clicking on like for second time decrement the like count
		
		//if alreadry disliked the video decrement the dislike count and increment the like count
		
		return videoDto ;
	}


	public VideoDto dislikeVideo(String videoId) {
		// TODO Auto-generated method stub
     Video videoById=getVideoById(videoId);
		
		if(userservice.ifDisLikedVideo(videoId)) {
			videoById.decrementDisLikes();
			userservice.removeFromDislikedVideos(videoId);
		}
		else if(userservice.ifLikedVideo(videoId)) {
			videoById.decrementLikes();
			userservice.removeFromLikesVideo(videoId);
			videoById.incrementDisLikes();;
			userservice.addDislikedVideos(videoId);
		}else {
			videoById.incrementDisLikes();;
			userservice.addDislikedVideos(videoId);
		}
		
		videoRepository.save(videoById);
		VideoDto videoDto=new VideoDto();
		videoDto.setVideoUrl(videoById.getVideoUrl());
		videoDto.setThumbnailUrl(videoById.getThumbnailUrl());
		videoDto.setId(videoById.getId());
		videoDto.setTitle(videoById.getTitle());
		videoDto.setDescription(videoById.getDescriptString());
		videoDto.setTags(videoById.getTags());
		videoDto.setVideoStatus(videoById.getVideoStatus());
		videoDto.setLikeCount(videoById.getLikes().get());
		videoDto.setDislikeCout(videoById.getDisLikes().get());
		
		
		
		//if user liked increment like count 
		//if he is clicking on like for second time decrement the like count
		
		//if alreadry disliked the video decrement the dislike count and increment the like count
		
		return videoDto ;
		
	}


	public void addComment(String videoId, CommentDto commentDto) {
		// TODO Auto-generated method stub
		Video video=getVideoById(videoId);
		Comment comment= new Comment();
		comment.setText(commentDto.getCommentText());
		comment.setAutherId(commentDto.getAuthorId());
		video.addComment(comment);
		videoRepository.save(video);
		
	}


	public List<CommentDto> getAllComments(String videoId) {
		// TODO Auto-generated method stub
		Video video= getVideoById(videoId);
		List<Comment> commentList=video.getCommentList();
		return commentList.stream().map(this::mapToCommentDto).toList();
		
	}


	private CommentDto mapToCommentDto(Comment comment) {
		// TODO Auto-generated method stub
		CommentDto commentDto= new CommentDto();
		
		commentDto.setAuthorId(comment.getAutherId());
		commentDto.setCommentText(comment.getText());
		return commentDto;
	}


	public List<VideoDto> getAllVideos() {
		// TODO Auto-generated method stub
		
		return videoRepository.findAll().stream().map(this::mapToVideoDto).toList();
	}


	private VideoDto mapToVideoDto(Video videoById) {
		VideoDto videoDto=new VideoDto();
		videoDto.setVideoUrl(videoById.getVideoUrl());
		videoDto.setThumbnailUrl(videoById.getThumbnailUrl());
		videoDto.setId(videoById.getId());
		videoDto.setTitle(videoById.getTitle());
		videoDto.setDescription(videoById.getDescriptString());
		videoDto.setTags(videoById.getTags());
		videoDto.setVideoStatus(videoById.getVideoStatus());
		videoDto.setLikeCount(videoById.getLikes().get());
		videoDto.setDislikeCout(videoById.getDisLikes().get());
		return videoDto;
	}


	
}

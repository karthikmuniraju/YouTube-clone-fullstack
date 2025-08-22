package com.karthik.dev.YouTube_clone.controller;



import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.karthik.dev.YouTube_clone.DTO.CommentDto;
import com.karthik.dev.YouTube_clone.DTO.UploadVideoResponse;
import com.karthik.dev.YouTube_clone.DTO.VideoDto;
import com.karthik.dev.YouTube_clone.model.Comment;
import com.karthik.dev.YouTube_clone.service.VideoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/videos")
public class VideoController {
	
	private final VideoService videoService;
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public UploadVideoResponse uploadVideo(@RequestParam("file") MultipartFile file) {
		return videoService.uploadVideo(file);
	}
	@PutMapping
	@ResponseStatus(HttpStatus.OK)
	public VideoDto editVideoMetaData(@RequestBody VideoDto videoDto){
		return videoService.editVideo(videoDto);
		
	}
	@PostMapping("/thumbnail")
	@ResponseStatus(HttpStatus.CREATED)
	public String uploadThumbnail(@RequestParam("file") MultipartFile file,@RequestParam("videoId") String videoId) {
		return videoService.uploadVideoThumbnai(file,videoId);
		
	}
	
	@GetMapping("/{videoId}")
	@ResponseStatus(HttpStatus.OK)
	public VideoDto getVideoDetails(@PathVariable String videoId) {
		return videoService.getVideoDetails(videoId);
	}
	@PostMapping("/{videoId}/like")
	@ResponseStatus(HttpStatus.OK)
	public VideoDto likeVideo(@PathVariable String videoId) {
		return videoService.likeVideo(videoId);
		
	}
	@PostMapping("/{videoId}/dislike")
	@ResponseStatus(HttpStatus.OK)
	public VideoDto disklikeVideo(@PathVariable String videoId) {
		return videoService.dislikeVideo(videoId);
	}
	@PostMapping("/{videoId}/comment")
	@ResponseStatus(HttpStatus.OK)
	public void addComment(@PathVariable String videoId,@RequestBody CommentDto commentDto) {
		videoService.addComment(videoId,commentDto);
		
	}
	@GetMapping("/{videoId}/comment")
	@ResponseStatus(HttpStatus.OK)
	public List<CommentDto> getAllComents(@PathVariable String videoId){
		return videoService.getAllComments(videoId);
	}
	
	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	public List<VideoDto>getAllVideos(){
		return videoService.getAllVideos();
	}
}

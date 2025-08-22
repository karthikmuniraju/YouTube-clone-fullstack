package com.karthik.dev.YouTube_clone.model;

import org.springframework.data.annotation.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
	@Id
	private String Id;
	private String text;
	private String autherId;
	private Integer likeCount;
	private Integer disLikeCount;

}

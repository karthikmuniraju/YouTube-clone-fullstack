package com.karthik.dev.YouTube_clone.DTO;


import java.util.Set;


import com.karthik.dev.YouTube_clone.model.VideoStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideoDto {
	private String id;
	private String title;
	private String description;
	
	private Set<String> tags;
	private String videoUrl;
	private VideoStatus videoStatus;
	
	private String thumbnailUrl;
	private Integer likeCount;
	private Integer dislikeCout;
	private Integer viewCount;

}

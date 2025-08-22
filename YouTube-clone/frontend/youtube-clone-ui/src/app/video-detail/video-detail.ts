import { Component } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { Video } from '../video';
import { VideoPlayer } from '../video-player/video-player';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';
import { MatListModule } from '@angular/material/list';
import { MatCardModule } from '@angular/material/card';
import { MatChipsModule } from '@angular/material/chips';
import { MatButton } from '@angular/material/button';
import { VgUtilsService } from '@videogular/ngx-videogular/core';
import { User } from '../user';
import { Comments } from '../comments/comments';

@Component({
  selector: 'app-video-detail',
  imports: [
    VideoPlayer,
    CommonModule,
    MatIconModule,
    MatListModule,
    MatCardModule,
    MatChipsModule,
    MatButton,
    Comments,
  ],
  templateUrl: './video-detail.html',
  styleUrl: './video-detail.css',
})
export class VideoDetail {
  showUnSubscribeButton: any;
  videoDescription = false;

  showSubscribeButton = true;

  videoId!: string;
  videoUrl!: string;
  videoAvailable: boolean = false;
  videoTitle!: string;
  description!: string;
  tags!: string[];
  likeCount: number = 0;
  dislikeCount: number = 0;
  viewCount: number = 0;
  userId: string = '';

  constructor(
    private activatedRoute: ActivatedRoute,
    private videoService: Video,
    private userService: User
  ) {
    this.videoId = this.activatedRoute.snapshot.params['videoId'];
    this.videoService.getVideo(this.videoId).subscribe((data) => {
      console.log(data);
      this.videoUrl = data.videoUrl;
      this.videoAvailable = true;
      this.videoTitle = data.title;
      this.description = data.description;
      this.tags = data.tags;
      this.likeCount = data.likeCount;
      this.dislikeCount = data.dislikeCout;
      this.viewCount = data.viewCount;

      console.log(this.videoAvailable);
    });
  }
  likeVideo() {
    this.videoService.likeVideo(this.videoId).subscribe((data) => {
      this.likeCount = data.likeCount;
      this.dislikeCount = data.dislikeCout;
    });
  }
  disLikeVideo() {
    this.videoService.disLikeVideo(this.videoId).subscribe((data) => {
      this.likeCount = data.likeCount;
      this.dislikeCount = data.dislikeCout;
    });
  }
  subscribeToUser() {
    this.userId = this.userService.getUserId();
    this.userService.subscribeToUser(this.userId).subscribe((data) => {
      this.showUnSubscribeButton = true;
      this.showSubscribeButton = false;
    });
  }
  unSubscribeToUser() {
    this.userId = this.userService.getUserId();
    this.userService.UnSubscribeToUser(this.userId).subscribe((data) => {
      this.showUnSubscribeButton = false;
      this.showSubscribeButton = true;
    });
  }
}

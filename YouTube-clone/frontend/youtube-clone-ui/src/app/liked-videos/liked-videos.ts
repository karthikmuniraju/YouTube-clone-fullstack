import { Component } from '@angular/core';
import { VideoCard } from '../video-card/video-card';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-liked-videos',
  imports: [VideoCard, CommonModule],
  templateUrl: './liked-videos.html',
  styleUrl: './liked-videos.css',
})
export class LikedVideos {}

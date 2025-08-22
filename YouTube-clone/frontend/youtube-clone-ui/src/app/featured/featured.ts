import { Component, inject, OnInit } from '@angular/core';
import { VideoCard } from '../video-card/video-card';
import { CommonModule } from '@angular/common';
import { Video } from '../video';
import { VideoDto } from '../videoDto';

@Component({
  selector: 'app-featured',
  imports: [VideoCard, CommonModule],
  templateUrl: './featured.html',
  styleUrl: './featured.css',
})
export class Featured implements OnInit {
  featuredVideos: Array<VideoDto> = [];
  private videoService = inject(Video);
  ngOnInit(): void {
    this.videoService.getAllVideos().subscribe((data) => {
      this.featuredVideos = data;
      console.log(data);
    });
  }
}

import { Component, Input } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { VideoDto } from '../videoDto';
import { RouterLink } from '@angular/router';
@Component({
  selector: 'app-video-card',
  imports: [MatCardModule, MatButtonModule, RouterLink],
  templateUrl: './video-card.html',
  styleUrl: './video-card.css',
})
export class VideoCard {
  @Input()
  video!: VideoDto;
}

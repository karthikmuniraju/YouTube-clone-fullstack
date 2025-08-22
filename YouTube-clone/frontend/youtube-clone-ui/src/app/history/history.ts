import { Component } from '@angular/core';
import { VideoCard } from '../video-card/video-card';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-history',
  imports: [VideoCard, CommonModule],
  templateUrl: './history.html',
  styleUrl: './history.css',
})
export class History {}

import { Component } from '@angular/core';
import { VideoCard } from '../video-card/video-card';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-subscriptions',
  imports: [VideoCard, CommonModule],
  templateUrl: './subscriptions.html',
  styleUrl: './subscriptions.css',
})
export class Subscriptions {}

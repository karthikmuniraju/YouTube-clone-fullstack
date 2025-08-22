import {
  AfterViewInit,
  Component,
  Inject,
  Input,
  input,
  OnInit,
  PLATFORM_ID,
} from '@angular/core';
import { VgCoreModule } from '@videogular/ngx-videogular/core';
import { VgOverlayPlayModule } from '@videogular/ngx-videogular/overlay-play';
import { VgBufferingModule } from '@videogular/ngx-videogular/buffering';
import { VgControlsModule } from '@videogular/ngx-videogular/controls';
import { CommonModule, isPlatformBrowser } from '@angular/common';
// import { IMediaElement } from 'videogular2/compiled/core'; // Removed: module not found

@Component({
  selector: 'app-video-player',
  imports: [
    VgCoreModule,
    VgControlsModule,
    VgOverlayPlayModule,
    VgBufferingModule,
    VgControlsModule,
    CommonModule,
  ],
  templateUrl: './video-player.html',
  styleUrl: './video-player.css',
})
export class VideoPlayer implements OnInit {
  @Input()
  videoUrl!: string | '';

  isBrowser = false;
  fullscreen = false;
  constructor(@Inject(PLATFORM_ID) private platformId: object) {}

  ngOnInit(): void {
    this.isBrowser = isPlatformBrowser(this.platformId);
  }
}

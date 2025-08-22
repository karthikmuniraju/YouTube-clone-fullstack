import { Component, inject, signal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { MatButton } from '@angular/material/button';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import {
  MatChipEditedEvent,
  MatChipInputEvent,
  MatChipsModule,
} from '@angular/material/chips';
import { MatIconModule } from '@angular/material/icon';
import { MatSnackBar } from '@angular/material/snack-bar';
import { LiveAnnouncer } from '@angular/cdk/a11y';
import { ENTER, COMMA } from '@angular/cdk/keycodes';
import { VgCoreModule } from '@videogular/ngx-videogular/core';
import { VgControlsModule } from '@videogular/ngx-videogular/controls';
import { VgOverlayPlayModule } from '@videogular/ngx-videogular/overlay-play';
import { VgBufferingModule } from '@videogular/ngx-videogular/buffering';
import { ActivatedRoute } from '@angular/router';
import { Video } from '../video';
import { CommonModule } from '@angular/common';
import { VideoPlayer } from '../video-player/video-player';
import { VideoDto } from '../videoDto';

interface value {
  name: string;
}

@Component({
  selector: 'app-save-video-details',
  standalone: true,
  imports: [
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    ReactiveFormsModule,
    MatButton,
    MatChipsModule,
    MatIconModule,
    VgCoreModule,
    VgControlsModule,
    VgOverlayPlayModule,
    VgBufferingModule,
    CommonModule,
    VideoPlayer,
  ],
  templateUrl: './save-video-details.html',
  styleUrls: ['./save-video-details.css'],
})
export class SaveVideoDetails {
  saveVideoDetailsForm: FormGroup;
  title: FormControl = new FormControl('');
  description: FormControl = new FormControl('');
  videoStatus: FormControl = new FormControl('');
  tags: string[] = [];
  readonly formControl = new FormControl(['angular']);
  announcer = inject(LiveAnnouncer);
  selectedFile!: File;
  selectedFilename!: string;
  videoId = '';
  private snackbar = inject(MatSnackBar);
  fileSelected!: boolean;
  videoUrl!: string;
  thumbnailUrl!: string;
  likeCount: number = 0;
  dislikeCount: number = 0;
  viewCount: number = 0;

  constructor(
    private activatedRoute: ActivatedRoute,
    private videoService: Video
  ) {
    this.videoId = this.activatedRoute.snapshot.params['videoId'];
    this.videoService.getVideo(this.videoId).subscribe((data) => {
      console.log(data);
      this.videoUrl = data.videoUrl;
      this.likeCount = data.likeCount;
      this.dislikeCount = data.dislikeCout;
      this.viewCount = data.viewCount;
    });
    this.saveVideoDetailsForm = new FormGroup({
      title: this.title,
      description: this.description,
      videoStatus: this.videoStatus,
    });
  }

  removeReactiveKeyword(keyword: string) {
    const index = this.tags.indexOf(keyword);
    if (index >= 0) {
      this.tags.splice(index, 1);
      this.announcer.announce(`removed ${keyword} from reactive form`);
    }
  }

  addReactiveKeyword(event: MatChipInputEvent): void {
    const value = (event.value || '').trim();

    // Add our keyword
    if (value) {
      this.tags.push(value);
      this.announcer.announce(`added ${value} to reactive form`);
    }
    event.chipInput!.clear();
  }

  // Clear the input value

  onFileSelected($event: Event) {
    // @ts-ignore
    this.selectedFile = event?.target.files[0];
    this.selectedFilename = this.selectedFile.name;
    this.fileSelected = true;
  }
  onUpload() {
    this.videoService
      .uploadThumbnail(this.selectedFile, this.videoId)
      .subscribe((data) => {
        console.log(data);
        this.thumbnailUrl = data;
        // show an upload sucess notification
        this.snackbar.open('Thumbnail Upoaded Sucessfully', 'OK');
      });
  }
  saveVideo() {
    // make a call to videService put method
    const videoMetadata: VideoDto = {
      id: this.videoId,
      title: this.saveVideoDetailsForm.get('title')?.value,
      description: this.saveVideoDetailsForm.get('description')?.value,
      tags: this.tags,
      videoStatus: this.saveVideoDetailsForm.get('videoStatus')?.value,
      videoUrl: this.videoUrl,
      thumbnailUrl: this.thumbnailUrl,
      likeCount: this.likeCount,
      dislikeCout: this.dislikeCount,
      viewCount: this.viewCount,
    };
    this.videoService.saveVideo(videoMetadata).subscribe((data) => {
      this.snackbar.open('Video metadata updated sucessfully', 'ok');
    });
  }
}

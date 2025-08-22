import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, NgZone } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { NgxFileDropEntry, NgxFileDropModule } from 'ngx-file-drop';
import { MatButtonModule } from '@angular/material/button';
import { Video } from '../video';
import { Router } from '@angular/router';

@Component({
  selector: 'app-upload-video',
  imports: [FormsModule, NgxFileDropModule, CommonModule, MatButtonModule],
  templateUrl: './upload-video.html',
  styleUrl: './upload-video.css',
})
export class UploadVideo {
  constructor(
    private videoService: Video,
    private cdr: ChangeDetectorRef,
    private ngZone: NgZone,
    private router: Router
  ) {}
  public files: NgxFileDropEntry[] = [];
  fileUploaded: boolean = false;
  fileEntry: FileSystemFileEntry | undefined;

  public dropped(files: NgxFileDropEntry[]) {
    this.files = files;
    for (const droppedFile of files) {
      // Is it a file?
      if (droppedFile.fileEntry.isFile) {
        this.fileEntry = droppedFile.fileEntry as FileSystemFileEntry;
        this.fileEntry.file((file: File) => {
          this.ngZone.run(() => {
            console.log(droppedFile.relativePath, file);

            this.fileUploaded = true;

            console.log(this.fileUploaded);
          }); // Here you can access the real file

          this.cdr.detectChanges();

          /**
          // You could upload it like this:
          const formData = new FormData()
          formData.append('logo', file, relativePath)

          // Headers
          const headers = new HttpHeaders({
            'security-token': 'mytoken'
          })

          this.http.post('https://mybackend.com/api/upload/sanitize-and-save-logo', formData, { headers: headers, responseType: 'blob' })
          .subscribe(data => {
            // Sanitized logo returned from backend
          })
          **/
        });
      } else {
        // It was a directory (empty directories are added, otherwise only files)
        const fileEntry = droppedFile.fileEntry as FileSystemDirectoryEntry;
        console.log(droppedFile.relativePath, fileEntry);
      }
    }
  }

  public fileOver(event: any) {
    console.log(event);
  }

  public fileLeave(event: any) {
    console.log(event);
  }

  uploadVideo() {
    if (this.fileEntry != undefined) {
      this.fileEntry.file((file) => {
        this.videoService.uploadVideo(file).subscribe((data) => {
          this.router.navigateByUrl('/save-video-deatils/' + data.videoId);
        });
      });
    }
  }
}

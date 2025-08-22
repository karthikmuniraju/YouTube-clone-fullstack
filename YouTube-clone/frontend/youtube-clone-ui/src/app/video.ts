import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { UploadVideoResponse } from './upload-video/UploadVideoRespose';
import { VideoDto } from './videoDto';

@Injectable({
  providedIn: 'root',
})
export class Video {
  constructor(private httpClient: HttpClient) {
    // Initialization logic can go here
  }
  private getAuthHeaders(): HttpHeaders {
    const token = localStorage.getItem('access_token'); // or wherever you store it
    return new HttpHeaders({
      Authorization: token ? `Bearer ${token}` : '',
    });
  }

  // Example method to upload a video
  uploadVideo(fileEntry: File): Observable<UploadVideoResponse> {
    // Logic to handle video upload goes here
    //make a http post call
    const formData = new FormData();
    formData.append('file', fileEntry, fileEntry.name);
    return this.httpClient.post<UploadVideoResponse>(
      'http://localhost:8080/api/videos',
      formData
    );
  }
  uploadThumbnail(fileEntry: File, videoId: string): Observable<string> {
    // Logic to handle video upload goes here
    //make a http post call

    const formData = new FormData();
    formData.append('file', fileEntry, fileEntry.name);
    formData.append('videoId', videoId);
    //http post call for uploading thumbnail
    return this.httpClient.post(
      'http://localhost:8080/api/videos/thumbnail',
      formData,
      {
        responseType: 'text',
      }
    );
  }
  getVideo(videoId: string): Observable<VideoDto> {
    return this.httpClient.get<VideoDto>(
      'http://localhost:8080/api/videos/' + videoId
    );
  }
  saveVideo(videoMetadata: VideoDto): Observable<VideoDto> {
    return this.httpClient.put<VideoDto>(
      'http://localhost:8080/api/videos',
      videoMetadata
    );
  }
  getAllVideos(): Observable<Array<VideoDto>> {
    return this.httpClient.get<Array<VideoDto>>(
      'http://localhost:8080/api/videos'
    );
  }
  likeVideo(videoId: string): Observable<VideoDto> {
    return this.httpClient.post<VideoDto>(
      'http://localhost:8080/api/videos/' + videoId + '/like',
      null
    );
  }
  disLikeVideo(videoId: string): Observable<VideoDto> {
    return this.httpClient.post<VideoDto>(
      'http://localhost:8080/api/videos/' + videoId + '/dislike',
      null
    );
  }
}

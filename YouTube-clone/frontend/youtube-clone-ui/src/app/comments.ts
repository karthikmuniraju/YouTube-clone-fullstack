import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { VideoDto } from './videoDto';
import { CommentDto } from './commentDto';

@Injectable({
  providedIn: 'root',
})
export class Comment {
  private httpClient = inject(HttpClient);
  postComment(commentDto: any, videoId: string): Observable<any> {
    return this.httpClient.post<any>(
      'http://localhost:8080/api/videos/' + videoId + '/comment',
      commentDto
    );
  }
  getAllComments(videoId: string): Observable<Array<CommentDto>> {
    return this.httpClient.get<Array<CommentDto>>(
      'http://localhost:8080/api/videos/' + videoId + '/comment'
    );
  }
}

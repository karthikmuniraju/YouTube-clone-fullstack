import { Component, Input, OnInit } from '@angular/core';
import { MatDivider } from '@angular/material/divider';
import { MatCardHeader } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import {
  MatFormFieldControl,
  MatFormFieldModule,
} from '@angular/material/form-field';
import {
  FormControl,
  FormGroup,
  FormsModule,
  ReactiveFormsModule,
} from '@angular/forms';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { User } from '../user';
import { MatSnackBar } from '@angular/material/snack-bar';
import { Comment } from '../comments';
import { CommentDto } from '../commentDto';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-comments',
  imports: [
    MatDivider,
    MatCardHeader,
    MatIconModule,
    MatFormFieldModule,
    MatFormFieldModule,
    CommonModule,
    MatButtonModule,
    FormsModule,
    ReactiveFormsModule,
    RouterLink,
  ],
  standalone: true,
  templateUrl: './comments.html',
  styleUrl: './comments.css',
})
export class Comments implements OnInit {
  @Input()
  videoId = '';

  commentsForm: FormGroup;
  commentsDto!: Array<CommentDto>;

  constructor(
    private userService: User,
    private commentsSrevice: Comment,
    private matSnakBar: MatSnackBar
  ) {
    this.commentsForm = new FormGroup({
      comment: new FormControl('comment'),
    });
  }
  ngOnInit(): void {
    this.commentsSrevice.getAllComments(this.videoId).subscribe((data) => {
      this.commentsDto = data;
      console.log(this.commentsDto);
    });
    console.log('outside', this.commentsDto);
  }

  postComment() {
    const comment = this.commentsForm.get('comment')?.value;
    const commentDto = {
      commentText: comment,
      authorId: this.userService.getUserId(),
    };
    this.commentsSrevice.postComment(commentDto, this.videoId).subscribe(() => {
      this.matSnakBar.open('comment posted sucessfully', 'OK');
      this.commentsForm.get('comment')?.reset();
      this.getComments();
    });
  }
  getComments() {
    this.commentsSrevice.getAllComments(this.videoId).subscribe((data) => {
      this.commentsDto[0].commentText = data[0].commentText;
      console.log(this.commentsDto);
    });
  }
}

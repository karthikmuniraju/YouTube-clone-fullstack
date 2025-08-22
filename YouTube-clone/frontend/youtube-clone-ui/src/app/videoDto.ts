import { Signal } from '@angular/core';

export interface VideoDto {
  id: string;
  title: string;
  description: string;
  tags: string[];
  videoUrl: string;
  videoStatus: string;
  thumbnailUrl: string;
  likeCount: number;
  dislikeCout: number;
  viewCount: number;
}

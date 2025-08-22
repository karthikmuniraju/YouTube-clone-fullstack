import { Routes } from '@angular/router';
import { UploadVideo } from './upload-video/upload-video';
import { SaveVideoDetails } from './save-video-details/save-video-details';
import { App } from './app';
import { VideoDetail } from './video-detail/video-detail';
import { Home } from './home/home';

import { Subscriptions } from './subscriptions/subscriptions';
import { History } from './history/history';
import { LikedVideos } from './liked-videos/liked-videos';
import { Featured } from './featured/featured';
import { Callback } from './callback/callback';

export const routes: Routes = [
  {
    path: '',
    component: Home,
    children: [
      {
        path: 'featured',
        component: Featured,
      },
      {
        path: 'subscriptions',
        component: Subscriptions,
      },
      {
        path: 'history',
        component: History,
      },
      {
        path: 'liked-videos',
        component: LikedVideos,
      },
    ],
  },

  {
    path: 'upload-video',
    component: UploadVideo,
  },
  {
    path: 'save-video-deatils/:videoId',
    component: SaveVideoDetails,
  },
  {
    path: 'video-details/:videoId',
    component: VideoDetail,
  },
  {
    path: 'callback',
    component: Callback,
  },
];

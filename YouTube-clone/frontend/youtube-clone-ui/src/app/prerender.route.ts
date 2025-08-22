export const prerenderRoutes = [
  '/',
  '/featured',
  '/subscriptions',
  '/history',
  '/liked-videos',
  {
    path: 'save-video-deatils/:videoId',
    getPrerenderParams: async () => [{ videoId: '123' }, { videoId: '456' }],
  },
];

import { PassedInitialConfig } from 'angular-auth-oidc-client';

export const authConfig: PassedInitialConfig = {
  config: {
    authority: 'https://dev-4xb8jvop88dcb6wx.us.auth0.com',
    redirectUrl: 'http://localhost:4200/callback',
    clientId: 'e9OKBcxc9afFntbpm0GYvRRgpF1O5Eu6',
    scope: 'openid profile offline_access email',
    responseType: 'code',
    silentRenew: true,
    useRefreshToken: true,
    secureRoutes: ['http://localhost:8080'],
    customParamsAuthRequest: {
      audience: 'http://localhost:8080', // 👈 API Identifier from Auth0
    },
  },
};

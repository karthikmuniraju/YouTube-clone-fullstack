import { Component, OnInit } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Header } from './header/header';
import { OidcSecurityService } from 'angular-auth-oidc-client';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, Header],
  templateUrl: './app.html',
  styleUrl: './app.css',
})
export class App implements OnInit {
  constructor(private oidcSecurityService: OidcSecurityService) {}
  ngOnInit(): void {
    this.oidcSecurityService.checkAuth().subscribe(({ isAuthenticated }) => {
      if (isAuthenticated) {
        this.oidcSecurityService.getAccessToken().subscribe((token) => {
          console.log('Access token from Auth0:', token);
        });
      } else {
        console.log('User is not authenticated');
      }
    });
  }
  protected title = 'youtube-clone-ui';
}

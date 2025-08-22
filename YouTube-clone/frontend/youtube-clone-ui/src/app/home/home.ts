import { Component, inject } from '@angular/core';
import { Sidebar } from '../sidebar/sidebar';
import {
  MatSidenavContainer,
  MatSidenavModule,
} from '@angular/material/sidenav';
import { Router, RouterModule } from '@angular/router';

@Component({
  selector: 'app-home',
  imports: [Sidebar, MatSidenavContainer, MatSidenavModule, RouterModule],
  templateUrl: './home.html',
  styleUrl: './home.css',
})
export class Home {
  constructor(private router: Router) {
    router.navigateByUrl('/featured');
  }
}

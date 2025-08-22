import { Component, Inject } from '@angular/core';
import { User } from '../user';
import { Router } from '@angular/router';

@Component({
  selector: 'app-callback',
  imports: [],
  templateUrl: './callback.html',
  styleUrl: './callback.css',
})
export class Callback {
  constructor(private userService: User, private router: Router) {
    userService.registerUser();
    router.navigateByUrl('');
  }
}

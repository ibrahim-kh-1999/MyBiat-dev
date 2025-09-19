import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { OnboardingComponent } from './onboarding/onboarding.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, OnboardingComponent],
  template: `
    <header><h1>MyBiat — Ouverture de compte</h1></header>
    <div class="container">
      <app-onboarding></app-onboarding>
    </div>
  `
})
export class AppComponent {}

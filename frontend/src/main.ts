import { CommonModule } from '@angular/common';
import { HttpClient, provideHttpClient } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';
import { bootstrapApplication } from '@angular/platform-browser';

type Profile = {
  id: number;
  name: string;
  email: string;
  gpa: number;
  workAuthorization: string;
  needsVisaSponsorship: boolean;
  skills: string[];
  preferredRoles: string[];
  preferredLocations: string[];
};

type Listing = {
  id: number;
  title: string;
  company: string;
  role: string;
  location: string;
  remote: boolean;
  requiredGpa: number;
  workAuthorization: string;
  visaSponsorship: boolean;
  description: string;
  requiredSkills: string[];
};

type Match = {
  listing: Listing;
  score: number;
  matchedSkills: string[];
  explanation: string[];
  applicationStatus: string;
};

type AuthResponse = {
  token: string;
  expiresAt: number;
};

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './app.html',
  styleUrl: './styles.css'
})
class AppComponent implements OnInit {
  private readonly http = inject(HttpClient);
  private readonly fb = inject(FormBuilder);

  matches: Match[] = [];
  saving = false;
  token = localStorage.getItem('credx-token') ?? '';
  status = '';

  loginForm = this.fb.nonNullable.group({
    username: 'student',
    password: 'credx123'
  });

  profileForm = this.fb.nonNullable.group({
    name: '',
    email: '',
    gpa: 3.5,
    workAuthorization: 'F1',
    needsVisaSponsorship: true,
    skills: '',
    preferredRoles: '',
    preferredLocations: ''
  });

  filters = this.fb.nonNullable.group({
    role: '',
    location: '',
    remote: '',
    visaSponsorship: ''
  });

  ngOnInit() {
    if (this.token) {
      this.loadProfile();
    }
    this.filters.valueChanges.subscribe(() => {
      if (this.token) {
        this.loadMatches();
      }
    });
  }

  login() {
    this.http.post<AuthResponse>('/api/auth/login', this.loginForm.getRawValue()).subscribe({
      next: response => {
        this.token = response.token;
        localStorage.setItem('credx-token', response.token);
        this.status = 'Signed in';
        this.loadProfile();
      },
      error: () => this.status = 'Invalid credentials'
    });
  }

  logout() {
    this.token = '';
    this.matches = [];
    localStorage.removeItem('credx-token');
  }

  saveProfile() {
    this.saving = true;
    this.http.put<Profile>('/api/profile', this.profilePayload(), this.authOptions()).subscribe({
      next: () => {
        this.status = 'Profile saved';
        this.saving = false;
        this.loadMatches();
      },
      error: () => {
        this.status = 'Could not save profile';
        this.saving = false;
      }
    });
  }

  apply(match: Match) {
    this.http.post('/api/applications', { listingId: match.listing.id, status: 'Applied' }, this.authOptions())
      .subscribe(() => {
        this.status = `Applied to ${match.listing.company}`;
        this.loadMatches();
      });
  }

  private loadProfile() {
    this.http.get<Profile>('/api/profile', this.authOptions()).subscribe({
      next: profile => {
        this.profileForm.patchValue({
          ...profile,
          skills: profile.skills.join(', '),
          preferredRoles: profile.preferredRoles.join(', '),
          preferredLocations: profile.preferredLocations.join(', ')
        });
        this.loadMatches();
      },
      error: () => this.logout()
    });
  }

  private loadMatches() {
    const filters = this.filters.getRawValue();
    const params = new URLSearchParams();
    for (const [key, value] of Object.entries(filters)) {
      if (value !== '') {
        params.set(key, value);
      }
    }
    const query = params.toString();
    this.http.get<Match[]>(`/api/matches${query ? `?${query}` : ''}`, this.authOptions()).subscribe(matches => {
      this.matches = matches;
    });
  }

  private profilePayload(): Profile {
    const value = this.profileForm.getRawValue();
    return {
      id: 1,
      name: value.name,
      email: value.email,
      gpa: Number(value.gpa),
      workAuthorization: value.workAuthorization,
      needsVisaSponsorship: value.needsVisaSponsorship,
      skills: this.csv(value.skills),
      preferredRoles: this.csv(value.preferredRoles),
      preferredLocations: this.csv(value.preferredLocations)
    };
  }

  private authOptions() {
    return { headers: { Authorization: `Bearer ${this.token}` } };
  }

  private csv(value: string): string[] {
    return value.split(',').map(item => item.trim()).filter(Boolean);
  }
}

bootstrapApplication(AppComponent, {
  providers: [provideHttpClient()]
}).catch(error => console.error(error));

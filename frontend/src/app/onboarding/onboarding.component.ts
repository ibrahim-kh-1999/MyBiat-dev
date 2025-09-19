import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-onboarding',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
  <div class="card">
    <h2>Formulaire multi-étapes</h2>
    <ng-container [ngSwitch]="step">
      <div *ngSwitchCase="1">
        <label>Civilité</label>
        <select [(ngModel)]="form.civility">
          <option>Madame</option><option>Monsieur</option>
        </select>
        <label>Nom</label><input [(ngModel)]="form.last_name"/>
        <label>Prénom</label><input [(ngModel)]="form.first_name"/>
        <label>Nom de jeune fille</label><input [(ngModel)]="form.maiden_name"/>
        <label>Email</label><input [(ngModel)]="form.email"/>
        <label>Confirmation Email</label><input [(ngModel)]="form.confirm_email"/>
        <div class="step-actions"><button class="btn" (click)="next()">Suivant</button></div>
      </div>
      <div *ngSwitchCase="2">
        <label>Type de pièce</label><input [(ngModel)]="form.id_type"/>
        <label>Numéro de pièce</label><input [(ngModel)]="form.id_number"/>
        <label>Date délivrance</label><input type="date" [(ngModel)]="form.id_issued_date"/>
        <label>Date expiration</label><input type="date" [(ngModel)]="form.id_expiry_date"/>
        <div class="step-actions">
          <button (click)="prev()">Retour</button>
          <button class="btn" (click)="next()">Suivant</button>
        </div>
      </div>
      <div *ngSwitchCase="3">
        <label>Adresse</label><input [(ngModel)]="form.address_line"/>
        <label>Ville</label><input [(ngModel)]="form.city"/>
        <label>Code postal</label><input [(ngModel)]="form.postal_code"/>
        <label>Téléphone</label><input [(ngModel)]="form.phone"/>
        <div class="step-actions">
          <button (click)="prev()">Retour</button>
          <button class="btn" (click)="next()">Suivant</button>
        </div>
      </div>
      <div *ngSwitchCase="4">
        <label>Situation professionnelle</label><input [(ngModel)]="form.employment_status"/>
        <label>Employeur</label><input [(ngModel)]="form.employer"/>
        <label>Revenu mensuel</label><input type="number" [(ngModel)]="form.monthly_income"/>
        <div class="step-actions">
          <button (click)="prev()">Retour</button>
          <button class="btn" (click)="next()">Suivant</button>
        </div>
      </div>
      <div *ngSwitchCase="5">
        <p>Pièces justificatives (CIN, Fiche de paie, Facture avec adresse).</p>
        <input type="file" (change)="onFile($event, 'CIN')"/>
        <input type="file" (change)="onFile($event, 'PAYSLIP')"/>
        <input type="file" (change)="onFile($event, 'ADDRESS_PROOF')"/>
        <div class="step-actions">
          <button (click)="prev()">Retour</button>
          <button class="btn" (click)="next()">Suivant</button>
        </div>
      </div>
      <div *ngSwitchCase="6">
        <p>OTP envoyé par SMS et Email (simulation).</p>
        <label>Code OTP</label><input [(ngModel)]="otp"/>
        <div class="step-actions">
          <button (click)="prev()">Retour</button>
          <button class="btn" (click)="submit()">Soumettre</button>
        </div>
      </div>
      <div *ngSwitchDefault>
        <h3>Demande soumise ✔</h3>
        <p>{{result | json}}</p>
      </div>
    </ng-container>
  </div>`
})
export class OnboardingComponent {
  step = 1;
  form: any = {};
  files: Record<string, File> = {};
  otp = '';
  result: any;

  constructor(private http: HttpClient) {}

  next(){ this.step++; }
  prev(){ this.step--; }

  onFile(e: any, type: string){
    const f = e.target.files[0];
    if (f) this.files[type] = f;
  }

  async upload(type: string){
    const fd = new FormData();
    fd.append('type', type);
    fd.append('file', this.files[type]);
    return this.http.post('/api/onboarding/documents', fd).toPromise();
  }

  async submit(){
    for(const t of Object.keys(this.files)){
      await this.upload(t);
    }
    this.http.post('/api/onboarding/apply', this.form).subscribe(res => {
      this.result = res;
      this.step = 99;
    }, err => {
      alert('Erreur: ' + (err.error?.message || ''));
    })
  }
}

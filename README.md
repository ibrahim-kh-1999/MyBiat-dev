# MyBiat — Digital Account Opening (Full Stack)

Projet complet **Java 17 + Spring Boot** (monolithe modulaire), **Angular (LTS)** + Material (thème MyBiat), **PostgreSQL + Flyway**, **MinIO (S3)**, **ClamAV**, **RabbitMQ**, **DocuSign (stub/optionnel)**, **Twilio/SendGrid (stub/optionnel)**, **CI/CD (Jenkins + GitHub Actions)**, **Docker & docker-compose**.

> Frontend accessible sur `http://localhost:4200`, Backend sur `http://localhost:8080` après `docker-compose up --build`.

## 🧱 Structure
```
mybiat/
  backend/               # Spring Boot (Java 17)
  frontend/              # Angular (LTS), Angular Material, PWA, Cypress
  scripts/               # utilitaires
  docs/                  # OpenAPI, Postman, runbook, etc.
  Jenkinsfile            # pipeline CI
  .github/workflows/ci.yml
  docker-compose.yml
  .env.example
  README.md
  runbook.md
```

## 🚀 Démarrage en 3 étapes
1. **Prérequis** : Docker + Docker Compose + Node 20 + Java 17 + Maven 3.9+
2. **Env** : Copier le fichier `.env.example` → `.env` et ajuster si besoin (ou laisser par défaut pour un run local full-mock).
3. **Lancer** : `docker-compose up --build`

Cela démarre : **PostgreSQL**, **RabbitMQ**, **MinIO**, **ClamAV**, **Backend**, **Frontend**.  
Le backend expose **Swagger UI** sur `http://localhost:8080/swagger-ui.html` (OpenAPI 3).

## ✳️ Parcours d’ouverture (condensé)
Formulaire multi-étapes (Informations générales → Identité → Adresse → Situation → Pièces → OTP → Signature DocuSign → Soumission).  
Justificatifs : **CIN**, **Fiche de paie**, **Facture avec adresse**. OCR (optionnel) pour pré-remplir, **vérification blacklist** (CSV admin), **OTP SMS+Email**, **webhook DocuSign** (stub par défaut), **RBAC** (Client, Branch Admin, SuperAdmin).

## 🔐 Sécurité
- Spring Security + JWT, mots de passe **BCrypt**.
- Champs sensibles chiffrés en base (ex: `cin_number`).
- Documents stockés **exclusivement** sur S3/MinIO avec **signed URLs**.
- Audit trail des actions critiques.

## 🧪 Tests
- Backend: JUnit + integration tests (blacklist).
- Frontend: Cypress (flux principal de bout-en-bout).

## 🧰 CI/CD
- **Jenkinsfile**: build → test → scan → docker build → push → deploy (staging).
- **GitHub Actions**: job équivalent (exemple).

Voir **runbook.md** et **docs/** pour les détails (API, Postman, exemples JSON).

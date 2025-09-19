# Runbook — MyBiat

## Démarrage local
- Copier `.env.example` en `.env`.
- `docker-compose up --build`
- Front: http://localhost:4200
- Back: http://localhost:8080 (Swagger: /swagger-ui.html)

## Variables d’environnement (clés externes)
- **DOCUSIGN_ENABLED=false** : active un **stub** interne qui simule la signature (webhook déclenché automatiquement).
- **TWILIO_ENABLED=false** / **SENDGRID_ENABLED=false** : en mode mock, les messages sont logués en base et console.
- **OCR_ENABLED=false** : si `true`, backend tentera d’appeler Tesseract (présent dans l’image).

## Opérations courantes
- **Import Blacklist** (Admin) : `/api/admin/blacklist/upload` (multipart CSV).  
  Format: `id_number;full_name;reason`
- **Consulter demandes** : `/api/admin/applications` (+ filtres agence/état).
- **Valider/Refuser** : `/api/admin/applications/{id}/approve|reject`.
- **Téléversement pièces** : `/api/documents/upload` → obtient `documentId` → lié à la demande.

## Sauvegarde/Restore
- Postgres et MinIO montés sur volumes Docker (`./data/*`). Sauvegardez ces dossiers.

## Déploiement
- Utiliser le **Jenkinsfile** (ou `.github/workflows/ci.yml`).  
- Variables requises : registry credentials, `JWT_SECRET`, `S3_*`, `POSTGRES_*`.

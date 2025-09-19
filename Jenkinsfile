pipeline {
  agent any
  environment {
    REGISTRY = credentials('docker-registry-creds')
    DOCKERHUB_REPO = 'yourorg/mybiat'
  }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Backend Build & Test') {
      steps {
        dir('backend') {
          sh 'mvn -B -U -DskipTests=false clean verify'
        }
      }
      post {
        always {
          junit 'backend/**/target/surefire-reports/*.xml'
        }
      }
    }
    stage('Frontend Build & Test') {
      steps {
        dir('frontend') {
          sh 'npm ci'
          sh 'npm run lint || true'
          sh 'npm run test -- --watch=false --browsers=ChromeHeadless || true'
          sh 'npm run build'
        }
      }
      post {
        always {
          archiveArtifacts artifacts: 'frontend/dist/**', fingerprint: true
        }
      }
    }
    stage('Docker Build') {
      steps {
        sh 'docker build -t $DOCKERHUB_REPO-backend:latest backend'
        sh 'docker build -t $DOCKERHUB_REPO-frontend:latest frontend'
      }
    }
    stage('Docker Login & Push') {
      steps {
        sh 'echo $REGISTRY_PSW | docker login -u $REGISTRY_USR --password-stdin'
        sh 'docker push $DOCKERHUB_REPO-backend:latest'
        sh 'docker push $DOCKERHUB_REPO-frontend:latest'
      }
    }
    stage('Deploy to Staging') {
      steps {
        sh 'docker compose -f docker-compose.yml pull || true'
        sh 'docker compose -f docker-compose.yml up -d'
      }
    }
  }
  post {
    success { echo 'Pipeline completed successfully!' }
    failure { echo 'Pipeline failed.' }
  }
}

pipeline {
    agent any
    tools {
        maven 'Maven3'
    }
    environment {
        IMAGE_NAME = "devops-project-app"
        CONTAINER_NAME = "devops-project-container"
    }

    stages {
        stage('1. Git Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/bojamma-06/devops-project.git'
            }
        }

        stage('2. Maven Build & Package') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('3. Dockerize Application') {
            steps {
                bat "docker build -t ${IMAGE_NAME}:latest ."
            }
        }

        stage('4. Deploy Container') {
            steps {
                bat "docker rm -f ${CONTAINER_NAME} 2>nul || exit /b 0"
                bat "docker run -d --name ${CONTAINER_NAME} -p 8085:8080 ${IMAGE_NAME}:latest"
                bat "timeout /t 5 /nobreak >nul"
            }
        }

        stage('5. Selenium UI Testing') {
            steps {
                bat 'mvn test'
            }
        }
    }

    post {
        success {
            slackSend(
                color: 'good',
                message: "✅ SUCCESS: devops-project Build #${env.BUILD_NUMBER} passed Maven, Docker & Selenium tests! Live at http://localhost:8085/devops-project/"
            )
        }
        failure {
            slackSend(
                color: 'danger',
                message: "❌ FAILED: devops-project Build #${env.BUILD_NUMBER} failed. Check Jenkins console logs."
            )
        }
    }
}
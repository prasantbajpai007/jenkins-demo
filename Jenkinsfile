pipeline {
    agent any

    tools {
        maven 'maven'
        jdk 'JDK17'
    }

    environment {
        APP_NAME = "jenkins-demo"
        TOMCAT_WEBAPPS = "C:\TEMP\apache-tomcat-9.0.125-windows-x64\apache-tomcat-9.0.125\webapps" // Update to your actual path
    }

    stages {
        stage('1. Checkout') {
            steps {
                echo "Checking out code from Git..."
                checkout scm
            }
        }

        stage('2. Build (Compile)') {
            steps {
                echo "Compiling ${APP_NAME}..."
                bat 'mvn clean compile'
            }
        }

        stage('3. Unit Test') {
            steps {
                echo "Running unit tests..."
                bat 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('4. Code Quality Check') {
            steps {
                echo "Simulating SonarQube static analysis & quality gate..."
            }
        }

        stage('5. Package & Archive') {
            steps {
                echo "Packaging WAR artifact..."
                bat 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/*.war', fingerprint: true
            }
        }

        stage('6. Deploy to Tomcat') {
            steps {
                echo "Deploying ${APP_NAME}.war to local Tomcat..."
                bat """
                    if exist "${TOMCAT_WEBAPPS}\\${APP_NAME}" rmdir /S /Q "${TOMCAT_WEBAPPS}\\${APP_NAME}"
                    if exist "${TOMCAT_WEBAPPS}\\${APP_NAME}.war" del /Q "${TOMCAT_WEBAPPS}\\${APP_NAME}.war"
                    copy /Y "target\\${APP_NAME}.war" "${TOMCAT_WEBAPPS}\\"
                """
            }
        }
    }

    post {
        success {
            echo "Deployed! Open http://localhost:8081/${APP_NAME}/ in your browser."
        }
        failure {
            echo "Pipeline FAILED! Check Console Output."
        }
    }
}
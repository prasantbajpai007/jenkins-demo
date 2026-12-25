pipeline {
    agent any

     tools {
            maven 'maven' // Must match the exact Name you set in Jenkins Tools
            jdk 'jdk'
         }
    environment {
        APP_NAME = "jenkins-demo-app"
        DEPLOY_DIR = "C:\\temp\\jenkins-deploy" // Local folder acting as our "server"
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
                bat 'mvn clean compile' // Use 'sh' if running Jenkins on Linux/Mac
            }
        }

        stage('3. Unit Test') {
            steps {
                echo "Running unit tests..."
                bat 'mvn test'
            }
            post {
                always {
                    // Publishes JUnit test results as a graph in Jenkins UI
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('4. Code Quality Check') {
            steps {
                echo "Simulating SonarQube static analysis & quality gate..."
                // In companies: withSonarQubeEnv('SonarQube') { bat 'mvn sonar:sonar' }
            }
        }

        stage('5. Package & Archive') {
            steps {
                echo "Packaging JAR artifact..."
                bat 'mvn package -DskipTests'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }

        stage('6. Deploy') {
                    steps {
                        echo "Deploying artifact to ${DEPLOY_DIR}..."
                        bat """
                            if not exist "${DEPLOY_DIR}" mkdir "${DEPLOY_DIR}"
                            copy /Y target\\*.jar "${DEPLOY_DIR}\\"
                            java -cp "${DEPLOY_DIR}\\jenkins_demo-1.0-SNAPSHOT.jar" com.demo.App
                        """
                    }
                }
    }

    post {
        success {
            echo "Pipeline SUCCEEDED! Ready for release."
        }
        failure {
            echo "Pipeline FAILED! Check Console Output and notify the team."
        }
        always {
            echo "Cleaning up..."
        }
    }
}
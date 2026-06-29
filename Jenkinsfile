pipeline {
    agent any

    tools {
        // These names MUST match exactly what you named them in
        // Manage Jenkins -> Tools -> JDK installations / Maven installations
        jdk 'JDK17'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package'
            }
        }

        stage('Run') {
            steps {
                sh 'java -jar target/maven-demo.jar'
            }
        }
    }

    post {
        success {
            echo 'Build, test, and run all succeeded!'
        }
        failure {
            echo 'Pipeline failed. Check console output above.'
        }
        always {
            // Archive the jar so it's downloadable from the Jenkins build page
            archiveArtifacts artifacts: 'target/*.jar', allowEmptyArchive: true
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
        }
    }
}

// Imports the Jenkins Shared Library into the pipeline to reuse predefined Groovy functions.
// "JenkinsSharedLibrary" this is repository name.
@Library('JenkinsSharedLibrary') _

pipeline {

    agent any

    environment {
        DOCKER_IMAGE = 'your-dockerhub-username/myapp'
        IMAGE_TAG = 'latest'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Docker Hub Login') {
            steps {
                script {
                    dockerHubLogin()  // Calls the Shared Library to authenticate with Docker Hub using Jenkins credentials. "dockerHubLogin" is a file name.
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh '''
                    docker build -t $DOCKER_IMAGE:$IMAGE_TAG .
                '''
            }
        }

        stage('Docker Push') {
            steps {
                sh '''
                    docker push $DOCKER_IMAGE:$IMAGE_TAG
                '''
            }
        }
    }

    post {
        success {
            echo 'Docker image successfully pushed to Docker Hub!'
        }

        failure {
            echo 'Docker image build or push failed!'
        }

        always {
            sh 'docker logout || true'
        }
    }
}
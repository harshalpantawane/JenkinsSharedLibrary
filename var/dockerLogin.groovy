// jenkins automaticaly call this function when dockerLogin() is used in jenkinsfile. 
def call() {

    // Retrieves that the jenkins credential contains a username and password.
    withCredentials([

        // Specifies that the Jenkins credential contains a username and password.
        usernamePassword (

            // ID of the Docker Hub credentials and configured in jenkins.
            credentialsId: 'dockerhub-credentials',

            // Stores the Docker Hub username in the DOCKER_USER environment variable.
            usernameVariable: 'DOCKER_USER',

            // Stores the Docker Hub password in the DOCKER_PASS environment variable.
            passwordVariable: 'DOCKER_PASS'
        ) 
    ]) {
        sh '''
          echo "--- Login to DockerHub ---"
          echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
          echo "--- successfully login ---"
        '''
    }
}
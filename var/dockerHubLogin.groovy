def call(String dockerHubUserName, String dockerHubPassword) {
    sh"""
    echo "--- Loggin DockerHub ---"
    docker login -u ${dockerHubUserName} --password ${dockerHubPassword}
    echo "---successfully loggin ---"
    """
}
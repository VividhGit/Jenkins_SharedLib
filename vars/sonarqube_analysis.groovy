def call(String SonarQubeAPI, String Projectname, String ProjectKey) {
    def sonarHome = tool name: 'Sonar', type: 'hudson.plugins.sonar.SonarRunnerInstallation'
    withSonarQubeEnv("${SonarQubeAPI}") {
        sh "${sonarHome}/bin/sonar-scanner -Dsonar.projectName=${Projectname} -Dsonar.projectKey=${ProjectKey} -X"
    }
}

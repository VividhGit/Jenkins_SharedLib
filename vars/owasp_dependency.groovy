def call() {
    dependencyCheck additionalArguments: '--scan ./ --format ALL --disableNvdApi', odcInstallation: 'OWASP'
    dependencyCheckPublisher pattern: '**/dependency-check-report.xml'
}

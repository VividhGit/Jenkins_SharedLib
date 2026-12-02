def call() {
    dependencyCheck additionalArguments: '--scan ./ --format ALL --noupdate', odcInstallation: 'OWASP'
    dependencyCheckPublisher pattern: '**/dependency-check-report.xml'
}

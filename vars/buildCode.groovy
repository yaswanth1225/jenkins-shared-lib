def call() {
    stage('Build') {
        echo "🏗️ Building the Maven project..."
        sh 'mvn clean install'
    }
}

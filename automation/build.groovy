pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo "Running BUILD job"
                echo "Compiling application..."
            }
        }
    }
}
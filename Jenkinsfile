pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat '''
                set JAVA_HOME=C:\\Users\\MukeshPrakash\\.jdks\\openjdk-27.0.1.1
                set PATH=%JAVA_HOME%\\bin;%PATH%
                "C:\\Program Files\\JetBrains\\IntelliJ IDEA 2026.3.0.1\\plugins\\maven-plugin\\lib\\maven3\\bin\\mvn.cmd" -B -f parent-project/pom.xml clean compile
                '''
            }
        }

        stage('Test') {
            steps {
                bat '''
                set JAVA_HOME=C:\\Users\\MukeshPrakash\\.jdks\\openjdk-27.0.1.1
                set PATH=%JAVA_HOME%\\bin;%PATH%
                "C:\\Program Files\\JetBrains\\IntelliJ IDEA 2026.3.0.1\\plugins\\maven-plugin\\lib\\maven3\\bin\\mvn.cmd" -B -f parent-project/pom.xml test
                '''
            }
            post {
                always {
                    junit 'parent-project/**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploy step placeholder: copy the build to the server here'
            }
        }
    }
}
pipeline {
    agent any

    environment{
        REPO_URL = 'https://github.com/M4STERPIECEE/devops_TP02'
        DOCKERHUB_USER = 'masterpeace2003'
        IMAGE_NAME = 'tp02'
        IMAGE_TAG = 'latest'
        MAIL_DEST = 'michaelramana2021@gmail.com'
    }

    tools{
        maven 'Maven3'
    }

    stages{
        stage('git checkout'){
            steps{
                git credentialsId: 'Github-Credential', url: "${REPO_URL}"
            }
        }
        
        stage('Build the application'){
            steps{
                sh 'mvn clean install -DskipTests'
            }
        }
        
        stage('Test'){
            steps{
                sh 'mvn test'
            }
        }
        
        stage('Build the docker image'){
            steps{
                sh "docker build -t ${DOCKERHUB_USER}/${IMAGE_NAME}:${IMAGE_TAG} ."
            }
        }
        
        stage('Push to DockerHub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'DockerHub_credential',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh '''
                        echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin
                        docker push $DOCKER_USER/tp02:latest
                    '''
                }
            }
            post {
                 always {
                      sh 'docker logout'
                 }
            }
        }
    }

     post {
            success {
                emailext(
                    to: "${MAIL_DEST}",
                    subject: "SUCCESS - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                    body: """
                        <h2 style='color:green'>Build réussi</h2>
                        <p><b>Job :</b> ${env.JOB_NAME}</p>
                        <p><b>Build :</b> #${env.BUILD_NUMBER}</p>
                        <p><b>Image Docker :</b> ${DOCKERHUB_USER}/${IMAGE_NAME}:${IMAGE_TAG}</p>
                    """,
                    mimeType: 'text/html'
                )
            }
            failure {
                emailext(
                    to: "${MAIL_DEST}",
                    subject: "FAILURE - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                    body: """
                        <h2 style='color:red'>Build échoué</h2>
                        <p><b>Job :</b> ${env.JOB_NAME}</p>
                        <p><b>Build :</b> #${env.BUILD_NUMBER}</p>
                    """,
                    mimeType: 'text/html'
                )
            }
        }
}

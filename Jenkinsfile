
pipeline {
    agent any
     tools{
         jdk 'Java17'
         maven 'Maven'
    }
    stages {
        stage('Checkout Code') {
            steps {
               echo "Pulling from GITHUB repository"
              git branch: 'training', credentialsId: 'mygithubcred', url: 'https://gitlab.rpsconsulting.in/Jan1user201/tharun-25sub4530.git'
            }
        }
         stage('Test the Project') {
            steps {
               echo "Test my JAVA project"
               bat 'mvn clean test' 
            }
              post {
                  always {
                         junit '**/target/surefire-reports/*.xml'
                         echo 'Test Run succeeded!'          
					}
				}
		}
        stage('Build Project') {
            steps {
               echo "Building my JAVA project"
               bat 'mvn clean package -DskipTests' 
            }
        }
        stage(' Build the Docker Image') {
            steps {
               echo "Build the Docker Image for mvn project"
               bat 'docker build -t mvnproj:1.0 .'
            }
        }
         stage('Push Docker Image to DockerHub') {
            steps {
               echo "Push Docker Image to DockerHub for mvn project"
                 withCredentials([string(credentialsId: 'dockerhub-token', variable: 'DOCKER_TOKEN')]) {
                         bat '''
   	        echo %DOCKER_TOKEN% | docker login -u julakantitharun --password-stdin 
                         docker tag mvnproj:1.0 julakantitharun/mymvnproj:latest
                         docker push julakantitharun/mymvnproj:latest
                         '''
                  }
            }
        }
       
        stage('Deploy the project using k8s') {
            steps {
                echo "Running Java Application in k8s"
                bat '''
<<<<<<< HEAD
                    minikube delete
                    minikube start
                    minikube status
                    minikube image load julakantitharun/mymvnproj:latest
                    kubectl apply -f deployment.yaml
                    sleep 20
                    kubectl get pods
                    kubectl apply -f services.yaml
                    sleep 10
                    kubectl get services
                    minikube image ls
	
	            '''
           }
=======
	docker rm -f myjavaappcont || exit 0
	docker run --name myjavaappcont julakantitharun/mymvnproj:latest
	'''
            }
>>>>>>> ca313c1a467e6f62c5ec6fe8055f1c66c26f6dfa
        }
        stage('Parrallel Loading of services and Dashboard'){
			parallel{
				stage('Run minikube dashboard'){
                    steps{
                        echo "Running minikube dashboard"
                        bat '''
                           minikube dashboard
                           echo "Dashboard is running"
                        '''
                    }
					
				}
				stage('Run minikube services'){
                    steps{
                        echo "Running minikube services"
                        bat '''
                           minikube service --all
                           echo "All services are running"
                        '''				
				}
			}
		}
        
    }
	}
    post {
        success {
            echo 'I succeeded!'
           
        }
        failure {
            echo 'Failed........'
        }
    }
}










pipeline{
	agents any
	stages{
		stage('Build'){
			step{
				echo "Building...."
				}
			}
		stage('Test'){
			step{
				echo  "Testing...."
				}
			}
		stage('Deploy'){
			step{
				echo "Testing...."
				}
			}

}
}
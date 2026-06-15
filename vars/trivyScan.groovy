def call (String imageName) {
     sh " trivy image -o trivy-report.txt ${imageName}"
}


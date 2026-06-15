def call(String status, String recipient) {

    emailext(
        subject: "${status}: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
        body: """
Job Name     : ${env.JOB_NAME}
Build Number : ${env.BUILD_NUMBER}
Build Status : ${status}
Build URL    : ${env.BUILD_URL}
""",
        to: recipient
    )
}

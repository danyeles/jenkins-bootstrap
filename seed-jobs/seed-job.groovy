// Define ArrSeed as a Pipeline job whose script is checked out from the public infra repository.
pipelineJob('ArrSeed') {
    description('Generates the home media deployment jobs from jenkins-infra/seed.groovy.')
    definition {
        cpsScm {
            scm {
                git {
                    remote {
                        url('https://github.com/danyeles/jenkins-infra.git')
                    }
                    // jenkins-infra uses master. JCasC recreates this job on every Jenkins start,
                    // so a branch changed in the UI is overwritten: change it here.
                    branch('*/master')
                }
            }
            scriptPath('seed.groovy')
            lightweight(true)
        }
    }
}
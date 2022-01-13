#!groovy

library 'jenkins-share-library'

def projectConfig = [:]

projectConfig.projectName = "isass-service-attachment"
projectConfig.outputPath = "./isass-service-attachment-service/target/isass-service-attachment-service-exec.jar"

// start docker

// 生成 docker 的镜像路径格式：<REGISTRY>/<projectName>/<serviceName>:<IMAGE_VERSION>
projectConfig.dockerProject = "isass"
// 选择共享库的 dockerfile
projectConfig.dockerfile="dockerfile/Java.Dockerfile"

// end docker

// start k8s

projectConfig.k8sNamespace=""
projectConfig.k8sService="isass-service-attachment"

// end k8s

// start rancher

projectConfig.rancherProject=""

// end rancher

MavenJenkinsfileV2.call(projectConfig)
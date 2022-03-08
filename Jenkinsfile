#!groovy

library 'jenkins-share-library'

def projectConfig = [:]

projectConfig.projectName = "isass-service-attachment"

// start docker

// 生成 docker 的镜像路径格式：<REGISTRY>/<projectName>/<serviceName>:<IMAGE_VERSION>
projectConfig.dockerProject = "isass"

// end docker

// start k8s

projectConfig.k8sNamespace=""
projectConfig.k8sService="isass-service-attachment"

// end k8s

// start rancher

projectConfig.rancherProject=""

// end rancher

MavenJenkinsfileV3.call(projectConfig)
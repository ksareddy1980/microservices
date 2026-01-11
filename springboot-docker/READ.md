# Project Help 
### To Clear every thing images, containers, volumes, networks
  docker system prune -a --volumes

docker build . -t ksareddy1980/account:v1 (to build or incert docker image into
docker)
docker build . -t <docker-account-id>/<app-name>:<version>
docker images
docker inspect image <Image id(2/3 chars)>
docker run -p 8080:8080 ksareddy1980/accounts:v1
==> mapping port is port binding
docker run -p <port:port> <docker-account-id>/<app-name>:<version>

docker run -d -p 8080:8080 ksareddy1980/accounts:v1 (to run in detached mode)

docker ps (to show all the running containers)
docker ps -a (to show all the containers)
docker start <container-id (can be given 2/3 chars)>
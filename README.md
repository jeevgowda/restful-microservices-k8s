# Restful Microservices on Kubernetes with React UI

This project demonstrates a full-stack web application deployed on Kubernetes, featuring:
- Spring Boot microservice backend with RESTful CRUD API
- React frontend for user interaction
- Both services containerized and orchestrated with Kubernetes

## Prerequisites

- Docker Desktop with Kubernetes enabled
- kubectl CLI tool
- DockerHub account (for pushing container images)

## Build & Push Commands

### Build and Push Spring Container
```bash
cd spring-app
gradle build
docker build -t jeevgowda/my-spring-container:v1.0.0 .
docker push jeevgowda/my-spring-container:v1.0.0
```

### Build and Push React Container
```bash
cd react-app
npm install
npm run build
docker build -t jeevgowda/react-frontend:1.0.0 .
docker push jeevgowda/react-frontend:1.0.0
```

## Deployment Commands

Deploy the entire stack to Kubernetes:
```bash
kubectl apply -f k8s/
```

## Accessing the UI

Access the application at: `http://localhost:30080`

## Cleanup Commands

Remove all deployments and services:
```bash
kubectl delete -f k8s/
```

## Architecture

- **Spring Microservice**: Provides RESTful API at `/api/excuses` for managing excuse objects
- **React Frontend**: Single-page application that consumes the Spring API
- **Kubernetes Services**: `spring-service` (ClusterIP) and `react-service` (NodePort)
- Each service has 2 replicas for high availability

## Repository Structure

```
restful-microservices-k8s/
├── README.md
├── spring-app/
│   ├── src/
│   ├── build.gradle
│   └── settings.gradle
├── react-app/
│   ├── Dockerfile
│   ├── package.json
│   ├── src/
│   │   ├── App.js
│   │   └── App.css
│   └── public/
└── k8s/
    ├── spring-deployment.yaml
    ├── spring-service.yaml
    ├── react-deployment.yaml
    └── react-service.yaml
```

## Testing the Application

### CRUD Operations Testing

1. **Create**: Enter a new excuse in the input field and click "Add Excuse"
2. **Read**: View the list of all excuses displayed below
3. **Update**: Click "Edit" next to any excuse, modify the text, and click "Save"
4. **Delete**: Click "Delete" next to any excuse to remove it

### Data Persistence

- Refresh the browser page
- The data should persist, confirming backend communication

## API Endpoints

The Spring microservice exposes the following REST endpoints:

- `GET /api/excuses` - Retrieve all excuses
- `GET /api/excuses/{id}` - Retrieve a specific excuse by ID
- `POST /api/excuses` - Create a new excuse
- `PUT /api/excuses/{id}` - Update an existing excuse
- `DELETE /api/excuses/{id}` - Delete an excuse

## Troubleshooting

### Verify Deployments
```bash
kubectl get all
```

### Check Pod Logs
```bash
kubectl logs <pod-name> -f
```

### Check Service Status
```bash
kubectl get services
```

### Port Forwarding for Testing
If you need to test the Spring API directly:
```bash
kubectl port-forward service/spring-service 8080:8080
```
Then visit: http://localhost:8080/swagger-ui.html

## Technologies Used

- **Backend**: Spring Boot, Gradle, Java 17
- **Frontend**: React, Axios, CSS
- **Containerization**: Docker, DockerHub
- **Orchestration**: Kubernetes, kubectl
- **API Documentation**: Swagger/OpenAPI

## Learning Outcomes

This assignment demonstrates:
- Containerizing microservices and frontend applications
- Service discovery and communication in Kubernetes
- CRUD operations over REST API
- Full-stack deployment on Kubernetes
- Multi-replica deployments for availability

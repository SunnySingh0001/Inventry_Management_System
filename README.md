# 🚀 Inventory Management System (Full Stack + DevOps)

A **production-ready full-stack Inventory Management System** built using **React, Spring Boot, MySQL**, and deployed with modern **DevOps & GitOps practices** using Docker, Kubernetes, Jenkins, ArgoCD, and Terraform.

---

# 📌 📖 Project Overview

This project is designed to demonstrate **end-to-end software development to deployment lifecycle**, including:

* Full Stack Development (Frontend + Backend)
* Containerization using Docker
* Kubernetes-based deployment
* CI/CD automation using Jenkins
* GitOps-based deployment using ArgoCD
* Infrastructure provisioning using Terraform

---

# 🏗️ 🧑‍💻 Tech Stack

## 🔷 Frontend

* React.js
* Axios
* Bootstrap / CSS

## 🔷 Backend

* Spring Boot
* Spring Security (JWT Authentication)
* REST APIs

## 🔷 Database

* MySQL

## 🔷 DevOps Tools

* Docker
* Kubernetes (K8s)
* Jenkins (CI/CD)
* ArgoCD (GitOps)
* Terraform (Infrastructure as Code)
* AWS EC2

---

# 📁 📂 Project Structure

```
Inventry_Management_System/
│
├── InventoryManagementSystem/        # Backend (Spring Boot)
│   ├── src/
│   ├── Dockerfile
│   ├── K8s/
│   ├── GitOps/
│   ├── Automations/
│   ├── terraform/
│
├── InventoryManagementSystem-react/ # Frontend (React)
│
└── README.md
```

---

# ⚙️ 🔧 Development Setup

## 🔷 1️⃣ Clone Repository

```bash
git clone https://github.com/SunnySingh0001/Inventry_Management_System.git
cd Inventry_Management_System
```

---

## 🔷 2️⃣ Backend Setup (Spring Boot)

```bash
cd InventoryManagementSystem
mvn clean install
mvn spring-boot:run
```

### 🔐 Application Configuration

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/inventory_db
spring.datasource.username=root
spring.datasource.password=root
```

---

## 🔷 3️⃣ Frontend Setup (React)

```bash
cd InventoryManagementSystem-react
npm install
npm run dev
```

---

# 🐳 🚀 Docker Setup

## 🔷 Build Images

```bash
docker build -t inventory-backend .
docker build -t inventory-frontend .
```

## 🔷 Run Containers

```bash
docker run -p 8080:8080 inventory-backend
docker run -p 5173:5173 inventory-frontend
```

---

# ☸️ ⚡ Kubernetes Deployment

## 🔷 Apply Kubernetes Files

```bash
kubectl apply -f K8s/
```

## 🔷 Components

* Backend Deployment & Service
* Frontend Deployment & Service
* MySQL Deployment & Service
* Persistent Volume Claim (PVC)
* Secrets for DB credentials

---

# 🔐 🔑 Secrets Management

```bash
kubectl create secret generic mysql-secret \
  --from-literal=MYSQL_ROOT_PASSWORD=root
```

---

# 🔄 🔁 CI/CD Pipeline (Jenkins)

## 🔷 Workflow

1. Developer pushes code to GitHub
2. Jenkins builds Docker images
3. Push images to DockerHub
4. Jenkins updates Kubernetes manifests (image tags)
5. Push updated YAML to GitHub

---

# 🔁 🌍 GitOps (ArgoCD)

## 🔷 Workflow

* GitHub acts as the **Single Source of Truth**
* ArgoCD continuously monitors repository
* Detects changes in Kubernetes manifests
* Automatically deploys to Kubernetes cluster

---

# 🌍 ☁️ Infrastructure (Terraform)

Terraform is used to provision AWS infrastructure:

* EC2 instance creation
* Networking setup
* Infrastructure automation

```bash
cd terraform
terraform init
terraform apply
```

---

# 🔄 📊 Deployment Flow

```
Developer → GitHub
        ↓
Jenkins CI → Build Docker Images
        ↓
Jenkins CD → Update K8s YAML
        ↓
GitHub (Updated Manifests)
        ↓
ArgoCD Sync
        ↓
Kubernetes Deployment 🚀
```

---

# 🌐 🔗 Environment Configuration

Backend connects to services using:

```properties
spring.datasource.url=jdbc:mysql://mysql-service:3306/inventory_db
```

---

# 📬 📧 Notifications

* Email alerts for:

  * Build Success ✅
  * Build Failure ❌

---

# 🧠 💡 Key Features

✅ Full Stack Application
✅ Dockerized Microservices
✅ Kubernetes Deployment
✅ CI/CD Automation
✅ GitOps Implementation
✅ Infrastructure as Code (Terraform)
✅ Secure Secrets Management

---

# ⚠️ ⚠️ Challenges Faced

* Handling dynamic IP changes in AWS
* Secure credential management
* Syncing Jenkins with GitOps (ArgoCD)
* Managing persistent storage in Kubernetes

---

# 🚀 🔥 Future Enhancements

* Use AWS RDS instead of local MySQL
* Implement Ingress Controller
* Add Helm Charts
* Monitoring (Prometheus + Grafana)
* Multi-environment setup (Dev/Prod)

---

# 👩‍💻 👨‍💻 Author

**Sunny Singh / Yuvraj Vardhan / shruti joshi**

* Full Stack Java Developer
* DevOps Enthusiast

---

# ⭐ Support

If you like this project:

👉 Star ⭐ the repository
👉 Fork & contribute
👉 Share with others

---

# 💬 Final Note

This project demonstrates **real-world DevOps practices** including CI/CD, GitOps, containerization, and cloud deployment from development to production 🚀

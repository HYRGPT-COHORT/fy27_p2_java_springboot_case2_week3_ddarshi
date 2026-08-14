# Issue Tracking System - Microservices

## 📌 Project Overview

The **Issue Tracking System** is a Spring Boot based microservices application designed to help teams create, manage, assign, and track issues throughout their lifecycle.

The application follows a **Microservices Architecture**, where different functionalities are separated into independent services.

The system consists of three major microservices:

- **User Service** – Manages users and user-related operations.
- **Project Service** – Manages projects and project ownership.
- **Issue Service** – Manages issues, their status, priority, assignment, and association with projects.

The services communicate with each other through REST APIs to retrieve information that belongs to another service.

---

## 🎯 Purpose of the System

The Issue Tracking System provides a centralized platform for managing issues associated with different projects.

Users can:

- Create and manage projects
- Create and manage issues
- Assign issues to users
- Track issue status
- Set issue priority
- Associate issues with projects
- Retrieve issues assigned to a particular user
- Retrieve issues belonging to a particular project
- Retrieve projects owned by a particular user
- Search/retrieve issues using project and user information

---
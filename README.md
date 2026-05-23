# AI-Powered Freelancing Platform

A full-stack freelancing platform built to simplify collaboration between clients and freelancers through intelligent project management, bidding workflows, and AI-assisted team formation.

The platform supports secure authentication, real-time notifications, contract handling, work submissions, bug tracking, and freelancer reviews while maintaining a scalable backend architecture.

---

# Features

## Authentication & User Management

* Firebase email verification authentication
* Secure login and signup system
* Separate workflows for clients and freelancers
* Persistent session management

## Client Features

* Create and manage projects
* View freelancer bids
* Accept or reject bids
* Track submissions and contracts
* Raise bugs/issues for submitted work
* Give ratings and reviews to freelancers
* Receive real-time notifications

## Freelancer Features

* Browse available projects
* Place bids on projects
* Upload submissions
* View assigned contracts
* Manage freelancer profile
* Receive notifications for project updates

## AI-Based Team Formation

* Intelligent freelancer team generation system
* Uses weighted scoring factors such as:

  * Skills
  * Experience
  * Ratings
  * Project urgency
  * Budget compatibility
* Generates optimized freelancer teams for projects

---

# Tech Stack

## Frontend

* Kotlin
* Jetpack Compose
* MVVM Architecture
* Retrofit
* Kotlin Coroutines
* Navigation Component

## Backend

* Spring Boot
* REST APIs
* JDBC / JPA
* PostgreSQL (Neon Database)

## Authentication & Cloud

* Firebase Authentication
* Firebase Email Verification

## Machine Learning

* Python
* Custom weighted scoring algorithm for team formation

---

# Architecture

```text
Android App (Jetpack Compose)
        ↓
REST API Communication
        ↓
Spring Boot Backend
        ↓
Neon PostgreSQL Database
```

---

# Major Modules

## Project Management

Clients can create projects with:

* Budget
* Deadline
* Required skills
* Description

## Bidding System

Freelancers can:

* Submit bids
* Add proposal details
* Negotiate pricing

## Submission System

* Upload work submissions
* Track submission history
* Accept/reject work

## Bug Tracking

Clients can:

* Report issues in submissions
* Track bug resolution progress

## Notification System

Real-time alerts for:

* New bids
* Accepted bids
* Submission updates
* Contract updates
* Reviews

## Review System

* Freelancer ratings
* Client feedback
* Review history

---

# Database Design

Main tables used:

* users
* projects
* bids
* submissions
* bugs
* notifications
* reviews
* freelancer_profiles
* client_profiles

---

# API Features

* RESTful API architecture
* Role-based endpoints
* JSON request/response handling
* Modular backend structure
* Scalable service-repository architecture

---

# Challenges Solved

* Managed complex navigation flows in Jetpack Compose
* Implemented dynamic notification filtering
* Integrated Firebase verification with Spring Boot backend
* Built AI-based freelancer recommendation logic
* Designed scalable relational database structure

---

# Future Improvements

* Real-time chat system
* Payment gateway integration
* Video interview module
* Advanced AI recommendation system
* Admin dashboard
* Dark mode support

---

# Project Status

Currently under active development with continuous feature additions and UI/UX improvements.

---

# Author

Abhinav Reddy

GitHub: [https://github.com/abhinavreddy8](https://github.com/abhinavreddy8)

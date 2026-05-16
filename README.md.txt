# Goal Setting & Tracking Portal

## AtomQuest Hackathon 2026

A full-stack web-based employee performance management system that supports goal creation, manager approvals, quarterly check-ins, and dashboard analytics.

---

# Features

## Employee Module
- Create goals
- Set targets and weightage
- View goal progress
- Quarterly achievement tracking

## Manager Module
- Review employee goals
- Approve goals
- Lock approved goals
- Monitor team progress

## Dashboard
- Total goals analytics
- Approved vs pending goals
- Average progress tracking
- Goal analytics charts

---

# Tech Stack

## Frontend
- HTML
- CSS
- Bootstrap
- JavaScript

## Backend
- Spring Boot
- Java
- REST APIs

## Database
- MySQL

---

# Project Architecture

Frontend (HTML/CSS/JS)
↓
Spring Boot Backend
↓
MySQL Database

---

# APIs

## User APIs
- POST /users
- GET /users

## Goal APIs
- POST /goals
- GET /goals
- PUT /goals/approve/{id}

## Check-in APIs
- POST /checkins
- GET /checkins

## Dashboard API
- GET /dashboard

---

# How To Run

## Backend
1. Start MySQL
2. Create database:
   CREATE DATABASE goalportal;
3. Run Spring Boot project

Backend runs on:
http://localhost:8081

---

## Frontend
1. Open frontend folder in VS Code
2. Install Live Server extension
3. Run:
   - dashboard.html
   - create-goal.html
   - goals.html

---

# Future Enhancements

- Shared goals
- Role-based login
- Audit trail
- CSV/Excel export
- Azure AD integration
- Email notifications

---

# Developed For

AtomQuest Hackathon 2026
# GlobalPop

GlobalPop is a Java-based population reporting system developed for the DevOps Project by Group 4 of Edinburgh Napier University. It serves as a collaborative platform where all team members contribute to the design, implementation, and delivery of the project.

## Badges

[![GlobalPop CI](https://github.com/Lukii-burg/GlobalPop/actions/workflows/main.yml/badge.svg?branch=develop)](https://github.com/Lukii-burg/GlobalPop/actions/workflows/main.yml)
[![Codecov](https://codecov.io/gh/Lukii-burg/GlobalPop/branch/develop/graph/badge.svg)](https://codecov.io/gh/Lukii-burg/GlobalPop)
[![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/25/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![MySQL](https://img.shields.io/badge/Database-MySQL_8.0-4479A1?logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Container-Docker-2496ED?logo=docker&logoColor=white)](https://www.docker.com/)
[![License](https://img.shields.io/badge/License-Academic-lightgrey)](#project-information)

## Project Information

- **Project:** GlobalPop
- **Language:** Java
- **JDK:** Eclipse Temurin 25
- **Build Tool:** Maven
- **Database:** MySQL

## Team Members

- **40870389** – Aung Pyae Hein – Scrum Master
- **40841085** – Aung Htoo Lin – Product Owner
- **40841086** – Saw Paul Mu Thaw
- **40841080** – Thet Nyan Toe
- **40870388** – Htet Paing Soe
- **40870390** – Wai Hlyan Htut Aung

---

## Overview

The project generates reports on global, continental, and regional populations using the `world.sql` dataset. It demonstrates DevOps principles such as CI/CD, automated builds, containerization, and collaborative development.

## Purpose

- Provide population insights across different geographic levels.
- Showcase integration of databases, automation tools, and DevOps pipelines.
- Enable continuous improvement and teamwork in software delivery.

## Kanban Board

You can follow our tasks and progress here: [Group 4 Backlog / Kanban Board](https://zube.io/group-4-4/population-reporting-system/w/workspace-1/kanban)

---

## Contribution Spreadsheet

| Matriculation Number | Code Review 1 | Code Review 2 |
| :--- | :---: | :---: |
| 40841080 (Thet Nyan Toe) | 18 | 18 |
| 40841085 (Aung Htoo Lin) | 18 | 18 |
| 40841086 (Saw Paul Mu Thaw) | 18 | 18 |
| 40870389 (Aung Pyae Hein) | 18 | 18 |
| 40870388 (Htet Paing Soe) | 18 | 18 |
| 40870390 (Wai Hlyan Htut Aung) | 10 | 10 |
| **Total** | **100** | **100** |

> **Note on Contribution Allocation:**  
> The contribution percentage for Wai Hlyan Htut Aung (40870390) was adjusted to 10% due to persistent non-attendance at scheduled team meetings, frequent delay in completing assigned deliverables beyond agreed deadlines, and minimal active participation in overall collaborative project activities.

---

## Requirements Met

32 requirements of 32 have been implemented, which is **100%**.

| ID | Name | Met | Screenshot |
| :--- | :--- | :---: | :--- |
| 1 | All the countries in the world organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report1.png) |
| 2 | All the countries in a continent organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report2.png) |
| 3 | All the countries in a region organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report3.png) |
| 4 | The top N populated countries in the world where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report4.png) |
| 5 | The top N populated countries in a continent where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report5.png) |
| 6 | The top N populated countries in a region where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report6.png) |
| 7 | All the cities in the world organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report7.png) |
| 8 | All the cities in a continent organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report8.png) |
| 9 | All the cities in a region organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report9.png) |
| 10 | All the cities in a country organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report10.png) |
| 11 | All the cities in a district organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report11.png) |
| 12 | The top N populated cities in the world where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report12.png) |
| 13 | The top N populated cities in a continent where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report13.png) |
| 14 | The top N populated cities in a region where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report14.png) |
| 15 | The top N populated cities in a country where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report15.png) |
| 16 | The top N populated cities in a district where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report16.png) |
| 17 | All the capital cities in the world organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report17.png) |
| 18 | All the capital cities in a continent organised by largest population to smallest. | Yes | ![Screenshot](Report_Images/Report18.png) |
| 19 | All the capital cities in a region organised by largest to smallest. | Yes | ![Screenshot](Report_Images/Report19.png) |
| 20 | The top N populated capital cities in the world where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report20.png) |
| 21 | The top N populated capital cities in a continent where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report21.png) |
| 22 | The top N populated capital cities in a region where N is provided by the user. | Yes | ![Screenshot](Report_Images/Report22.png) |
| 23 | The population of people, people living in cities, and people not living in cities in each continent. | Yes | ![Screenshot](Report_Images/Report23.png) |
| 24 | The population of people, people living in cities, and people not living in cities in each region. | Yes | ![Screenshot](Report_Images/Report24.png) |
| 25 | The population of people, people living in cities, and people not living in cities in each country. | Yes | ![Screenshot](Report_Images/Report25.png) |
| 26 | The population of the world. | Yes | ![Screenshot](Report_Images/Report26.png) |
| 27 | The population of a continent. | Yes | ![Screenshot](Report_Images/Report27.png) |
| 28 | The population of a region. | Yes | ![Screenshot](Report_Images/Report28.png) |
| 29 | The population of a country. | Yes | ![Screenshot](Report_Images/Report29.png) |
| 30 | The population of a district. | Yes | ![Screenshot](Report_Images/Report30.png) |
| 31 | The population of a city. | Yes | ![Screenshot](Report_Images/Report31.png) |
| 32 | The number of people who speak Chinese, English, Hindi, Spanish, and Arabic from greatest number to smallest, including the percentage of the world population. | Yes | ![Screenshot](Report_Images/Report32.png) |
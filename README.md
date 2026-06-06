# Web Crawler Application

## Overview

Web Crawler is a backend application built using Java and Spring Boot that fetches webpage information from a given URL and stores the data in a MySQL database.

The application extracts webpage metadata such as title and content length, prevents duplicate URL crawling, and provides REST APIs to manage crawled data.

---

## Features

* Crawl webpages using URL input
* Extract webpage title
* Store page content length
* Prevent duplicate URL crawling
* Retrieve all crawled pages
* Search crawled pages by URL
* Delete crawled page records
* View crawl statistics
* Global exception handling

---

## Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* MySQL
* Maven

---

## API Endpoints

| Method | Endpoint             | Description           |
| ------ | -------------------- | --------------------- |
| POST   | `/crawler`           | Crawl a webpage       |
| GET    | `/crawler/pages`     | Get all crawled pages |
| GET    | `/crawler?url={url}` | Search page by URL    |
| DELETE | `/crawler/{id}`      | Delete a crawled page |
| GET    | `/crawler/stats`     | Get crawl statistics  |

---

## Project Structure

controller/
service/
repository/
entity/
dto/
exception/

---

## Learning Outcomes

* REST API Development
* Spring Boot Architecture
* Database Integration with MySQL
* JPA and Hibernate
* Exception Handling
* HTTP Client Usage
* Backend Development Best Practices

---



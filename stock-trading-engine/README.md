# Stock Trading Engine

## Project Overview

Stock Trading Engine is a Spring Boot application that simulates a stock trading platform.

Users can:

* Create users
* Add stocks
* Place buy orders
* Place sell orders
* View orders
* Cancel orders
* View trade history
* View order book

## Technologies Used

* Java 17
* Spring Boot 3
* Spring Data JPA
* MySQL
* Swagger OpenAPI
* Maven
* Bruno API Client

## Features

### User Management

* Create User
* Get All Users

### Stock Management

* Add Stock
* Get All Stocks

### Order Management

* Place Buy Order
* Place Sell Order
* Cancel Order
* Get Order By Id
* Get Orders By User
* Get All Orders

### Trade Management

* Trade History
* Trades By Stock

### Market Depth

* Order Book

## API Endpoints

### Users

POST /users

GET /users

### Stocks

POST /stocks

GET /stocks

### Orders

POST /orders/buy

POST /orders/sell

GET /orders

GET /orders/{id}

DELETE /orders/{id}

GET /orders/user/{userId}

### Trades

GET /trades/stock/{symbol}

GET /trade-history

### Order Book

GET /orderbook/{symbol}

## Database

MySQL

Database Name:

stock_trading_engine

## Swagger URL

http://localhost:8080/swagger-ui/index.html

## Author

Bharath Kumar

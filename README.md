# Video Game Store API

A Spring Boot REST API for an online video game store. Shoppers can browse
products, filter them by category, price and genre, and log in. Admins can
add, update and delete categories and products.

## Screenshots

### Home page
![Home page](images/home.png)

### Filtering by category and genre
![Filtered products](images/filter.png)

## Built with
- Java and Spring Boot
- Spring Data JPA and MySQL
- Spring Security with JWT login
- JUnit for unit tests, Insomnia for API tests

## What I worked on
- **Categories:** built the endpoints to view, add, update and delete
  categories. Only admins can make changes.
- **Search bug:** products were missing from search results.
- **Update bug:** changes to a product's stock were not being saved.
- **Unit tests:** wrote a test for each bug.

## Interesting piece of code

The search was hiding products because of one extra filter:

```java
.filter(Product::isFeatured)
```

It removed every product that wasn't featured, so only 24 of the 62 products
showed up. I wrote a unit test that failed, removed the line, and the test passed.

## How to run it
1. Run `database/create_database_videogamestore.sql` in MySQL Workbench.
2. Set the environment variables `DB_NAME=videogamestore` and `DB_PASSWORD`.
3. Run `ECommerceApplication`.
4. Open `http://localhost:8080/products`.
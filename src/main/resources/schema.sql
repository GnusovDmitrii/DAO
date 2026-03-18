CREATE TABLE IF NOT EXISTS CUSTOMERS (
                                         id INT PRIMARY KEY AUTO_INCREMENT,
                                         name VARCHAR(255) NOT NULL,
                                         surname VARCHAR(255) NOT NULL,
                                         age INT,
                                         phone_number VARCHAR(20)
    );

CREATE TABLE IF NOT EXISTS ORDERS (
                                      id INT PRIMARY KEY AUTO_INCREMENT,
                                      date DATE NOT NULL,
                                      customer_id INT NOT NULL,
                                      product_name VARCHAR(255) NOT NULL,
                                      amount DECIMAL(10, 2) NOT NULL,
                                      FOREIGN KEY (customer_id) REFERENCES CUSTOMERS(id)
    );
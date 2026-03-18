DELETE FROM ORDERS;
DELETE FROM CUSTOMERS;

ALTER TABLE CUSTOMERS ALTER COLUMN id RESTART WITH 1;
ALTER TABLE ORDERS ALTER COLUMN id RESTART WITH 1;

INSERT INTO CUSTOMERS (name, surname, age, phone_number) VALUES
                                                             ('Ivan', 'Petrov', 25, '+1234567890'),
                                                             ('Maria', 'Ivanova', 30, '+0987654321'),
                                                             ('Alexey', 'Sidorov', 35, '+1122334455'),
                                                             ('Elena', 'Smirnova', 28, '+5566778899');

INSERT INTO ORDERS (date, customer_id, product_name, amount) VALUES
                                                                 ('2024-01-15', 1, 'Laptop', 999.99),
                                                                 ('2024-01-16', 1, 'Mouse', 29.99),
                                                                 ('2024-01-17', 1, 'Keyboard', 59.99),
                                                                 ('2024-01-18', 2, 'Book', 15.50),
                                                                 ('2024-01-19', 2, 'Notebook', 8.99),
                                                                 ('2024-01-20', 3, 'Smartphone', 599.99),
                                                                 ('2024-01-21', 3, 'Headphones', 89.99);
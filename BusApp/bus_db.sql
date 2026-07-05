CREATE DATABASE IF NOT EXISTS bus_db; USE bus_db;
CREATE TABLE IF NOT EXISTS users(id INT AUTO_INCREMENT PRIMARY KEY,username VARCHAR(50),password VARCHAR(50));
INSERT INTO users(username,password) VALUES('admin','admin123');
CREATE TABLE IF NOT EXISTS bookings(id INT AUTO_INCREMENT PRIMARY KEY,passenger_name VARCHAR(100),email VARCHAR(100),route VARCHAR(100),bus_number VARCHAR(20),fare DOUBLE,travel_date DATE,status VARCHAR(20));
INSERT INTO bookings(passenger_name,email,route,bus_number,fare,travel_date,status) VALUES('Rahul Sharma','rahul@gmail.com','Bangalore-Chennai','KA01F1234',450,'2024-02-10','Confirmed'),('Priya Mehta','priya@gmail.com','Bangalore-Mysore','KA02F5678',150,'2024-02-12','Confirmed'),('Arjun Singh','arjun@gmail.com','Bangalore-Hyderabad','KA03F9012',600,'2024-02-15','Pending'),('Sneha Rao','sneha@gmail.com','Bangalore-Chennai','KA01F1234',450,'2024-02-10','Cancelled');

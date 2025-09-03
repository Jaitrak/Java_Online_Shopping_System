-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Sep 28, 2024 at 11:25 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `gp`
--

-- --------------------------------------------------------

--
-- Table structure for table `cart`
--

CREATE TABLE `cart` (
  `itemNo` int(11) NOT NULL,
  `name` varchar(255) DEFAULT NULL,
  `company` varchar(255) DEFAULT NULL,
  `colour` varchar(255) DEFAULT NULL,
  `size` varchar(255) DEFAULT NULL,
  `price` int(11) DEFAULT NULL,
  `rating` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `payments`
--

CREATE TABLE `payments` (
  `bill_number` int(11) NOT NULL,
  `customer_name` varchar(255) DEFAULT NULL,
  `customer_number` varchar(255) DEFAULT NULL,
  `purchase_date` varchar(50) NOT NULL,
  `purchased_items_name` varchar(255) DEFAULT NULL,
  `items_id` varchar(255) DEFAULT NULL,
  `amount` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payments`
--

INSERT INTO `payments` (`bill_number`, `customer_name`, `customer_number`, `purchase_date`, `purchased_items_name`, `items_id`, `amount`) VALUES
(6, 'Jepil', '1234567890', '23-08-2024', 'TV', '1', 50000);

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `product_id` int(11) NOT NULL,
  `product_name` varchar(255) DEFAULT NULL,
  `brand` varchar(255) DEFAULT NULL,
  `colour` varchar(100) NOT NULL,
  `model` varchar(255) DEFAULT NULL,
  `size` varchar(200) DEFAULT NULL,
  `rating` int(11) NOT NULL,
  `price` int(11) DEFAULT NULL,
  `warranty` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`product_id`, `product_name`, `brand`, `colour`, `model`, `size`, `rating`, `price`, `warranty`) VALUES
(1, 'TV', 'Vu', 'black', 'UK07', '55', 5, 23000, 2),
(2, 'TV', 'LG', 'black', 'lg-slim(wallpaper)', '88-inches', 9, 1200000, 4),
(3, 'TV', 'Xiaomi', 'black', 'VW', '50-inches', 8, 20000, 3),
(4, 'TV', 'Samsung', 'black', 'DuE-77(4k)', '45-inches', 7, 35000, 4),
(5, 'TV', 'Haier', 'black', 'HD(ready-smart)', '40-inches', 6, 28000, 5),
(6, 'mobile', 'apple', 'metal black', 'iphone-16(pro)', '15.5cm', 8, 140000, 1),
(7, 'mobile', 'Samsung', 'Astral gray', 's24(Ultra)', '17.25cm', 9, 120000, 1),
(8, 'mobile', 'One-Plush', 'Milky White', 'Nord 2T', '15.6cm', 7, 30000, 1),
(9, 'mobile ', 'Motorola', 'shiny purple', 'razr-50', '17.8cm', 8, 80000, 1),
(10, 'mobile', 'Poco', 'orient blue', 'P3(pro)', '15.4cm', 7, 20000, 1),
(11, 'Fridge', 'Whirlpool', 'sapphire bloom-Z', 'VL3', '150(liters)', 8, 14000, 2),
(12, 'Fridge', 'LG', 'Diamond Black', ' 242L', '528(liters)', 7, 30000, 3),
(13, 'Fridge', 'Samsung', 'fire red', '183L', '200(liters)', 9, 12000, 2),
(14, 'Fridge', 'Godrej', 'Mate gray', 'RD EDGE', '180(liters)', 8, 15000, 2),
(15, 'Fridge', 'BOSCH', 'metal flex gray', 'CMC 33So3', '303(liters)', 7, 28000, 4),
(16, 'Washing-Machine', 'Samsung', 'black', 'Eco bubble', '8(kg)', 8, 35000, 1),
(17, 'Washing-Machine', 'LG', 'milky white', 'Jet Dry', '7(kg)', 7, 11000, 1),
(18, 'Washing-Machine', 'IFB', 'Dark-Gray', 'thunder-bolt', '8(Kg)', 9, 65000, 2),
(19, 'Washing-Machine', 'Whirlpool', 'black', 'WM5YMW', '7(Kg)', 7, 14000, 1),
(20, 'Washing-Machine', 'Panasonic', 'black', 'XY13', '7(Kg)', 8, 15000, 2),
(21, 'Speaker', 'JBL', 'black', 'mini-420', '', 8, 2500, 1),
(22, 'Speaker', 'Zebronics', 'black', 'Zab-Juke', '', 10, 10000, 1),
(23, 'Speaker', 'Philips', 'black', 'TAXW-160', NULL, 9, 18000, 1),
(24, 'Speaker', 'boAt', 'black', 'stone-352', NULL, 7, 1500, 1),
(25, 'Speaker', 'boult', 'black', 'Z-40', NULL, 8, 3500, 1),
(26, 'T-shirt', 'Allen Solly', 'black & blue', NULL, 'XL,2XL,3XL ', 8, 1200, NULL),
(27, 'T-shirt', 'Cantabile', 'red ', NULL, 'XL,2XL,3XL', 9, 1199, NULL),
(28, 'T-shirt', 'Rare Rabbit', 'purple & lime green', NULL, 'XL,2XL,3XL', 8, 1699, NULL),
(29, 'T-shirt', 'Polo', 'sky blue', '', 'XL,2XL,3XL', 7, 1299, NULL),
(30, 'T-shirt', 'Peter England', 'off-white ', NULL, 'XL,2XL,3XL', 9, 799, NULL),
(31, 'Shirt', 'Arrow', 'Irish Purple', NULL, '42', 7, 1800, NULL),
(32, 'Shirt', 'Tommy Hilfiger', 'black', NULL, '46', 8, 2500, NULL),
(33, 'Shirt', 'Levi\'s', 'Light Brown', NULL, '36', 6, 1700, NULL),
(34, 'Shirt', 'Van Heusen', 'Green', NULL, '46', 9, 2670, NULL),
(35, 'Shirt', 'Zara', 'Navy-blue', NULL, '43', 8, 5999, NULL),
(36, 'Watch', 'Fitbit', 'Silver', 'WOFEM643FJ', NULL, 9, 2800, 1),
(37, 'Watch', 'Hublot', 'White', 'CRON42XS', NULL, 7, 250000, 1),
(38, 'Watch', 'Casio', 'blue', 'SKR95FJ', NULL, 8, 17000, 1),
(39, 'Watch', 'Fastrack', 'Black', 'XV45Z', NULL, 9, 7000, 1),
(40, 'Watch', 'Titan', 'Golden', 'ZDW30', NULL, 8, 10000, 1),
(41, 'Jeans', 'Lee Cooper', 'Black', NULL, '36', 8, 1800, NULL),
(42, 'Jeans', 'Alley Solly', 'Sky Blue', NULL, '38', 9, 2000, NULL),
(43, 'Jeans', 'Levi\'s', 'Black', NULL, '40', 7, 1699, NULL),
(44, 'Jeans', 'Pepe', 'Dark Blue', NULL, '36', 5, 1200, NULL),
(45, 'Jeans', 'Wrangler', 'Black', NULL, '40', 6, 1500, NULL),
(46, 'Sneakers', 'Nike', 'White', NULL, 'UK-11', 8, 6500, NULL),
(47, 'Sneakers', 'Skechers', 'Gray', NULL, 'UK-9', 7, 8000, NULL),
(48, 'Sneakers', 'Lee Cooper', 'Green', '', 'UK-12', 9, 3500, NULL),
(49, 'Sneakers', 'Bata', 'Black', NULL, 'UK-10', 8, 5000, NULL),
(50, 'Sneakers', 'Red Cliffe', 'Pink', NULL, 'UK-12', 9, 4000, NULL);

-- --------------------------------------------------------

--
-- Table structure for table `signin`
--

CREATE TABLE `signin` (
  `Name` varchar(255) NOT NULL,
  `Gmail` varchar(255) DEFAULT NULL,
  `Password` varchar(255) DEFAULT NULL,
  `Phonenumber` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `signin`
--

INSERT INTO `signin` (`Name`, `Gmail`, `Password`, `Phonenumber`) VALUES
('harshil', 'harshilbharwad27@gmail.com', '3306', '2483849348'),
('Jepil', 'jepil7@gmail.com', '123456', '1234567890');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `cart`
--
ALTER TABLE `cart`
  ADD PRIMARY KEY (`itemNo`);

--
-- Indexes for table `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`bill_number`);

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`product_id`);

--
-- Indexes for table `signin`
--
ALTER TABLE `signin`
  ADD PRIMARY KEY (`Name`),
  ADD UNIQUE KEY `Phonenumber` (`Phonenumber`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `cart`
--
ALTER TABLE `cart`
  MODIFY `itemNo` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `payments`
--
ALTER TABLE `payments`
  MODIFY `bill_number` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=50;

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `product_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=51;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

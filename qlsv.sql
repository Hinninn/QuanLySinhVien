-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Sep 14, 2025 at 04:33 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `qlsv`
--

-- --------------------------------------------------------

--
-- Table structure for table `sinhvien`
--

CREATE TABLE `sinhvien` (
  `maSV` varchar(10) NOT NULL,
  `hoTen` varchar(100) NOT NULL,
  `ngaySinh` date NOT NULL,
  `nganhDaoTao` enum('CNTT','KTPM') NOT NULL,
  `diemTB` double NOT NULL CHECK (`diemTB` >= 0 and `diemTB` <= 10),
  `lopSH` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `sinhvien`
--

INSERT INTO `sinhvien` (`maSV`, `hoTen`, `ngaySinh`, `nganhDaoTao`, `diemTB`, `lopSH`) VALUES
('4551050003', 'Le Van C', '2000-11-10', 'CNTT', 6.8, 'D17CNTT1'),
('4551050004', 'Pham Thi D', '2002-07-10', 'CNTT', 9, 'D17CNTT2'),
('4551050005', 'Do Van E', '2003-06-30', 'CNTT', 5.9, 'D17CNTT2'),
('4551050078', '1', '2004-10-05', 'CNTT', 1, '1'),
('4551090001', 'Nguyen Van F', '2002-01-15', 'KTPM', 8.7, 'D17KTPM1'),
('4551090002', 'Tran Van G', '2003-03-05', 'KTPM', 7.1, 'D17KTPM1'),
('4551090003', 'Pham Thi H', '2001-09-18', 'KTPM', 6, 'D17KTPM1'),
('4551090004', 'Bui Van I', '2000-04-25', 'KTPM', 8.5, 'D17KTPM2'),
('4551090005', 'Le Thi J', '2001-06-17', 'KTPM', 9.1, 'D17KTPM2');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `sinhvien`
--
ALTER TABLE `sinhvien`
  ADD PRIMARY KEY (`maSV`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

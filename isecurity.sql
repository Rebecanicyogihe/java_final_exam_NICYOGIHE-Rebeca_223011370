-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Dec 19, 2025 at 04:16 AM
-- Server version: 8.3.0
-- PHP Version: 8.2.18

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `isecurity`
--

-- --------------------------------------------------------

--
-- Table structure for table `accesslogs`
--

DROP TABLE IF EXISTS `accesslogs`;
CREATE TABLE IF NOT EXISTS `accesslogs` (
  `LogID` int NOT NULL AUTO_INCREMENT,
  `UserID` int DEFAULT NULL,
  `Action` varchar(100) DEFAULT NULL,
  `Timestamp` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`LogID`),
  KEY `UserID` (`UserID`)
) ENGINE=MyISAM AUTO_INCREMENT=73 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `accesslogs`
--

INSERT INTO `accesslogs` (`LogID`, `UserID`, `Action`, `Timestamp`) VALUES
(1, 1, 'Admin Login', '2025-10-29 15:44:28'),
(2, 2, 'Officer Login', '2025-10-29 15:44:28'),
(3, 3, 'Officer Login', '2025-10-29 15:44:28'),
(4, 4, 'Profile Viewed', '2025-10-29 15:44:28'),
(5, 5, 'Login Failed', '2025-10-29 15:44:28'),
(6, 6, 'User Logout', '2025-10-29 15:44:28'),
(7, 7, 'Viewed Security Report', '2025-10-29 15:44:28'),
(8, 8, 'Changed Password', '2025-10-29 15:44:28'),
(9, 9, 'Logout', '2025-10-29 15:44:28'),
(10, 10, 'Logged In', '2025-10-29 15:44:28'),
(11, 1, 'Admin Login', '2025-10-30 10:47:27'),
(12, 1, 'Admin Login', '2025-10-30 10:50:59'),
(13, 1, 'Admin Login', '2025-10-30 11:01:38'),
(14, 1, 'Admin Login', '2025-10-31 12:05:04'),
(15, 1, 'Admin Login', '2025-11-02 21:40:53'),
(16, 1, 'Admin Login', '2025-11-02 22:20:38'),
(17, 1, 'Admin Login', '2025-11-05 09:19:25'),
(18, 1, 'Admin Login', '2025-11-05 09:21:38'),
(19, 1, 'Login Failed', '2025-11-05 09:27:05'),
(20, 1, 'Admin Login', '2025-11-05 09:27:12'),
(21, 1, 'Admin Login', '2025-11-08 12:10:26'),
(22, 1, 'Admin Login', '2025-11-08 17:42:18'),
(23, 1, 'Admin Login', '2025-11-08 19:04:40'),
(24, 1, 'Admin Login', '2025-11-08 19:05:02'),
(25, 1, 'Admin Login', '2025-11-08 19:05:20'),
(26, 1, 'Admin Login', '2025-11-10 13:39:04'),
(27, 4, 'Employee Login', '2025-11-10 13:42:18'),
(28, 2, 'Security Officer Login', '2025-11-10 13:43:34'),
(29, 4, 'Employee Login', '2025-11-10 13:44:46'),
(30, 1, 'Admin Login', '2025-11-10 13:46:18'),
(31, 17, 'Employee Login', '2025-11-10 13:48:09'),
(32, 1, 'Admin Login', '2025-11-10 13:54:15'),
(33, 4, 'Employee Login', '2025-11-10 13:54:39'),
(34, 2, 'Security Officer Login', '2025-11-10 13:55:16'),
(35, 4, 'Employee Login', '2025-11-10 14:00:39'),
(36, 4, 'Employee Login', '2025-11-10 14:13:21'),
(37, 4, 'Employee Login', '2025-11-10 14:16:27'),
(38, 4, 'Employee Login', '2025-11-10 14:16:59'),
(39, 2, 'Login Failed', '2025-11-10 14:18:16'),
(40, 2, 'Security Officer Login', '2025-11-10 14:18:26'),
(41, 2, 'Security Officer Login', '2025-11-10 14:24:15'),
(42, 2, 'Security Officer Login', '2025-11-10 14:30:54'),
(43, 2, 'Security Officer Login', '2025-11-10 14:31:16'),
(44, 2, 'Login Failed', '2025-11-10 14:46:53'),
(45, 2, 'Security Officer Login', '2025-11-10 14:47:04'),
(46, 17, 'Employee Login', '2025-11-10 14:49:52'),
(47, 2, 'Security Officer Login', '2025-11-10 14:50:43'),
(48, 2, 'Login Failed', '2025-11-10 14:52:30'),
(49, 2, 'Security Officer Login', '2025-11-10 14:52:51'),
(50, 17, 'Employee Login', '2025-11-10 14:53:11'),
(51, 1, 'Admin Login', '2025-11-10 14:55:46'),
(52, 2, 'Security Officer Login', '2025-11-10 14:57:20'),
(53, 17, 'Employee Login', '2025-11-10 14:57:50'),
(54, 5, 'Employee Login', '2025-11-10 14:59:18'),
(55, 1, 'Admin Login', '2025-11-11 12:11:15'),
(56, 2, 'Security Officer Login', '2025-11-11 12:11:41'),
(57, 2, 'Security Officer Login', '2025-11-11 12:18:42'),
(58, 6, 'Employee Login', '2025-11-11 13:01:31'),
(59, 6, 'Login Failed', '2025-11-11 13:09:02'),
(60, 6, 'Employee Login', '2025-11-11 13:09:11'),
(61, 1, 'Admin Login', '2025-11-15 17:18:53'),
(62, 17, 'Employee Login', '2025-11-15 17:20:31'),
(63, 17, 'Employee Login', '2025-11-15 17:50:00'),
(64, 17, 'Employee Login', '2025-11-15 17:50:18'),
(65, 17, 'Employee Login', '2025-11-15 17:51:15'),
(66, 17, 'Employee Login', '2025-11-15 17:52:33'),
(67, 2, 'Security Officer Login', '2025-11-15 17:53:29'),
(68, 11, 'Employee Login', '2025-11-15 17:55:59'),
(69, 11, 'Employee Login', '2025-11-15 17:56:24'),
(70, 2, 'Security Officer Login', '2025-11-15 17:56:44'),
(71, 17, 'Employee Login', '2025-11-15 17:57:04'),
(72, 1, 'Admin Login', '2025-11-15 17:57:34');

-- --------------------------------------------------------

--
-- Table structure for table `employees`
--

DROP TABLE IF EXISTS `employees`;
CREATE TABLE IF NOT EXISTS `employees` (
  `EmpID` int NOT NULL AUTO_INCREMENT,
  `FullName` varchar(100) DEFAULT NULL,
  `Position` varchar(50) DEFAULT NULL,
  `UserID` int DEFAULT NULL,
  PRIMARY KEY (`EmpID`),
  KEY `FK_Employees_Users` (`UserID`)
) ENGINE=MyISAM AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `employees`
--

INSERT INTO `employees` (`EmpID`, `FullName`, `Position`, `UserID`) VALUES
(1, 'Alice Mukamana', 'Security Officer', NULL),
(2, 'Jean Claude Uwizeye', 'System Administrator', NULL),
(3, 'Grace Uwimana', 'Network Technician', NULL),
(4, 'David Nshimiyimana', 'Database Analyst', NULL),
(5, 'Claudine Iryamukuru', 'Surveillance Operator', NULL),
(6, 'Emmanuel Rukundo', 'Cybersecurity Specialist', NULL),
(7, 'Aline Nyirabagenzi', 'Access Control Officer', NULL),
(8, 'Patrick Mugisha', 'Incident Response Analyst', NULL),
(9, 'Beatrice Uwera', 'Technical Support Officer', NULL),
(10, 'Innocent Habimana', 'Data Protection Officer', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `roles`
--

DROP TABLE IF EXISTS `roles`;
CREATE TABLE IF NOT EXISTS `roles` (
  `RoleID` int NOT NULL AUTO_INCREMENT,
  `RoleName` varchar(50) NOT NULL,
  PRIMARY KEY (`RoleID`),
  UNIQUE KEY `RoleName` (`RoleName`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `roles`
--

INSERT INTO `roles` (`RoleID`, `RoleName`) VALUES
(1, 'Admin'),
(2, 'Security Officer'),
(3, 'Employee');

-- --------------------------------------------------------

--
-- Table structure for table `securityevents`
--

DROP TABLE IF EXISTS `securityevents`;
CREATE TABLE IF NOT EXISTS `securityevents` (
  `EventID` int NOT NULL AUTO_INCREMENT,
  `EventType` varchar(50) DEFAULT NULL,
  `Description` text,
  `Message` varchar(255) DEFAULT NULL,
  `EventTime` datetime DEFAULT CURRENT_TIMESTAMP,
  `UserID` int DEFAULT NULL,
  PRIMARY KEY (`EventID`),
  KEY `UserID` (`UserID`)
) ENGINE=MyISAM AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `securityevents`
--

INSERT INTO `securityevents` (`EventID`, `EventType`, `Description`, `Message`, `EventTime`, `UserID`) VALUES
(1, 'Login Failed', NULL, 'Incorrect password attempt', '2025-10-29 15:47:36', 5),
(2, 'Unauthorized Access', NULL, 'Attempt to access admin panel', '2025-10-29 15:47:36', 7),
(3, 'Suspicious Activity', NULL, 'Multiple login attempts', '2025-10-29 15:47:36', 9),
(4, 'Account Locked', NULL, 'Too many failed logins', '2025-10-29 15:47:36', 5),
(5, 'Security Alert', NULL, 'Restricted file access', '2025-10-29 15:47:36', 8),
(6, 'Password Breach', NULL, 'Password exposed', '2025-10-29 15:47:36', 6),
(7, 'Login Failed', NULL, 'Wrong password input', '2025-10-29 15:47:36', 10),
(8, 'Unauthorized Access', NULL, 'Attempt to open CCTV panel', '2025-10-29 15:47:36', 4),
(9, 'Suspicious Activity', NULL, 'Unusual login time', '2025-10-29 15:47:36', 3),
(10, 'System Error', NULL, 'Unexpected crash detected', '2025-10-29 15:47:36', 2);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
CREATE TABLE IF NOT EXISTS `users` (
  `UserID` int NOT NULL AUTO_INCREMENT,
  `FullName` varchar(100) DEFAULT NULL,
  `Username` varchar(50) NOT NULL,
  `Password` varchar(255) NOT NULL,
  `Email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL,
  `Phone` varchar(20) DEFAULT NULL,
  `RoleID` int DEFAULT NULL,
  `Status` enum('Active','Inactive') DEFAULT 'Active',
  `CreatedAt` datetime DEFAULT CURRENT_TIMESTAMP,
  `LastLogin` datetime DEFAULT NULL,
  PRIMARY KEY (`UserID`),
  UNIQUE KEY `Username` (`Username`),
  UNIQUE KEY `Email` (`Email`),
  KEY `RoleID` (`RoleID`)
) ENGINE=MyISAM AUTO_INCREMENT=18 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`UserID`, `FullName`, `Username`, `Password`, `Email`, `Phone`, `RoleID`, `Status`, `CreatedAt`, `LastLogin`) VALUES
(1, 'Rebecca', 'Becca', '12345', 'becca@gmail.com', '0788000001', 1, 'Active', '2025-10-29 15:44:07', '2025-11-15 17:57:34'),
(2, 'Alice Officer', 'alice', 'pass123', 'alice@security.com', '0788000002', 2, 'Active', '2025-10-29 15:44:07', '2025-11-15 17:56:44'),
(3, 'Brian Officer', 'brian', 'pass123', 'brian@security.com', '0788000003', 2, 'Active', '2025-10-29 15:44:07', NULL),
(4, 'Charles Employee', 'charles', 'pass123', 'charles@security.com', '0788000004', 3, 'Active', '2025-10-29 15:44:07', NULL),
(5, 'Diane Employee', 'diane', 'pass123', 'diane@security.com', '0788000005', 3, 'Active', '2025-10-29 15:44:07', NULL),
(6, 'Ethan Employee', 'ethan', 'pass123', 'ethan@security.com', '0788000006', 3, 'Active', '2025-10-29 15:44:07', NULL),
(11, 'kangabe', 'Belise', '9876', 'belise@gmail.com', '0784444465', 3, 'Active', '2025-10-30 10:50:40', '2025-11-15 17:56:25'),
(8, 'George Employee', 'george', '', 'george@security.com', '0788000008', 2, 'Active', '2025-10-29 15:44:07', NULL),
(12, NULL, 'Leandre', '123', 'admin@gmail.com', NULL, 3, 'Active', '2025-10-30 10:59:37', NULL),
(10, 'Isaac Employee', 'isaac', '123', 'isaac@security.com', '0788000010', 3, 'Active', '2025-10-29 15:44:07', NULL),
(13, NULL, 'Bernard', '123', NULL, NULL, 3, 'Active', '2025-10-30 11:02:00', NULL),
(14, NULL, 'Adolphe', '123', NULL, NULL, 3, 'Active', '2025-10-30 11:02:26', NULL),
(15, NULL, 'Evode', '123', NULL, NULL, 2, 'Active', '2025-10-30 11:02:57', NULL),
(16, NULL, 'Ikirezi', '9876', NULL, NULL, 2, 'Active', '2025-10-31 12:06:41', NULL),
(17, 'AFRICAN GIANT', 'GIANT', '12', 'g@gmail.com', '0790000000', 3, 'Active', '2025-11-10 13:47:55', '2025-11-15 17:57:04');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

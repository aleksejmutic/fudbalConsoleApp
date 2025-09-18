-- MySQL dump 10.13  Distrib 9.3.0, for Win64 (x86_64)
--
-- Host: localhost    Database: fudbal
-- ------------------------------------------------------
-- Server version	9.3.0

CREATE DATABASE IF NOT EXISTS fudbal;
USE fudbal;

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `igraci`
--

DROP TABLE IF EXISTS `igraci`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `igraci` (
  `igrac_id` int NOT NULL AUTO_INCREMENT,
  `ime` varchar(100) NOT NULL,
  `prezime` varchar(100) NOT NULL,
  `pozicija` varchar(50) DEFAULT NULL,
  `tim_id` int DEFAULT NULL,
  `broj_golova` int DEFAULT 0,
  PRIMARY KEY (`igrac_id`),
  KEY `igraci_ibfk_1` (`tim_id`),
  CONSTRAINT `igraci_ibfk_1` FOREIGN KEY (`tim_id`) REFERENCES `timovi` (`tim_id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table
--

LOCK TABLES `igraci` WRITE;
/*!40000 ALTER TABLE `igraci` DISABLE KEYS */;
INSERT INTO igraci (ime, prezime, pozicija, tim_id, broj_golova) VALUES
('Marko', 'Petrović', 'Napadač', 1, 12),
('Nikola', 'Jovanović', 'Odbrana', 2, 1),
('Stefan', 'Nikolić', 'Golman', 3, 0),
('Ivan', 'Simić', 'Vezni', 4, 5),
('Luka', 'Matić', 'Napadač', 5, 8),
('Đorđe', 'Milinković', 'Vezni', 6, 4),
('Petar', 'Ilić', 'Odbrana', 7, 2),
('Aleksa', 'Stojanov', 'Golman', 8, 0),
('Vladimir', 'Živković', 'Napadač', 9, 10),
('Nemanja', 'Đukić', 'Odbrana', 10, 3);

/*!40000 ALTER TABLE `igraci` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `mecevi`
--

DROP TABLE IF EXISTS `mecevi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `mecevi` (
  `mec_id` int NOT NULL AUTO_INCREMENT,
  `domacin_id` int DEFAULT NULL,
  `gost_id` int DEFAULT NULL,
  `datum` date NOT NULL,
  `rezultat` varchar(10) DEFAULT NULL,
  `tip_utakmice` varchar(10) DEFAULT NULL,
  `mjesto_odigravanja` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`mec_id`),
  KEY `mecevi_ibfk_1` (`domacin_id`),
  KEY `mecevi_ibfk_2` (`gost_id`),
  CONSTRAINT `mecevi_ibfk_1` FOREIGN KEY (`domacin_id`) REFERENCES `timovi` (`tim_id`) ON DELETE SET NULL,
  CONSTRAINT `mecevi_ibfk_2` FOREIGN KEY (`gost_id`) REFERENCES `timovi` (`tim_id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `mecevi`
--

LOCK TABLES `mecevi` WRITE;
/*!40000 ALTER TABLE `mecevi` DISABLE KEYS */;
INSERT INTO mecevi (domacin_id, gost_id, datum, rezultat, tip_utakmice, mjesto_odigravanja) VALUES
(1, 2, '2024-09-01', '2:1', 'kolo', 'Stadion Rajko Mitić'),
(3, 4, '2024-09-02', '1:1', 'kup', 'Stadion Karađorđe'),
(5, 6, '2024-09-03', '3:2', 'kolo', 'Stadion Čukarički'),
(7, 8, '2024-09-04', '0:0', 'kup', 'TSC Arena'),
(9, 10, '2024-09-05', '1:3', 'kolo', 'Stadion Radnik'),
(1, 3, '2024-09-06', '2:0', 'kolo', 'Stadion Rajko Mitić'),
(2, 4, '2024-09-07', '0:1', 'kup', 'Stadion Partizan'),
(5, 7, '2024-09-08', '1:2', 'kolo', 'Stadion Čukarički'),
(6, 8, '2024-09-09', '4:2', 'kolo', 'Stadion Mladost'),
(9, 1, '2024-09-10', '0:2', 'kup', 'Stadion Radnik');

/*!40000 ALTER TABLE `mecevi` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `timovi`
--

DROP TABLE IF EXISTS `timovi`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `timovi` (
  `tim_id` int NOT NULL AUTO_INCREMENT,
  `naziv` varchar(100) NOT NULL,
  `grad` varchar(100) NOT NULL,
  `godina_osnivanja` int DEFAULT NULL,
  `stadion` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`tim_id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `timovi`
--

LOCK TABLES `timovi` WRITE;
/*!40000 ALTER TABLE `timovi` DISABLE KEYS */;

INSERT INTO timovi (tim_id, naziv, grad, godina_osnivanja, stadion) VALUES
(1, 'Crvena Zvezda', 'Beograd', 1945, 'Rajko Mitić'),
(2, 'Partizan', 'Beograd', 1945, 'Partizan'),
(3, 'Vojvodina', 'Novi Sad', 1914, 'Karađorđe'),
(4, 'Radnički', 'Niš', 1923, 'Čair'),
(5, 'Čukarički', 'Beograd', 1926, 'Čukarički stadion'),
(6, 'Napredak', 'Kruševac', 1946, 'Mladost'),
(7, 'TSC', 'Bačka Topola', 1913, 'TSC Arena'),
(8, 'Spartak', 'Subotica', 1945, 'Subotica City Stadium'),
(9, 'Radnik', 'Surdulica', 1926, 'Surdulica Stadium'),
(10, 'Mladost', 'Lučani', 1952, 'Stadion FK Mladost');

/*!40000 ALTER TABLE `timovi` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-29  2:09:22

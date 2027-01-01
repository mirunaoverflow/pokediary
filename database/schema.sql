-- PokeDiary database schema (schema only; no personal or sample records).
-- Create the database first: CREATE DATABASE pokediary CHARACTER SET utf8mb4;
USE pokediary;

-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Jan 19, 2026 at 12:34 AM
-- Server version: 8.4.7
-- PHP Version: 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pokediary`
--

-- --------------------------------------------------------

--
-- Table structure for table `achat`
--

DROP TABLE IF EXISTS `achat`;
CREATE TABLE IF NOT EXISTS `achat` (
  `utilisateurId` int NOT NULL,
  `articleId` int NOT NULL,
  `actif` tinyint(1) NOT NULL,
  PRIMARY KEY (`utilisateurId`,`articleId`),
  KEY `fk1` (`utilisateurId`),
  KEY `fk2` (`articleId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `article`
--

DROP TABLE IF EXISTS `article`;
CREATE TABLE IF NOT EXISTS `article` (
  `articleId` int NOT NULL AUTO_INCREMENT,
  `nomArticle` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `cheminSpriteArt` varchar(200) COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`articleId`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `citation`
--

DROP TABLE IF EXISTS `citation`;
CREATE TABLE IF NOT EXISTS `citation` (
  `citationId` int NOT NULL AUTO_INCREMENT,
  `citationtxt` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`citationId`)
) ENGINE=MyISAM AUTO_INCREMENT=12 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `emotion`
--

DROP TABLE IF EXISTS `emotion`;
CREATE TABLE IF NOT EXISTS `emotion` (
  `emotionId` int NOT NULL AUTO_INCREMENT,
  `nomEmotion` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `cheminSpriteEmo` varchar(200) COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`emotionId`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `histotache`
--

DROP TABLE IF EXISTS `histotache`;
CREATE TABLE IF NOT EXISTS `histotache` (
  `histoTacheId` int NOT NULL AUTO_INCREMENT,
  `dateDebut` date DEFAULT NULL,
  `dateAccomplissement` date DEFAULT NULL,
  `description` varchar(200) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `utilisateurId` int DEFAULT NULL,
  PRIMARY KEY (`histoTacheId`)
) ENGINE=InnoDB AUTO_INCREMENT=166 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `inventaire`
--

DROP TABLE IF EXISTS `inventaire`;
CREATE TABLE IF NOT EXISTS `inventaire` (
  `pokemonId` int NOT NULL,
  `utilisateurId` int NOT NULL,
  `bonheur` int DEFAULT NULL,
  PRIMARY KEY (`pokemonId`,`utilisateurId`),
  KEY `fkInv2` (`utilisateurId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `journal`
--

DROP TABLE IF EXISTS `journal`;
CREATE TABLE IF NOT EXISTS `journal` (
  `journalId` int NOT NULL AUTO_INCREMENT,
  `utilisateurId` int DEFAULT NULL,
  `emotionId` int DEFAULT NULL,
  `dateJournal` date DEFAULT NULL,
  `entree` text COLLATE utf8mb4_general_ci,
  PRIMARY KEY (`journalId`),
  UNIQUE KEY `uniq_user_date` (`utilisateurId`,`dateJournal`),
  KEY `utilisateurId` (`utilisateurId`),
  KEY `emotionId` (`emotionId`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `pokemon`
--

DROP TABLE IF EXISTS `pokemon`;
CREATE TABLE IF NOT EXISTS `pokemon` (
  `pokemonId` int NOT NULL AUTO_INCREMENT,
  `nom` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `bonheurMax` int DEFAULT NULL,
  `cheminSpritePoke` varchar(200) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `evolutionId` int DEFAULT NULL,
  PRIMARY KEY (`pokemonId`),
  KEY `fk1Pokemon` (`evolutionId`)
) ENGINE=InnoDB AUTO_INCREMENT=25 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

-- --------------------------------------------------------

--
-- Table structure for table `tache`
--

DROP TABLE IF EXISTS `tache`;
CREATE TABLE IF NOT EXISTS `tache` (
  `tacheId` int NOT NULL AUTO_INCREMENT,
  `dateDebut` date DEFAULT NULL,
  `points` int DEFAULT NULL,
  `utilisateurId` int DEFAULT NULL,
  `description` varchar(200) COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`tacheId`),
  KEY `utilisateurId` (`utilisateurId`)
) ENGINE=InnoDB AUTO_INCREMENT=146 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Triggers `tache`
--
DROP TRIGGER IF EXISTS `trg_tache_accomplie`;
DELIMITER $$
CREATE TRIGGER `trg_tache_accomplie` BEFORE DELETE ON `tache` FOR EACH ROW BEGIN
    INSERT INTO histotache (
        dateDebut,
        dateAccomplissement,
        description,
        utilisateurId
    )
    VALUES (
        OLD.dateDebut,
        CURRENT_DATE,
        OLD.description,
        OLD.utilisateurId
    );
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `utilisateur`
--

DROP TABLE IF EXISTS `utilisateur`;
CREATE TABLE IF NOT EXISTS `utilisateur` (
  `utilisateurId` int NOT NULL AUTO_INCREMENT,
  `pseudo` varchar(100) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `nbPoints` int DEFAULT NULL,
  `mdp` varchar(150) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `pokemonAfficheId` int DEFAULT NULL,
  PRIMARY KEY (`utilisateurId`),
  KEY `fk_pokemonAfficheId` (`pokemonAfficheId`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
--

--
-- Static catalogue data used by the application (no user-linked records).

INSERT INTO `article` (`articleId`, `nomArticle`, `cheminSpriteArt`) VALUES
(1, 'Sparkles', '/img/sparkles.png'),
(2, 'Heart', '/img/heart.png'),
(3, 'Halo', '/img/halo.png');

INSERT INTO `citation` (`citationId`, `citationtxt`) VALUES
(1, 'If you dont STRUGGLE you dont improve.'),
(2, 'You can be anything you want to be.'),
(3, 'HARDEN for now, things will get better.'),
(4, 'Never let your fire burn out.'),
(5, 'No dream is too Farfetchd.'),
(6, 'Some of us are just late bloomers.'),
(7, 'Things arent always what they seem to be.'),
(8, 'It can be hard to find the right words.'),
(9, 'You can be a shining star!'),
(10, 'Keep calm and PORYGON.'),
(11, 'You can conquer your fearows.');

INSERT INTO `emotion` (`emotionId`, `nomEmotion`, `cheminSpriteEmo`) VALUES
(1, 'angry', '/img/angry.png'),
(2, 'annoyed', '/img/annoyed.png'),
(3, 'happy', '/img/happy.png'),
(4, 'sad', '/img/sad.png'),
(5, 'weird', '/img/weird.png');

INSERT INTO `pokemon` (`pokemonId`, `nom`, `bonheurMax`, `cheminSpritePoke`, `evolutionId`) VALUES
(1, 'Decidueye', 300, '/img/decidueye.png', NULL),
(2, 'Dartrix', 200, '/img/dartrix.png', 1),
(3, 'Rowlet', 80, '/img/rowlet.png', 2),
(4, 'Incineroar', 300, '/img/incineroar.png', NULL),
(5, 'Torracat', 200, '/img/torracat.png', 4),
(6, 'Litten', 80, '/img/litten.png', 5),
(7, 'Primarina', 300, '/img/primarina.png', NULL),
(8, 'Brionne', 200, '/img/brionne.png', 7),
(9, 'Popplio', 80, '/img/popplio.png', 8),
(10, 'Torterra', 300, '/img/torterra.png', NULL),
(11, 'Grotle', 200, '/img/grotle.png', 10),
(12, 'Turtwig', 80, '/img/turtwig.png', 11),
(13, 'Infernape', 300, '/img/infernape.png', NULL),
(14, 'Monferno', 200, '/img/monferno.png', 13),
(15, 'Chimchar', 80, '/img/chimchar.png', 14),
(16, 'Empoleon', 300, '/img/empoleon.png', NULL),
(17, 'Prinplup', 200, '/img/prinplup.png', 16),
(18, 'Piplup', 80, '/img/piplup.png', 17),
(19, 'Rowlet egg', 20, '/img/egg.png', 3),
(20, 'Litten egg', 20, '/img/egg.png', 6),
(21, 'Popplio egg', 20, '/img/egg.png', 9),
(22, 'Turtwig egg', 20, '/img/egg.png', 12),
(23, 'Chimchar egg', 20, '/img/egg.png', 15),
(24, 'Piplup egg', 20, '/img/egg.png', 18);

-- Constraints for dumped tables
--

--
-- Constraints for table `achat`
--
ALTER TABLE `achat`
  ADD CONSTRAINT `fk1` FOREIGN KEY (`utilisateurId`) REFERENCES `utilisateur` (`utilisateurId`),
  ADD CONSTRAINT `fk2` FOREIGN KEY (`articleId`) REFERENCES `article` (`articleId`);

--
-- Constraints for table `inventaire`
--
ALTER TABLE `inventaire`
  ADD CONSTRAINT `fkInv1` FOREIGN KEY (`pokemonId`) REFERENCES `pokemon` (`pokemonId`),
  ADD CONSTRAINT `fkInv2` FOREIGN KEY (`utilisateurId`) REFERENCES `utilisateur` (`utilisateurId`);

--
-- Constraints for table `journal`
--
ALTER TABLE `journal`
  ADD CONSTRAINT `journal_ibfk_1` FOREIGN KEY (`utilisateurId`) REFERENCES `utilisateur` (`utilisateurId`),
  ADD CONSTRAINT `journal_ibfk_2` FOREIGN KEY (`emotionId`) REFERENCES `emotion` (`emotionId`);

--
-- Constraints for table `pokemon`
--
ALTER TABLE `pokemon`
  ADD CONSTRAINT `fk1Pokemon` FOREIGN KEY (`evolutionId`) REFERENCES `pokemon` (`pokemonId`);

--
-- Constraints for table `tache`
--
ALTER TABLE `tache`
  ADD CONSTRAINT `tache_ibfk_1` FOREIGN KEY (`utilisateurId`) REFERENCES `utilisateur` (`utilisateurId`);

--
-- Constraints for table `utilisateur`
--
ALTER TABLE `utilisateur`
  ADD CONSTRAINT `fk_pokemonAfficheId` FOREIGN KEY (`pokemonAfficheId`) REFERENCES `pokemon` (`pokemonId`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Apr 13, 2026 at 05:24 AM
-- Server version: 8.0.30
-- PHP Version: 8.3.26

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bootcamp`
--

-- --------------------------------------------------------

--
-- Table structure for table `kategori`
--

CREATE TABLE `kategori` (
  `id` int NOT NULL,
  `nama_kategori` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `kategori`
--

INSERT INTO `kategori` (`id`, `nama_kategori`) VALUES
(1, 'WebDev'),
(2, 'UI/UX'),
(3, 'CyberSecurity'),
(4, 'Pemrograman Python'),
(5, 'Pemrograman Java'),
(6, 'Pemrograman C++'),
(8, 'Game Development'),
(9, 'Mobile App Development'),
(11, 'Internet of Things (IoT)'),
(12, 'Blockchain Technology'),
(13, 'Software QA & Testing');

-- --------------------------------------------------------

--
-- Table structure for table `kursus`
--

CREATE TABLE `kursus` (
  `id` int NOT NULL,
  `nama` varchar(50) NOT NULL,
  `id_kategori` int DEFAULT NULL,
  `username_teacher` varchar(50) NOT NULL,
  `deskripsi` text,
  `harga` int DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `kursus`
--

INSERT INTO `kursus` (`id`, `nama`, `id_kategori`, `username_teacher`, `deskripsi`, `harga`) VALUES
(1, 'Pengenalan HTML, CSS', 1, 'sakethi', 'Pelajari fondasi utama pembuatan website dari nol sampai bisa membuat halaman statis, ya ga ya ga', 1000000),
(2, 'Desain Interaksi & Prototyping', 2, 'anrav', 'Membuat desain yang hidup dan bisa diklik untuk presentasi ke klien atau developer.', 250000),
(4, 'Full-Stack Web Developer', 2, 'anrav', 'Menjadi developer serba bisa dengan menguasai backend menggunakan Node.js dan database.', 500000),
(5, 'Advanced CSS Grid & Flexbox', 1, 'veri', 'Menguasai layout modern web secara mendalam.', 120000),
(6, 'JavaScript ES6+ Masterclass', 1, 'veri', 'Fitur-fitur terbaru JavaScript modern untuk frontend.', 250000),
(7, 'React JS Fundamental', 1, 'anrav', 'Membangun aplikasi web interaktif dengan Library React.', 350000),
(8, 'Node JS Restful API', 1, 'veri', 'Backend development menggunakan Node JS dan Express.', 400000),
(9, 'Adobe XD UI Designer', 2, 'veri', 'Desain antarmuka aplikasi mobile dengan Adobe XD.', 200000),
(11, 'Wireframing & User Flow', 2, 'anrav', 'Merancang alur aplikasi sebelum masuk tahap desain visual.', 180000),
(15, 'Prinsip Dasar Tipografi UI', 2, 'veri', 'Memilih dan mengatur huruf agar desain enak dibaca.', 150000),
(22, 'Master UI UX', 2, 'anrav', 'Kursus ini merupakan pelatihan yang berfokus pada pengembangan keterampilan desain antarmuka dan pengalaman pengguna, mencakup pemahaman prinsip desain visual, penyusunan tata letak yang efektif, pemilihan elemen grafis yang konsisten, serta analisis kebutuhan pengguna untuk menghasilkan produk digital yang fungsional dan mudah digunakan. Pelatihan ini ditujukan untuk peserta yang ingin menguasai proses perancangan UI/UX secara menyeluruh.', 1000000),
(27, 'PBO', 1, 'muti.tomat', 'halo', 10000);

-- --------------------------------------------------------

--
-- Table structure for table `pendaftaran`
--

CREATE TABLE `pendaftaran` (
  `id_pendaftaran` int NOT NULL,
  `username` varchar(50) DEFAULT NULL,
  `id_kursus` int DEFAULT NULL,
  `jadwal` varchar(20) DEFAULT NULL,
  `status` tinyint(1) DEFAULT '1'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `pendaftaran`
--

INSERT INTO `pendaftaran` (`id_pendaftaran`, `username`, `id_kursus`, `jadwal`, `status`) VALUES
(5, 'fahmi', 1, 'Senin, pukul 10:00', 1),
(6, 'fahmi', 2, 'Senin, pukul 11:00', 1),
(9, 'rara', 1, 'Rabu, pukul 08:00', 1),
(10, 'rara', 2, 'Rabu, pukul 09:00', 1),
(11, 'andi_saputra', 5, 'Senin, pukul 08:00', 1),
(12, 'andi_saputra', 6, 'Selasa, pukul 13:00', 1),
(13, 'budi_santoso', 5, 'Senin, pukul 13:00', 1),
(15, 'citra_melati', 7, 'Rabu, pukul 15:00', 1),
(16, 'citra_melati', 8, 'Kamis, pukul 10:00', 1),
(17, 'dewi_ayu', 9, 'Sabtu, pukul 08:00', 1),
(18, 'eko_prastyo', 15, 'Minggu, pukul 13:00', 1),
(19, 'fajar_nugraha', 11, 'Senin, pukul 19:00', 1),
(20, 'fajar_nugraha', 6, 'Selasa, pukul 15:00', 1),
(24, 'indah_permatasari', 7, 'Rabu, pukul 19:00', 1),
(40, 'fahmi', 22, 'Sabtu, pukul 01.00', 1),
(42, 'fahmi', 8, 'Kamis, pukul 23.30', 1),
(43, 'fahmi', 4, 'Minggu, pukul 00.00', 1),
(45, 'fahmi', 15, 'Kamis, pukul 00.00', 1),
(49, 'rara', 4, 'Sabtu, pukul 22.00', 1),
(54, 'yuliailuy', 2, 'Senin, pukul 19.00', 1),
(55, 'yuliailuy', 9, 'Jumat, pukul 20.00', 1),
(56, 'yuliailuy', 15, 'Kamis, pukul 16.00', 1),
(57, 'yuliailuy', 22, 'Rabu, pukul 21.00', 1);

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

CREATE TABLE `user` (
  `username` varchar(50) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `password` varchar(20) NOT NULL,
  `role` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`username`, `nama`, `password`, `role`) VALUES
('abdull', 'abdul ghodir', '1111', 'student'),
('admin', 'Admin', 'admin123', 'admin'),
('andi_saputra', 'Andi Saputra', 'siswa123', 'student'),
('anrav', 'annisa azzahra', '1111', 'teacher'),
('budi_santoso', 'Budi Santoso', 'siswa123', 'student'),
('citra_melati', 'Citra Melati', 'siswa123', 'student'),
('dewi_ayu', 'Dewi Ayu', 'siswa123', 'student'),
('eko_prastyo', 'Eko Prastyo', 'siswa123', 'student'),
('fahmi', 'Fahmi Farizi', '1234', 'student'),
('fajar_nugraha', 'Fajar Nugraha', 'siswa123', 'student'),
('indah_permatasari', 'Indah Permatasari', 'siswa123', 'student'),
('muti.tomat', 'muti', '1111', 'teacher'),
('rara', 'Rara', '1010', 'student'),
('sakethi', 'Dwi Sakethi', '11111', 'teacher'),
('veri', 'Rahmat Veri', '1234', 'teacher'),
('yuliailuy', 'lia', 'blueberrymilkies', 'student');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `kategori`
--
ALTER TABLE `kategori`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `kursus`
--
ALTER TABLE `kursus`
  ADD PRIMARY KEY (`id`),
  ADD KEY `kursus_ibfk_1` (`id_kategori`),
  ADD KEY `kursus_ibfk_2` (`username_teacher`);

--
-- Indexes for table `pendaftaran`
--
ALTER TABLE `pendaftaran`
  ADD PRIMARY KEY (`id_pendaftaran`),
  ADD KEY `pendaftaran_ibfk_1` (`username`),
  ADD KEY `pendaftaran_ibfk_2` (`id_kursus`);

--
-- Indexes for table `user`
--
ALTER TABLE `user`
  ADD PRIMARY KEY (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `kategori`
--
ALTER TABLE `kategori`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `kursus`
--
ALTER TABLE `kursus`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=28;

--
-- AUTO_INCREMENT for table `pendaftaran`
--
ALTER TABLE `pendaftaran`
  MODIFY `id_pendaftaran` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=58;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `kursus`
--
ALTER TABLE `kursus`
  ADD CONSTRAINT `kursus_ibfk_1` FOREIGN KEY (`id_kategori`) REFERENCES `kategori` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `kursus_ibfk_2` FOREIGN KEY (`username_teacher`) REFERENCES `user` (`username`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `pendaftaran`
--
ALTER TABLE `pendaftaran`
  ADD CONSTRAINT `pendaftaran_ibfk_1` FOREIGN KEY (`username`) REFERENCES `user` (`username`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `pendaftaran_ibfk_2` FOREIGN KEY (`id_kursus`) REFERENCES `kursus` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;

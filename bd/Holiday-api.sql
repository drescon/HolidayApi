CREATE TABLE `users` (
  `id` int PRIMARY KEY AUTO_INCREMENT,
  `username` varchar(150) UNIQUE NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(155) UNIQUE NOT NULL,
  `enabled` boolean DEFAULT true,
  `creation_date` datetime DEFAULT (now()),
  `modification_date` datetime
);

CREATE TABLE `roles` (
  `id` int PRIMARY KEY AUTO_INCREMENT,
  `name` varchar(50) UNIQUE NOT NULL,
  `enabled` boolean DEFAULT true,
  `creation_date` datetime DEFAULT (now()),
  `modification_date` datetime
);

CREATE TABLE `permissions` (
  `id` int PRIMARY KEY AUTO_INCREMENT,
  `name` varchar(100) UNIQUE NOT NULL COMMENT 'Ej: holiday:write',
  `description` varchar(255) DEFAULT 'Sin descripción',
  `enabled` boolean DEFAULT true,
  `creation_date` datetime DEFAULT (now()),
  `modification_date` datetime
);

CREATE TABLE `users_roles` (
  `user_id` int,
  `role_id` int,
  PRIMARY KEY (`user_id`, `role_id`)
);

CREATE TABLE `roles_permissions` (
  `role_id` int,
  `permission_id` int,
  PRIMARY KEY (`role_id`, `permission_id`)
);

CREATE TABLE `api_keys` (
  `id` int PRIMARY KEY AUTO_INCREMENT,
  `key_hash` varchar(255) UNIQUE NOT NULL,
  `user_id` int NOT NULL,
  `enabled` boolean DEFAULT true,
  `creation_date` datetime DEFAULT (now()),
  `expiration_date` datetime
);

CREATE TABLE `countries` (
  `iso_code` varchar(2) PRIMARY KEY COMMENT 'ISO 3166-1 alpha-2 (CO, US, ES)',
  `name` varchar(100) UNIQUE NOT NULL,
  `enabled` boolean DEFAULT true,
  `creation_date` datetime DEFAULT (now()),
  `modification_date` datetime
);

CREATE TABLE `holidays` (
  `id` int PRIMARY KEY AUTO_INCREMENT,
  `description` varchar(255) NOT NULL,
  `country_code` varchar(2) NOT NULL,
  `holiday_date` date NOT NULL,
  `type` varchar(20) COMMENT 'CIVIL, RELIGIOUS',
  `enabled` boolean DEFAULT true,
  `creation_date` datetime DEFAULT (now()),
  `modification_date` datetime
);

CREATE UNIQUE INDEX `holidays_index_0` ON `holidays` (`country_code`, `holiday_date`);

ALTER TABLE `users_roles` ADD FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

ALTER TABLE `users_roles` ADD FOREIGN KEY (`role_id`) REFERENCES `roles` (`id`);

ALTER TABLE `roles_permissions` ADD FOREIGN KEY (`role_id`) REFERENCES `roles` (`id`);

ALTER TABLE `roles_permissions` ADD FOREIGN KEY (`permission_id`) REFERENCES `permissions` (`id`);

ALTER TABLE `api_keys` ADD FOREIGN KEY (`user_id`) REFERENCES `users` (`id`);

ALTER TABLE `holidays` ADD FOREIGN KEY (`country_code`) REFERENCES `countries` (`iso_code`);

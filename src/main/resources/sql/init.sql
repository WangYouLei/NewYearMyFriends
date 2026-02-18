CREATE DATABASE IF NOT EXISTS newyear_blessing DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE newyear_blessing;

CREATE TABLE `blessing` (
  `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` VARCHAR(50) NOT NULL COMMENT '姓名',
  `nicename` VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  `visit_count` INT NOT NULL DEFAULT 0 COMMENT '访问次数',
  `red_packet_amount` DECIMAL(10,2) DEFAULT 0.00 COMMENT '红包金额',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='马年祝福表';

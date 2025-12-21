create table user
(
    id                     bigint unsigned auto_increment,
    name                   varchar(255)                   not null,
    email                  varchar(255)                   not null,
    PRIMARY KEY (`id`),
    UNIQUE KEY `idx_user_01` (`email`)
) ENGINE=InnoDB;
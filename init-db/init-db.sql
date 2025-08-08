create table lions
(
    id    BIGINT      NOT NULL UNIQUE AUTO_INCREMENT,
    name varchar(64) NOT NULL UNIQUE,
    is_alive BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    primary key (id),
    index idx_lion_name(name)
) ENGINE = InnoDB;

create table cows
(
    id    BIGINT      NOT NULL UNIQUE AUTO_INCREMENT,
    name varchar(64) NOT NULL UNIQUE,
    is_alive BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    eaten_by_lion_id BIGINT,
    primary key (id),
    constraint fk_cow_eaten_by_lion FOREIGN KEY (eaten_by_lion_id) references lions (id) on delete set null,
    index idx_cow_name(name)
) ENGINE = InnoDB;

create table goats
(
    id    BIGINT      NOT NULL UNIQUE AUTO_INCREMENT,
    name varchar(64) NOT NULL UNIQUE,
    is_alive BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    eaten_by_lion_id BIGINT,
    primary key (id),
    constraint fk_goat_eaten_by_lion FOREIGN KEY (eaten_by_lion_id) references lions (id) on delete set null,
    index idx_goat_name(name)
) ENGINE = InnoDB;

create table grass
(
    id    BIGINT      NOT NULL UNIQUE AUTO_INCREMENT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    primary key (id),
    eaten_by_cow_id BIGINT,
    eaten_by_goat_id BIGINT,

    constraint fk_grass_eaten_by_cow FOREIGN KEY (eaten_by_cow_id) references cows (id) on delete set null,
    constraint fk_grass_eaten_by_goat FOREIGN KEY (eaten_by_goat_id) references goats (id) on delete set null
) ENGINE = InnoDB;
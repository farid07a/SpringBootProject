create table users (
id BIGINT AUTO_INCREMENT PRIMARY KEY UNIQUE NOT NULL,
username VARCHAR(255) UNIQUE NOT NULL,
password VARCHAR(255) NOT NULL,
email VARCHAR(255) UNIQUE NOT NULL,
enable BOOLEAN DEFAULT TRUE,
account_no_expired BOOLEAN DEFAULT TRUE,
account_non_locked BOOLEAN DEFAULT TRUE,
credentials_non_expired BOOLEAN DEFAULT TRUE
);

create table roles(
    id BIGINT PRIMARY KEY UNIQUE NOT NULL,
    role VARCHAR(255)
);

create table user_roles(
    id BIGINT AUTO_INCREMENT PRIMARY KEY UNIQUE NOT NULL,
    user_id BIGINT NOT NULL,
    role_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);




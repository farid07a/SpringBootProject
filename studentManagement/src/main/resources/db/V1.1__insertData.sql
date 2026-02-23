
INSERT INTO users (username, password, email, enable, account_no_expired, account_non_locked, credentials_non_expired)
VALUES ('user1', 'pass1', 'user1@example.com', TRUE, TRUE, TRUE, TRUE),
       ('user2', 'pass2', 'user2@example.com', TRUE, TRUE, TRUE, TRUE),
       ('user3', 'pass3', 'user3@example.com', FALSE, TRUE, TRUE, TRUE),
       ('user4', 'pass4', 'user4@example.com', TRUE, FALSE, TRUE, TRUE);


INSERT INTO roles (id, role)
VALUES (1, 'admin'),
       (2, 'user'),
       (3, 'moderator'),
       (4, 'guest');

INSERT INTO user_roles (user_id, role_id)
VALUES (1, 1),  -- User 1 is an admin
       (2, 2),  -- User 2 is a user
       (3, 3),  -- User 3 is a moderator
       (4, 4);  -- User 4 is a guest

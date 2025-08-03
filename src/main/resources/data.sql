INSERT INTO users (first_name, last_name, email, password, balance)VALUES
('Ali', 'Valiyev', 'ali@example.com', '$2a$12$x.A6HpUb/NhqGYTtlHkYDeDpPixbTCIWbeE3gB1krBRvvUE..B4Wy', 5000.00),
('Laylo', 'Karimova', 'laylo@example.com', '$2a$12$x.A6HpUb/NhqGYTtlHkYDeDpPixbTCIWbeE3gB1krBRvvUE..B4Wy', 15000.00),
('Botir', 'Islomov', 'botir@example.com', '$2a$12$x.A6HpUb/NhqGYTtlHkYDeDpPixbTCIWbeE3gB1krBRvvUE..B4Wy', 7500.50),
('Shahnoza', 'Mirzayeva', 'shahnoza@example.com', '$2a$12$x.A6HpUb/NhqGYTtlHkYDeDpPixbTCIWbeE3gB1krBRvvUE..B4Wy', 1200.75),
('Diyor', 'Bekzodov', 'diyor@example.com', '$2a$12$x.A6HpUb/NhqGYTtlHkYDeDpPixbTCIWbeE3gB1krBRvvUE..B4Wy', 320.40);

INSERT INTO transactions (user_id, amount, type, created_at) VALUES
 (1, 1000.00, 'ADD', '2025-08-01T10:15:00'),
 (1, 500.00, 'SUBTRACT', '2025-08-02T14:30:00'),
 (2, 2000.00, 'ADD', '2025-08-01T09:00:00'),
 (2, 250.00, 'SUBTRACT', '2025-08-03T16:45:00'),
 (3, 1500.50, 'ADD', '2025-07-31T18:10:00'),
 (3, 800.00, 'SUBTRACT', '2025-08-01T20:00:00'),
 (4, 1200.75, 'ADD', '2025-07-30T11:20:00'),
 (4, 500.00, 'SUBTRACT', '2025-08-01T08:30:00'),
 (5, 300.40, 'ADD', '2025-08-02T12:00:00');
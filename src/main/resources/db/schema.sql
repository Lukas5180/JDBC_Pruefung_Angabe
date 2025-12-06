CREATE TABLE IF NOT EXISTS ueberweisung (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  betrag DECIMAL(15,2) NOT NULL,
  absender VARCHAR(255) NOT NULL,
  empfaenger VARCHAR(255) NOT NULL,
  datum DATE NOT NULL
);

INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (75.50, 'Eva', 'Max', '2023-07-02');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (1234.99, 'John', 'Maria', '2024-02-11');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (9.95, 'Lukas', 'Sophie', '2024-05-30');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (2500.00, 'Daniel', 'Clara', '2025-01-10');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (0.01, 'Tom', 'Hanna', '2022-12-31');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (99999.99, 'Business GmbH', 'Alice', '2025-06-15');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (42.42, 'Bob', 'Eva', '2023-03-21');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (300.00, 'Clara', 'John', '2024-08-09');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (1500.75, 'Maria', 'Lukas', '2025-11-05');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (600.00, 'Bob', 'Daniel', '2026-04-01');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (47.30, 'Anna', 'Tom', '2023-10-19');
INSERT INTO ueberweisung (betrag, absender, empfaenger, datum) VALUES (820.00, 'Hanna', 'Business GmbH', '2024-09-27');

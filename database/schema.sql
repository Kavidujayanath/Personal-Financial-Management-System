-- MyFinance database schema (MariaDB / MySQL)
-- This file is included to demonstrate the SQL database design.
-- The hosted portfolio demo does NOT connect to or require a database.
CREATE DATABASE IF NOT EXISTS myfinance_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE myfinance_db;

CREATE TABLE IF NOT EXISTS transactions (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  type VARCHAR(20) NOT NULL,
  category VARCHAR(120) NOT NULL,
  amount DECIMAL(12,2) NOT NULL,
  transaction_date DATE NOT NULL,
  payment_method VARCHAR(80),
  note VARCHAR(500)
);

CREATE TABLE IF NOT EXISTS loans (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  lender VARCHAR(150) NOT NULL,
  title VARCHAR(150) NOT NULL,
  principal_amount DECIMAL(12,2) NOT NULL,
  outstanding_balance DECIMAL(12,2) NOT NULL,
  monthly_payment DECIMAL(12,2) NOT NULL,
  annual_interest_rate DECIMAL(8,2) NOT NULL,
  next_payment_date DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS saving_goals (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  target_amount DECIMAL(12,2) NOT NULL,
  current_amount DECIMAL(12,2) NOT NULL,
  target_date DATE NULL
);

CREATE TABLE IF NOT EXISTS budgets (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  category VARCHAR(120) NOT NULL,
  limit_amount DECIMAL(12,2) NOT NULL,
  month INT NOT NULL,
  year INT NOT NULL,
  UNIQUE KEY uq_budget_category_month_year (category, month, year)
);

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_type
        WHERE typname = 'transactions_type'
    ) THEN
        CREATE TYPE transactions_type AS ENUM ('EXPENSE', 'INCOME');
    END IF;
END
$$;

create table if not exists users(
	id BIGSERIAL primary key,
	username text not null unique,
	password text not null,
	role text not null,
	created_at timestamp default current_timestamp
);

DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1
        FROM pg_class
        WHERE relkind = 'S'
          AND relname = 'category_seq'
    ) THEN
        CREATE SEQUENCE category_seq
        START WITH 17
        INCREMENT BY 1;
    END IF;
END
$$;

CREATE TABLE if not exists category (
    id INT PRIMARY KEY DEFAULT nextval('category_seq'),
    id_user int references users(id),
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE if not exists payment_method (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE if not exists credit_card(
    id BIGSERIAL primary key,
    id_user int not null references users(id),
    name varchar(100) not null,
    description varchar(100) not null,
    total_limit NUMERIC(10,2) not null,
    available_limit NUMERIC(10,2) not null,
    used_limit NUMERIC(10,2) not null,
    due_day date not null,
    closing_day date not null,
    dt_created timestamp default current_timestamp,
    dt_updated timestamp default current_timestamp
);

CREATE TABLE IF NOT EXISTS invoice(
    id BIGSERIAL primary key,
    id_user int not null references users(id),
    credit_card_id int not null references credit_card(id),
    closing_day timestamp not null,
    paid boolean not null default false,
    due_day timestamp not null,
    dt_created timestamp not null default current_timestamp,
    dt_updated timestamp not null default current_timestamp
);

CREATE TABLE if not exists transactions (
    id BIGSERIAL PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    value_transaction DECIMAL(10,2) NOT NULL,
    type transactions_type,
    user_id INTEGER NOT NULL REFERENCES users(id),
    category_id INTEGER REFERENCES category(id),
    transaction_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    payment_method int not null references payment_method(id),
    is_installment boolean default false,
    installment_uuid TEXT,
    installment_number int,
    invoice_id INTEGER NULL REFERENCES invoice(id),
    total_installment int,
    observations TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- INSERTIONS

insert into payment_method(id, name, description) values
(1,'Debit card', 'Debit card'),
(2,'Pix', 'Pix is an instant payment method launched by the Brazilian Central Bank to facilitate the transfer of funds between individuals and legal entities.'),
(3,'Cash', 'Cash'),
(4,'Credit card', 'Credit card') on conflict do nothing;

-- Inserting default categories for expenses
INSERT INTO category (id, name, description) VALUES
(1,'Electronics', 'Computers, cell phones, tablets, etc.'),
(2,'Health', 'Medication, medical appointments, exams'),
(3,'Leisure', 'Cinema, restaurants, travel, entertainment'),
(4,'Food', 'Supermarket, farmers market, delivery'),
(5,'Transport', 'Fuel, public transportation, ride-hailing apps'),
(6,'Housing', 'Rent, condominium fees, household bills'),
(7,'Education', 'Courses, books, school supplies'),
(8,'Clothing', 'Clothes, shoes, accessories'),
(9,'Services', 'Internet, phone, streaming, etc.'),
(10,'Other Expenses', 'Miscellaneous uncategorized expenses') on conflict do nothing;

-- Inserting default categories for income
INSERT INTO category (id, name, description) VALUES
(11,'Salary', 'Monthly salary'),
(12,'Freelance', 'Side jobs and freelance work'),
(13,'Investments', 'Investment income'),
(14,'Sales', 'Sale of products or services'),
(15,'Gifts', 'Money received as a gift'),
(16,'Other Income', 'Miscellaneous uncategorized income') on conflict do nothing;

DROP TYPE IF EXISTS transactions_type;

create type transactions_type as enum('EXPENSE','INCOME');

create table if not exists users(
	id bigint primary key not null,
	username text not null unique,
	password text not null,
	role text not null
);

CREATE TABLE if not exists category (
    id BIGSERIAL PRIMARY KEY,
    id_user int not null references users(id),
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE if not exists payment_method (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(100) NOT NULL,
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

CREATE TABLE if not exists transactions (
    id BIGSERIAL PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    value_transaction DECIMAL(10,2) NOT NULL,
    type transactions_type,
    category_id INTEGER REFERENCES category(id),
    transaction_date DATE NOT NULL DEFAULT CURRENT_DATE,
    payment_method int not null references payment_method(id),
    is_installment boolean default false,
    installment_uuid TEXT,
    installment_number int,
    total_installment int,
    observations TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
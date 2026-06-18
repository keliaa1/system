CREATE TABLE IF NOT EXISTS books (
    isbn VARCHAR(20) PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    publication_year INT,
    available BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS members (
    member_id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS borrowing_records (
    record_id SERIAL PRIMARY KEY,
    member_id INT REFERENCES members(member_id),
    isbn VARCHAR(20) REFERENCES books(isbn),
    borrow_date DATE NOT NULL,
    return_date DATE
);

CREATE TABLE customers (
    id UUID PRIMARY KEY,
    company_id UUID NOT NULL,
    tax_number VARCHAR(50) NOT NULL,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    phone VARCHAR(50),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_customers_company
        FOREIGN KEY (company_id)
        REFERENCES companies(id),

    CONSTRAINT uk_customers_company_tax_number
        UNIQUE (company_id, tax_number)
);

CREATE INDEX idx_customers_company_id
    ON customers(company_id);


CREATE TABLE documents (
    id UUID PRIMARY KEY,
    company_id UUID NOT NULL,
    customer_id UUID NOT NULL,
    external_id VARCHAR(255),
    document_number VARCHAR(100) NOT NULL,
    series VARCHAR(50),
    document_type VARCHAR(50) NOT NULL,
    document_date DATE NOT NULL,
    subtotal NUMERIC(19, 2) NOT NULL,
    discount_amount NUMERIC(19, 2) NOT NULL DEFAULT 0,
    tax_amount NUMERIC(19, 2) NOT NULL,
    total_amount NUMERIC(19, 2) NOT NULL,
    currency VARCHAR(10) NOT NULL DEFAULT 'AOA',
    source VARCHAR(50) NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'IMPORTED',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_documents_company
        FOREIGN KEY (company_id)
        REFERENCES companies(id),

    CONSTRAINT fk_documents_customer
        FOREIGN KEY (customer_id)
        REFERENCES customers(id),

    CONSTRAINT uk_documents_company_reference
        UNIQUE (company_id, series, document_number)
);

CREATE INDEX idx_documents_company_id
    ON documents(company_id);

CREATE INDEX idx_documents_customer_id
    ON documents(customer_id);

CREATE INDEX idx_documents_date
    ON documents(document_date);


CREATE TABLE document_lines (
    id UUID PRIMARY KEY,
    document_id UUID NOT NULL,
    line_number INTEGER NOT NULL,
    product_code VARCHAR(100),
    description VARCHAR(500) NOT NULL,
    quantity NUMERIC(19, 4) NOT NULL,
    unit_price NUMERIC(19, 4) NOT NULL,
    discount_amount NUMERIC(19, 2) NOT NULL DEFAULT 0,
    tax_rate NUMERIC(5, 2) NOT NULL,
    tax_amount NUMERIC(19, 2) NOT NULL,
    total_amount NUMERIC(19, 2) NOT NULL,

    CONSTRAINT fk_document_lines_document
        FOREIGN KEY (document_id)
        REFERENCES documents(id)
        ON DELETE CASCADE,

    CONSTRAINT uk_document_line_number
        UNIQUE (document_id, line_number)
);

CREATE INDEX idx_document_lines_document_id
    ON document_lines(document_id);
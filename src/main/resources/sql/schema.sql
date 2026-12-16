BEGIN;

CREATE TABLE stores (
                        id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                        name text NOT NULL,
                        city text NOT NULL,
                        address text NOT NULL
);

CREATE TABLE categories (
                            id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                            name text NOT NULL UNIQUE
);

CREATE TABLE products (
                          id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                          sku text NOT NULL UNIQUE,
                          name text NOT NULL,
                          category_id bigint NOT NULL REFERENCES categories (id)
);

CREATE TABLE store_inventory (
                                 store_id bigint REFERENCES stores (id),
                                 product_id bigint REFERENCES products (id),
                                 price numeric(12, 2) NOT NULL CHECK (price > 0),
                                 quantity integer NOT NULL CHECK (quantity >= 0),
                                 PRIMARY KEY (store_id, product_id)
);

COMMIT;
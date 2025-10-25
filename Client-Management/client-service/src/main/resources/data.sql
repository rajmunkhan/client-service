-- Ensure the 'client' table exists
CREATE TABLE IF NOT EXISTS client
(
    id              UUID PRIMARY KEY,
    brand_name            VARCHAR(255)        NOT NULL,
    email           VARCHAR(255) UNIQUE NOT NULL,
    location         VARCHAR(255)        NOT NULL
    );

-- Insert well-known UUIDs for specific clients
INSERT INTO client (id, brand_name, email, location)
SELECT '123e4567-e89b-12d3-a456-426614174000',
       'John Doe',
       'john.doe@example.com',
       '123 Main St, Springfield'
    WHERE NOT EXISTS (SELECT 1
                  FROM client
                  WHERE id = '123e4567-e89b-12d3-a456-426614174000');

INSERT INTO client (id, brand_name, email, location)
SELECT '123e4567-e89b-12d3-a456-426614174001',
       'Jane Smith',
       'jane.smith@example.com',
       '456 Elm St, Shelbyville'
    WHERE NOT EXISTS (SELECT 1
                  FROM client
                  WHERE id = '123e4567-e89b-12d3-a456-426614174001');

INSERT INTO client (id, brand_name, email, location)
SELECT '123e4567-e89b-12d3-a456-426614174002',
       'Alice Johnson',
       'alice.johnson@example.com',
       '789 Oak St, Capital City'
    WHERE NOT EXISTS (SELECT 1
                  FROM client
                  WHERE id = '123e4567-e89b-12d3-a456-426614174002');

INSERT INTO client (id, brand_name, email, location)
SELECT '123e4567-e89b-12d3-a456-426614174003',
       'Bob Brown',
       'bob.brown@example.com',
       '321 Pine St, Springfield'
    WHERE NOT EXISTS (SELECT 1
                  FROM client
                  WHERE id = '123e4567-e89b-12d3-a456-426614174003');

INSERT INTO client (id, brand_name, email, location)
SELECT '123e4567-e89b-12d3-a456-426614174004',
       'Emily Davis',
       'emily.davis@example.com',
       '654 Maple St, Shelbyville'
    WHERE NOT EXISTS (SELECT 1
                  FROM client
                  WHERE id = '123e4567-e89b-12d3-a456-426614174004');


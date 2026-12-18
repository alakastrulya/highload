

CREATE TABLE candy_catalog (
    candy_type   VARCHAR(32)  PRIMARY KEY,
    display_name VARCHAR(100) NOT NULL,
    attributes   JSONB        NOT NULL
);


CREATE INDEX candy_catalog_attributes_gin ON candy_catalog USING GIN (attributes);

INSERT INTO candy_catalog (candy_type, display_name, attributes) VALUES
    ('TRUFFLE', 'Chocolate truffle',
     '{"allergens": ["MILK"], "vegan": false, "shelfLifeDays": 30, "tags": ["premium", "gift"]}'),
    ('CARAMEL', 'Soft caramel',
     '{"allergens": ["MILK"], "vegan": false, "shelfLifeDays": 90, "tags": ["classic"], "chewy": true}'),
    ('PRALINE', 'Hazelnut praline',
     '{"allergens": ["MILK", "NUTS"], "vegan": false, "shelfLifeDays": 45, "tags": ["premium"], "nutType": "HAZELNUT"}');

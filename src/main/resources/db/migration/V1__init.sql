CREATE TABLE events (
                        id            BIGSERIAL    PRIMARY KEY,
                        name          VARCHAR(200) NOT NULL,
                        total_tickets INT          NOT NULL CHECK (total_tickets > 0),
                        tickets_left  INT          NOT NULL,
                        version       BIGINT       NOT NULL DEFAULT 0
);

CREATE TABLE purchases (
                           id         BIGSERIAL    PRIMARY KEY,
                           event_id   BIGINT       NOT NULL REFERENCES events (id),
                           buyer_ref  VARCHAR(100) NOT NULL,
                           strategy   VARCHAR(30)  NOT NULL,
                           created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);

CREATE INDEX idx_purchases_event ON purchases (event_id);

INSERT INTO events (name, total_tickets, tickets_left)
VALUES ('Addis Jazz Night', 100, 100);
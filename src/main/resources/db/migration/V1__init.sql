CREATE TABLE license (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(120) NOT NULL
);

CREATE TABLE operational_event (
  id BIGSERIAL PRIMARY KEY,
  license_id BIGINT NOT NULL REFERENCES license(id),
  event_type VARCHAR(20) NOT NULL,
  event_timestamp TIMESTAMP NOT NULL,
  created_by VARCHAR(120) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT NOW(),

  supplier_id BIGINT NULL,
  customer_id BIGINT NULL,
  unit_price NUMERIC(18,2) NULL,
  reason VARCHAR(255) NULL,
  source_warehouse_id BIGINT NULL,
  target_warehouse_id BIGINT NULL
);

CREATE TABLE event_movement (
  id BIGSERIAL PRIMARY KEY,
  event_id BIGINT NOT NULL REFERENCES operational_event(id),
  license_id BIGINT NOT NULL,
  warehouse_id BIGINT NOT NULL,
  item_id BIGINT NOT NULL,
  direction VARCHAR(10) NOT NULL,
  quantity NUMERIC(18,3) NOT NULL CHECK (quantity > 0),
  created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_event_license_time
ON operational_event (license_id, event_timestamp DESC);

CREATE INDEX idx_movement_license_wh_item
ON event_movement (license_id, warehouse_id, item_id);

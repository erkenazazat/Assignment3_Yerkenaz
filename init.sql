CREATE TABLE TransportService (
    service_id SERIAL PRIMARY KEY,
    service_name VARCHAR(50) NOT NULL
);

CREATE TABLE Bus (
    bus_id SERIAL PRIMARY KEY,
    model VARCHAR(50) NOT NULL,
    bus_number INT NOT NULL,
    capacity INT NOT NULL,
    route VARCHAR(50) NOT NULL,
    service_id INT REFERENCES TransportService(service_id)
);

CREATE TABLE Commuter (
    commuter_id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    age INT NOT NULL,
    ticket_type VARCHAR(20) NOT NULL
);

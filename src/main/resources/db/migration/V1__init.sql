CREATE TABLE IF NOT EXISTS candidates (
  id BIGINT NOT NULL AUTO_INCREMENT,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL,
  age INT,
  birth_date DATE,
  PRIMARY KEY (id)
);

INSERT INTO candidates (first_name, last_name, age, birth_date) VALUES
('Juan','Perez',30,'1995-01-01'),
('Maria','Gomez',40,'1985-05-20');

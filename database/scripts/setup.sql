use template_db;

create table if not exists request
(
    id             int primary key,
    problem_detail varchar(255),
    latitude       decimal(15, 11),
    longitude      decimal(15, 11),
    zipcode        int,
    problem_status varchar(255),
    created_date   datetime
);
--https://www.baeldung.com/sql/table-import-csv-file

LOAD DATA INFILE '/var/lib/mysql-files/testing.csv'
INTO TABLE request
FIELDS TERMINATED BY ','
OPTIONALLY ENCLOSED BY '"'
LINES TERMINATED BY '\n'
(id, problem_detail, latitude, longitude, zipcode, problem_status, created_date);
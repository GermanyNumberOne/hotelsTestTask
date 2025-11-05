CREATE TABLE amenities(
id bigint auto_increment primary key,
name varchar(255) unique not null
);

CREATE TABLE contacts(
id bigint auto_increment primary key,
phone varchar(255),
email varchar(255)
);

CREATE TABLE addresses(
id bigint auto_increment primary key,
house_number int not null,
street varchar(255) not null,
city varchar(255) not null,
country varchar(255) not null,
post_code varchar(255) not null
);


CREATE TABLE hotels(
id bigint auto_increment PRIMARY KEY,
name VARCHAR(255) NOT NULL,
description VARCHAR(255),
brand VARCHAR(255),
address_id bigint not null,
contact_id bigint not null ,
check_in TIME NOT NULL,
check_out TIME,
FOREIGN KEY (contact_id) REFERENCES contacts(id),
FOREIGN KEY (address_id) references addresses(id)
);



CREATE TABLE hotels_amenities(
hotel_id bigint not null,
amenity_id bigint not null,
FOREIGN KEY (hotel_id) REFERENCES hotels(id),
FOREIGN KEY (amenity_id) REFERENCES amenities(id),
PRIMARY KEY (hotel_id, amenity_id)
);
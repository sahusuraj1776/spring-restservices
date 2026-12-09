insert into users (email_address, first_name, last_name, role, ssn, user_name) values ('johndoe@gmail.com', 'John', 'Doe', 'admin', 'ssn1', 'johndoe');
insert into users (email_address, first_name, last_name, role, ssn, user_name) values ('surajsahu@gmail.com', 'Suraj', 'Sahu', 'admin', 'ssn2', 'surajsahu');
insert into users (email_address, first_name, last_name, role, ssn, user_name) values ('sureshjha@gmail.com', 'Suresh', 'Jha', 'admin', 'ssn3', 'sureshjha');

insert into orders (description, user_id) values ('Laptop order', (select id from users where user_name = 'johndoe'));
insert into orders (description, user_id) values ('Headphones order', (select id from users where user_name = 'johndoe'));
insert into orders (description, user_id) values ('Keyboard order', (select id from users where user_name = 'surajsahu'));
insert into orders (description, user_id) values ('Monitor order', (select id from users where user_name = 'surajsahu'));
insert into orders (description, user_id) values ('Mouse order', (select id from users where user_name = 'sureshjha'));

create table users
(
	user_id bigint not null auto_increment,
	user_full_name varchar(100) not null,
	user_email varchar(150) not null,
	user_password_hash varchar(100) not null,
	user_role varchar(20) not null,
	user_account_status varchar(20) not null,
	created_at datetime(6) not null,
	updated_at datetime(6) not null,
	constraint pk_users primary key(user_id),
	constraint uk_users_email unique(user_email)
);

create table trips
(
	trip_id bigint not null auto_increment,
	trip_title varchar(150) not null,
	trip_destination varchar(100) not null,
	trip_description varchar(1000),
	trip_start_date date not null,
	trip_end_date date not null,
	trip_budget decimal(12,2),
	trip_status varchar(20) not null,
	trip_user_id bigint not null,
	created_at datetime(6) not null,
	updated_at datetime(6) not null,
	constraint pk_trips primary key(trip_id),
	constraint fk_trip_users foreign key(trip_user_id) references users(user_id)
);
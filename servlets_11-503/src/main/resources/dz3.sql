create table if not exists users (
    id bigserial primary key,
    first_name varchar(100) not null,
    last_name varchar(100) not null,
    age integer not null
);

alter table users add column if not exists city varchar(100);
alter table users add column if not exists phone varchar(30);
alter table users add column if not exists email varchar(254);

create table if not exists save_settings (
    id integer primary key,
    users_count integer not null check (users_count > 0)
);

insert into save_settings (id, users_count) values (1, 3)
on conflict (id) do nothing;

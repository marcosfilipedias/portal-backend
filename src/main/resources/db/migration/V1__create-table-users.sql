create table users(
    id serial primary key,
    name text not null,
    created_at date not null,
    updated_at date null,
    deleted_at date null
);

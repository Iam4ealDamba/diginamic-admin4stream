-- Enable PostgreSQL trigram extension
create
Extension If Not Exists pg_trgm;

-- Create the alter column search_vector
alter table if exists movies
    add column search_vector tsvector
    generated always as (
    setweight(to_tsvector('simple', mov_title), 'A') ||
    setweight(to_tsvector('simple', coalesce (mov_description, '')), 'B')
    ) stored;

-- Create the GIN index for the column search_vector from the movie table
create index idx_search_vector_fts
    on movies
    using gin (search_vector);

-- Create the trigramm index for the column mov_title from the movie table
create index idx_mov_title_trgm
    on movies
    using gin (mov_title gin_trgm_ops);

-- Create the alter column search_vector
alter table if exists tv_shows
    add column search_vector tsvector
    generated always as (
    setweight(to_tsvector('simple', show_title), 'A') ||
    setweight(to_tsvector('simple', coalesce (show_description, '')), 'B')
    ) stored;

-- Create the GIN index for the column search_vector from the tv  shows table
create index idx_show_search_vector_fts
    on tv_shows
    using gin (search_vector);

-- Create the trigramm index for the column mov_title from the tv shows table
create index idx_show_title_trgm
    on tv_shows
    using gin (show_title gin_trgm_ops);
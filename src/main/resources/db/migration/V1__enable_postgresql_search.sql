-- Enable PostgreSQL trigram extension
create
Extension If Not Exists pg_trgm;

-- Create the alter column search_vector
alter table movies
    add column search_vector tsvector
        generated always as (
            setweight(to_tsvector('simple', mov_title), 'A') ||
            setweight(to_tsvector('simple', coalesce(mov_description, '')), 'B')
            ) stored;

-- Create the GIN index for the column search_vector from the movie table
create index idx_search_vector_fts
    on movies
    using gin (search_vector);

-- Create the trigramm index for the column mov_title from the movie table
create index idx_mov_title_trgm
    on movies
    using gin (mov_title gin_trgm_ops);

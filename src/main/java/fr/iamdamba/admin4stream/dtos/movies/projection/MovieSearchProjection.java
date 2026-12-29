package fr.iamdamba.admin4stream.dtos.movies.projection;

public interface MovieSearchProjection {
    Long getId();

    String getTitle();

    Float getFtsScore();

    Float getTrgmScore();
}

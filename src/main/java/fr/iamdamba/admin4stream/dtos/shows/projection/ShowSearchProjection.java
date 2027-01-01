package fr.iamdamba.admin4stream.dtos.shows.projection;

public interface ShowSearchProjection {
    Long getId();

    String getTitle();

    Float getFtsScore();

    Float getTrgmScore();
}

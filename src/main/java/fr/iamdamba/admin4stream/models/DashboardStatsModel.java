package fr.iamdamba.admin4stream.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardStatsModel {
    private long totalMovies;
    private long totalShows;
    private long totalMembers;

    private long moviesAddedThisMonth;
    private long showsAddedThisMonth;
    private long membersAddedThisWeek;
}

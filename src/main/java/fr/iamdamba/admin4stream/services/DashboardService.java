package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.models.DashboardStatsModel;
import fr.iamdamba.admin4stream.repositories.MovieRepository;
import fr.iamdamba.admin4stream.repositories.ShowRepository;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final MovieRepository movieRepository;
    private final ShowRepository showRepository;
    private final MemberRepository memberRepository;

    public DashboardStatsModel getDashboardStats() {
        long totalMovies = movieRepository.count();
        long totalShows = showRepository.count();
        long totalMembers = memberRepository.count();

        LocalDateTime now = LocalDateTime.now();

        long moviesAddedThisMonth = movieRepository.countMoviesAddedAfter(now.minusDays(30));
        long showsAddedThisMonth = showRepository.countShowsAddedAfter(now.minusDays(30));
        long membersAddedThisWeek = memberRepository.countMembersAddedAfter(now.minusDays(7));

        return new DashboardStatsModel(
                totalMovies, totalShows, totalMembers,
                moviesAddedThisMonth, showsAddedThisMonth, membersAddedThisWeek
        );
    }
}

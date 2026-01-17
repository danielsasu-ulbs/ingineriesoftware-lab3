package org.rosterleague.common;

import java.io.Serializable;
import java.util.Objects;

/**
 * DTO for {@link org.rosterleague.entities.Match}
 */
public class MatchDto implements Serializable {
    private final String leagueId;
    private final String team1Id;
    private final String team2Id;
    private final int scoreTeam1;
    private final int scoreTeam2;
    private final String matchId;

    public MatchDto(String leagueId, String team1Id, String team2Id, int scoreTeam1, int scoreTeam2, String matchId) {
        this.leagueId = leagueId;
        this.team1Id = team1Id;
        this.team2Id = team2Id;
        this.scoreTeam1 = scoreTeam1;
        this.scoreTeam2 = scoreTeam2;
        this.matchId = matchId;
    }

    public String getLeagueId() {
        return leagueId;
    }

    public String getTeam1Id() {
        return team1Id;
    }

    public String getTeam2Id() {
        return team2Id;
    }

    public int getScoreTeam1() {
        return scoreTeam1;
    }

    public int getScoreTeam2() {
        return scoreTeam2;
    }

    public String getMatchId() {
        return matchId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MatchDto entity = (MatchDto) o;
        return Objects.equals(this.leagueId, entity.leagueId) &&
                Objects.equals(this.team1Id, entity.team1Id) &&
                Objects.equals(this.team2Id, entity.team2Id) &&
                Objects.equals(this.scoreTeam1, entity.scoreTeam1) &&
                Objects.equals(this.scoreTeam2, entity.scoreTeam2) &&
                Objects.equals(this.matchId, entity.matchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(leagueId, team1Id, team2Id, scoreTeam1, scoreTeam2, matchId);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "leagueId = " + leagueId + ", " +
                "team1Id = " + team1Id + ", " +
                "team2Id = " + team2Id + ", " +
                "scoreTeam1 = " + scoreTeam1 + ", " +
                "scoreTeam2 = " + scoreTeam2 + ", " +
                "matchId = " + matchId + ")";
    }
}
package org.rosterleague.common;

import org.rosterleague.common.TeamDto;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;

/**
 * DTO for {@link org.rosterleague.entities.SummerLeague}
 */
public class SummerLeagueDto implements Serializable {
    private final String name;
    private final String sport;
    private final String id;
    private final Collection<TeamDto> teamDtos;

    public SummerLeagueDto(String name, String sport, String id, Collection<TeamDto> teamDtos) {
        this.name = name;
        this.sport = sport;
        this.id = id;
        this.teamDtos = teamDtos;
    }

    public String getName() {
        return name;
    }

    public String getSport() {
        return sport;
    }

    public String getId() {
        return id;
    }

    public Collection<TeamDto> getTeams() {
        return teamDtos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SummerLeagueDto entity = (SummerLeagueDto) o;
        return Objects.equals(this.name, entity.name) &&
                Objects.equals(this.sport, entity.sport) &&
                Objects.equals(this.id, entity.id) &&
                Objects.equals(this.teamDtos, entity.teamDtos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, sport, id, teamDtos);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "name = " + name + ", " +
                "sport = " + sport + ", " +
                "id = " + id + ", " +
                "teamDtos = " + teamDtos + ")";
    }
}
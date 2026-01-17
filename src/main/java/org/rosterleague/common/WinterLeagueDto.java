package org.rosterleague.common;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;

/**
 * DTO for {@link org.rosterleague.entities.WinterLeague}
 */
public class WinterLeagueDto implements Serializable {
    private final String name;
    private final String sport;
    private final String id;
    private final Collection<TeamDto> teams;

    public WinterLeagueDto(String name, String sport, String id, Collection<TeamDto> teams) {
        this.name = name;
        this.sport = sport;
        this.id = id;
        this.teams = teams;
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
        return teams;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        WinterLeagueDto entity = (WinterLeagueDto) o;
        return Objects.equals(this.name, entity.name) &&
                Objects.equals(this.sport, entity.sport) &&
                Objects.equals(this.id, entity.id) &&
                Objects.equals(this.teams, entity.teams);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, sport, id, teams);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "name = " + name + ", " +
                "sport = " + sport + ", " +
                "id = " + id + ", " +
                "teamDtos = " + teams + ")";
    }
}
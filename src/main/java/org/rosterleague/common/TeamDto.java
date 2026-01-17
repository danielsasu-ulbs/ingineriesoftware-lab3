package org.rosterleague.common;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

/**
 * DTO for {@link org.rosterleague.entities.Team}
 */
public class TeamDto implements Serializable {
    private final String name;
    private final String city;
    private final String id;
    private Collection<PlayerDto> players = new ArrayList<>();
    private LeagueDto league = null;

    public TeamDto(String name, String city, String id) {
        this.name = name;
        this.city = city;
        this.id = id;
    }

    public TeamDto(String name, String city, String id, Collection<PlayerDto> players, LeagueDto league) {
        this.name = name;
        this.city = city;
        this.id = id;
        this.players = players;
        this.league = league;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getId() {
        return id;
    }

    public Collection<PlayerDto> getPlayers() {
        return players;
    }

    public LeagueDto getLeague() {
        return league;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TeamDto entity = (TeamDto) o;
        return Objects.equals(this.name, entity.name) &&
                Objects.equals(this.city, entity.city) &&
                Objects.equals(this.id, entity.id) &&
                Objects.equals(this.players, entity.players) &&
                Objects.equals(this.league, entity.league);
    }

    public void setPlayers(Collection<PlayerDto> players) {
        this.players = players;
    }

    public void setLeague(LeagueDto league) {
        this.league = league;
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, city, id, players, league);
    }



    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "name = " + name + ", " +
                "city = " + city + ", " +
                "id = " + id + ", " +
                "players = " + players + ", " +
                "league = " + league + ")";
    }
}
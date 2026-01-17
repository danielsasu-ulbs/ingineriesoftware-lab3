package org.rosterleague.common;

import org.rosterleague.common.TeamDto;

import java.io.Serializable;
import java.util.Collection;
import java.util.Objects;

/**
 * DTO for {@link org.rosterleague.entities.Player}
 */
public class PlayerDto implements Serializable {
    private final String name;
    private final String position;
    private final double salary;
    private final String id;
    private  Collection<TeamDto> teamDtos;

    public PlayerDto(String name, String position, double salary, String id) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.id = id;
    }

    public PlayerDto(String name, String position, double salary, String id, Collection<TeamDto> teamDtos) {
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.id = id;
        this.teamDtos = teamDtos;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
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
        PlayerDto entity = (PlayerDto) o;
        return Objects.equals(this.name, entity.name) &&
                Objects.equals(this.position, entity.position) &&
                Objects.equals(this.salary, entity.salary) &&
                Objects.equals(this.id, entity.id) &&
                Objects.equals(this.teamDtos, entity.teamDtos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, position, salary, id, teamDtos);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "name = " + name + ", " +
                "position = " + position + ", " +
                "salary = " + salary + ", " +
                "id = " + id + ", " +
                "teamDtos = " + teamDtos + ")";
    }
}
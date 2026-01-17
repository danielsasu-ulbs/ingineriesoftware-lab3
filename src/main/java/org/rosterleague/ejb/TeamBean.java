package org.rosterleague.ejb;

import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.rosterleague.common.TeamDto;
import org.rosterleague.entities.League;
import org.rosterleague.entities.Player;
import org.rosterleague.entities.Team;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class TeamBean {
    private static final Logger logger = Logger.getLogger(RequestBean.class.getName());

    @PersistenceContext
    private EntityManager em;

    public void createTeamInLeague(TeamDto teamDetails, String leagueId) {
        logger.info("createTeamInLeague");
        try {
            League league = em.find(League.class, leagueId);
            Team teamDto = new Team(teamDetails.getId(), teamDetails.getName(), teamDetails.getCity());
            em.persist(teamDto);
            teamDto.setLeague(league);
            league.addTeam(teamDto);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void removeTeam(String teamId) {
        logger.info("removeTeam");
        try {
            Team team = em.find(Team.class, teamId);

            Collection<Player> players = team.getPlayers();
            for (Player player : players) {
                player.dropTeam(team);
            }

            em.remove(team);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public TeamDto getTeam(String teamId) {
        logger.info("getTeam");
        TeamDto teamDetails;

        try {
            TeamDto teamDto = em.find(TeamDto.class, teamId);
            teamDetails = new TeamDto(teamDto.getId(), teamDto.getName(), teamDto.getCity());
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
        return teamDetails;
    }

    public List<TeamDto> getTeamsOfLeague(String leagueId) {
        logger.info("getTeamsOfLeague");
        List<TeamDto> detailsList = new ArrayList<>();
        Collection<Team> team;

        try {
            League league = em.find(League.class, leagueId);
            team = league.getTeams();
        } catch (Exception ex) {
            throw new EJBException(ex);
        }

        for (Team teamDetail : team) {
            TeamDto teamDetails = new TeamDto(teamDetail.getId(), teamDetail.getName(), teamDetail.getCity());
            detailsList.add(teamDetails);
        }
        return detailsList;
    }
}

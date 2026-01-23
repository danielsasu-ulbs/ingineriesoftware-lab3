package org.rosterleague.ejb;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import org.rosterleague.common.IncorrectSportException;
import org.rosterleague.common.LeagueDto;
import org.rosterleague.common.TeamDto;
import org.rosterleague.entities.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Stateless
public class LeagueBean {

    private static final Logger logger = Logger.getLogger(LeagueBean.class.getName());

    @PersistenceContext
    private EntityManager em;

    private CriteriaBuilder cb;

    @PostConstruct
    private void init() {
        cb = em.getCriteriaBuilder();
    }

    public List<String> getSportsOfPlayer(String playerId) {
        logger.info("getSportsOfPlayer");
        List<String> sports = new ArrayList<>();

        try {
            CriteriaQuery<String> cq = cb.createQuery(String.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                Join<Player, Team> team = player.join(Player_.teams);
                Join<Team, League> league = team.join(Team_.league);

                cq.where(cb.equal(player.get(Player_.id), playerId));
                cq.select(league.get(League_.sport)).distinct(true);
                TypedQuery<String> q = em.createQuery(cq);
                sports = q.getResultList();
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
        return sports;
    }

    public void createLeague(LeagueDto leagueDto) {
        logger.info("createLeague");
        try {
            if (leagueDto.getSport().equalsIgnoreCase("Soccer") || leagueDto.getSport().equalsIgnoreCase("Swimming") || leagueDto.getSport().equalsIgnoreCase("Basketball") || leagueDto.getSport().equalsIgnoreCase("Baseball")) {
                SummerLeague league = new SummerLeague(leagueDto.getId(), leagueDto.getName(), leagueDto.getSport());
                em.persist(league);
            } else if (leagueDto.getSport().equalsIgnoreCase("Hockey") || leagueDto.getSport().equalsIgnoreCase("Skiing") || leagueDto.getSport().equalsIgnoreCase("Snowboarding")) {
                WinterLeague league = new WinterLeague(leagueDto.getId(), leagueDto.getName(), leagueDto.getSport());
                em.persist(league);
            } else {
                throw new IncorrectSportException("The specified sport is not valid.");
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void removeLeague(String leagueId) {
        logger.info("removeLeague");
        try {
            League league = em.find(League.class, leagueId);
            em.remove(league);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public LeagueDto getLeague(String leagueId) {
        logger.info("getLeague");
        LeagueDto leagueDto;

        try {
            League league = em.find(League.class, leagueId);
            leagueDto = new LeagueDto(league.getId(), league.getName(), league.getSport());
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
        return leagueDto;
    }

    public List<LeagueDto> getLeaguesOfPlayer(String playerId) {
        logger.info("getLeaguesOfPlayer");
        List<LeagueDto> DtoList = new ArrayList<>();
        List<League> leagues = null;

        try {
            CriteriaQuery<League> cq = cb.createQuery(League.class);
            if (cq != null) {
                Root<League> league = cq.from(League.class);
                Join<League, Team> team = league.join(League_.teams);
                Join<Team, Player> player = team.join(Team_.players);

                cq.where(cb.equal(player.get(Player_.id), playerId));
                cq.select(league).distinct(true);
                TypedQuery<League> q = em.createQuery(cq);
                leagues = q.getResultList();
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }

        if (leagues == null) {
            logger.log(Level.WARNING, "No leagues found for player with ID {0}.", playerId);
            return null;
        } else {
            for (League league : leagues) {
                LeagueDto leagueDto = new LeagueDto(league.getId(), league.getName(), league.getSport());
                DtoList.add(leagueDto);
            }

        }
        return DtoList;
    }

    public List<TeamDto> getTeamsOfLeague(String leagueId) {
        logger.info("getTeamsOfLeague");
        List<TeamDto> DtoList = new ArrayList<>();
        Collection<Team> teams;

        try {
            League league = em.find(League.class, leagueId);
            teams = league.getTeams();
        } catch (Exception ex) {
            throw new EJBException(ex);
        }

        for (Team team : teams) {
            TeamDto teamDto = new TeamDto(team.getId(), team.getName(), team.getCity());
            DtoList.add(teamDto);
        }
        return DtoList;
    }
}
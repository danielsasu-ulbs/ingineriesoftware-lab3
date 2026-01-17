package org.rosterleague.ejb;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.*;
import org.rosterleague.common.PlayerDto;
import org.rosterleague.entities.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class PlayerBean {

    private static final Logger logger = Logger.getLogger(PlayerBean.class.getName());

    @PersistenceContext
    private EntityManager em;

    private CriteriaBuilder cb;

    @PostConstruct
    private void init() {
        cb = em.getCriteriaBuilder();
    }

    private List<PlayerDto> copyPlayersToDetails(List<Player> players) {
        List<PlayerDto> detailsList = new ArrayList<>();
        for (Player player : players) {
            PlayerDto playerDetails = new PlayerDto(player.getName(), player.getPosition(), player.getSalary(), player.getId());
            detailsList.add(playerDetails);
        }
        return detailsList;
    }

    public void createPlayer(String id, String name, String position, double salary) {
        logger.info("Create Player");
        try {
            Player player = new Player(id, name, position, salary);
            em.persist(player);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void addPlayer(String playerId, String teamId) {
        logger.info("Add Player");
        try {
            Player player = em.find(Player.class, playerId);
            Team team = em.find(Team.class, teamId);
            team.addPlayer(player);
            player.addTeam(team);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void removePlayer(String playerId) {
        logger.info("Remove Player");
        try {
            Player player = em.find(Player.class, playerId);
            Collection<Team> teams = player.getTeams();
            for (Team team : teams) {
                team.dropPlayer(player);
            }
            em.remove(player);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void dropPlayer(String playerId, String teamId) {
        logger.info("Drop Player");
        try {
            Player player = em.find(Player.class, playerId);
            Team team = em.find(Team.class, teamId);
            team.dropPlayer(player);
            player.dropTeam(team);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public PlayerDto getPlayer(String playerId) {
        logger.info("Get Player Details");
        try {
            Player player = em.find(Player.class, playerId);
            PlayerDto playerDetails = new PlayerDto(player.getName(), player.getPosition(), player.getSalary(), player.getId());
            return playerDetails;
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersOfTeam(String teamId) {
        logger.info("Get Players Of Team");
        List<PlayerDto> playerList;
        try {
            Team team = em.find(Team.class, teamId);
            playerList = this.copyPlayersToDetails((List<Player>) team.getPlayers());
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
        return playerList;
    }

    public List<PlayerDto> getPlayersByPosition(String position) {
        logger.info("Get Players By Position");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                cq.where(cb.equal(player.get(Player_.position), position));
                cq.select(player);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersByHigherSalary(String name) {
        logger.info("Get Players By Higher Salary");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player1 = cq.from(Player.class);
                Root<Player> player2 = cq.from(Player.class);
                Predicate gtPredicate = cb.greaterThan(player1.get(Player_.salary), player2.get(Player_.salary));
                Predicate equalPredicate = cb.equal(player2.get(Player_.name), name);
                cq.where(gtPredicate, equalPredicate);
                cq.select(player1).distinct(true);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersBySalaryRange(double low, double high) {
        logger.info("Get Players By Salary Range");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                cq.where(cb.between(player.get(Player_.salary), low, high));
                cq.select(player).distinct(true);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersByLeagueId(String leagueId) {
        logger.info("Get Players By League Id");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                Join<Player, Team> team = player.join(Player_.teams);
                Join<Team, League> league = team.join(String.valueOf(Team_.league));
                cq.where(cb.equal(league.get(League_.id), leagueId));
                cq.select(player).distinct(true);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersBySport(String sport) {
        logger.info("Get Players By League Id");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                Join<Player, Team> team = player.join(Player_.teams);
                Join<Team, League> league = team.join(String.valueOf(Team_.league));
                cq.where(cb.equal(league.get(League_.sport), sport));
                cq.select(player).distinct(true);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersByCity(String city) {
        logger.info("Get Players By City");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                Join<Player, Team> team = player.join(Player_.teams);
                cq.where(cb.equal(team.get(String.valueOf(Team_.city)), city));
                cq.select(player).distinct(true);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getAllPlayers() {
        logger.info("Get All Players");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                cq.select(player);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersNotOnTeam() {
        logger.info("Get Players Not On Team");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                cq.where(cb.isEmpty(player.get(String.valueOf(Player_.teams))));
                cq.select(player).distinct(true);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public List<PlayerDto> getPlayersByPositionAndName(String position, String name) {
        logger.info("Get Players By Position And Name");
        List<Player> players = null;
        try {
            CriteriaQuery<Player> cq = cb.createQuery(Player.class);
            if (cq != null) {
                Root<Player> player = cq.from(Player.class);
                cq.where(cb.equal(player.get(Player_.position), position), cb.equal(player.get(Player_.name), name));
                cq.select(player).distinct(true);
                TypedQuery<Player> q = em.createQuery(cq);
                players = q.getResultList();
            }
            return copyPlayersToDetails(players);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }
}
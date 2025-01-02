package com.ipl.management.controller;

import com.ipl.management.model.Player;
import com.ipl.management.view.PlayerView;
import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void addPlayer(Player player) {
        players.add(player);
        view.displayMessage("Player added: " + player.getName());
    }

    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player player : players) {
            if (player.getId() == id) {
                player.setRuns(player.getRuns() + runs);
                player.setWickets(player.getWickets() + wickets);
                view.displayMessage("Updated stats for player: " + player.getName());
                return;
            }
        }
        view.displayMessage("Player not found!");
    }

    public void displayPlayerById(int id) {
        for (Player player : players) {
            if (player.getId() == id) {
                view.displayPlayer(player);
                return;
            }
        }
        view.displayMessage("Player not found!");
    }

    public void displayTeamRoster(String teamName) {
        List<Player> teamPlayers = new ArrayList<>();
        for (Player player : players) {
            if (player.getTeam().equalsIgnoreCase(teamName)) {
                teamPlayers.add(player);
            }
        }
        view.displayTeamRoster(teamPlayers);
    }

    public void displayTopScorer() {
        Player topScorer = null;
        for (Player player : players) {
            if (topScorer == null || player.getRuns() > topScorer.getRuns()) {
                topScorer = player;
            }
        }
        if (topScorer != null) {
            view.displayMessage("Top Scorer: " + topScorer);
        } else {
            view.displayMessage("No players available!");
        }
    }
}

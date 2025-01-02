package com.ipl.management.view;

import com.ipl.management.model.Player;
import java.util.List;

public class PlayerView {
    public void displayPlayer(Player player) {
        System.out.println(player);
    }

    public void displayTeamRoster(List<Player> teamPlayers) {
        System.out.println("Team Roster:");
        for (Player player : teamPlayers) {
            System.out.println(player);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}

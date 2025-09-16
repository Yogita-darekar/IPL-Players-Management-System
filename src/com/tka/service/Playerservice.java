package com.tka.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tka.dao.Playerdao;
import com.tka.entity.Player;

public class Playerservice {

	Playerdao dao = null;
	List<Player> allPlayers = null;
	Scanner sc = new Scanner(System.in);
	int ack =0;

	public int infoDisplay() {
		System.out.println("1. See all IPL players.");
		System.out.println("2. See the players of your team.");
		System.out.println("3. See the batters.");
		System.out.println("4. See the bowllers.");
		System.out.println("5. See all-rounders.");
		System.out.println("6. See highest run maker from your chosen team.");
		System.out.println("7. See highest run maker from all the players.");
		System.out.println("8. To insert new player.");
		System.out.println("9. To update the runs of player by his name.");
		System.out.println("10. Exit.");
		System.out.println("\n===============================================================\n");
		return sc.nextInt();
	}

	public void format(List<Player> list) {
		System.out.println("Jersy N. \t NAME \t\tRUNS \t  Wickets \tTNAME");
		System.out.println("-------------------------------------------------------------");
		for (Player p : list) {
			System.out.println(p.getJn() + "\t " + p.getName() + "\t\t" + p.getRuns() + "\t    " + p.getWickets()
					+ "\t\t" + p.gettName());
		}
		System.out.println("\n===============================================================\n");

	}

	public void showMessage() {
		System.out.println("Enter valid choice......");
	}

	public List<Player> getAllPlayers() {
		dao = new Playerdao();
		List<Player> allPlayers = dao.getAllPlayers();
		return allPlayers;
	}

	public int insertNewPlayer(int id, int jn, String pName, int runs, int wk, String tName, String spec) {
		dao = new Playerdao();
	    ack = dao.insertNewPlayer(id, jn, pName, runs, wk, tName, spec);
		return ack;
	}

	public int updatePlayer(String pName, int runs) {
		dao = new Playerdao();
		ack = dao.updatePlayer(pName, runs);
		return ack;
	}

	public List<Player> getPlayersByTeam(String team) {
		allPlayers = this.getAllPlayers();
		List<Player> teamPlayers = new ArrayList<>();
		for (Player p : allPlayers) {
			if (team.equalsIgnoreCase(p.gettName()))
				teamPlayers.add(p);
		}
		return teamPlayers;
	}

	public List<Player> getBatters() {
		allPlayers = this.getAllPlayers();
		List<Player> batters = new ArrayList<>();
		for (Player p : allPlayers) {
			if ("Batter".equalsIgnoreCase(p.getSpec()))
				batters.add(p);
		}
		return batters;
	}

	public List<Player> getbowlers() {
		allPlayers = this.getAllPlayers();
		List<Player> bowlers = new ArrayList<>();
		for (Player p : allPlayers) {
			if ("Bowler".equalsIgnoreCase(p.getSpec()))
				bowlers.add(p);
		}
		return bowlers;
	}

	public List<Player> getAllRounder() {
		allPlayers = this.getAllPlayers();
		List<Player> allRounders = new ArrayList<>();
		for (Player p : allPlayers) {
			if ("All-Rounder".equalsIgnoreCase(p.getSpec()))
				allRounders.add(p);
		}
		return allRounders;
	}

	public List<Player> gethighestRunsTeamWise(String team) {
		allPlayers = this.getAllPlayers();
		List<Player> highestRunsTeamWise = new ArrayList<>();
		int maxRuns = Integer.MIN_VALUE;
		for (Player p : allPlayers) {
			if (team.equalsIgnoreCase(p.gettName())) {
				if (p.getRuns() > maxRuns) {
					maxRuns = p.getRuns();
				}
			}
		}
		for (Player p : allPlayers) {
			if (team.equalsIgnoreCase(p.gettName()) && p.getRuns() == maxRuns) {
				highestRunsTeamWise.add(p);
			}
		}
		return highestRunsTeamWise;
	}

	public List<Player> gethighestRunsMaker() {
		allPlayers = this.getAllPlayers();
		List<Player> highestRunsMaker = new ArrayList<>();
		int maxRuns = Integer.MIN_VALUE;
		for (Player p : allPlayers) {
			if (p.getRuns() > maxRuns) {
				maxRuns = p.getRuns();
				highestRunsMaker.add(p);
			}
		}
		return highestRunsMaker;
	}

}

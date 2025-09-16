package com.tka.controller;

import java.util.List;
import java.util.Scanner;

import com.tka.entity.Player;
import com.tka.service.Playerservice;

public class PlayerController {

	Playerservice ps = new Playerservice();
	Scanner sc = new Scanner(System.in);
	String tName = null;
	int id = 0;
	int jn = 0;
	String pName = null;
	int runs = 0;
	int wk = 0;
	String spec = null;

	public void start() {
		while (true) {
			int choice = ps.infoDisplay();
			switch (choice) {
			case 1:
				List<Player> allPlayers = ps.getAllPlayers();
				ps.format(allPlayers);
				break;

			case 2:
				System.out.println("Enter team name : ");
				try {
					tName = sc.nextLine();
				} catch (Exception e) {
					System.out.println("Something went wrong while reading input: " + e.getMessage());
				}

				List<Player> teamPlayers = ps.getPlayersByTeam(tName);
				ps.format(teamPlayers);
				break;

			case 3:
				List<Player> batters = ps.getBatters();
				ps.format(batters);
				break;

			case 4:
				List<Player> bowlers = ps.getbowlers();
				ps.format(bowlers);
				break;

			case 5:
				List<Player> allRounders = ps.getAllRounder();
				ps.format(allRounders);
				break;

			case 6:
				System.out.println("Enter team name : ");
				try {
					tName = sc.nextLine();
				} catch (Exception e) {
					System.out.println("Something went wrong while reading input: " + e.getMessage());
				}
				List<Player> highestRunsTeamWise = ps.gethighestRunsTeamWise(tName);
				ps.format(highestRunsTeamWise);
				break;

			case 7:
				List<Player> highestRunsMaker = ps.gethighestRunsMaker();
				ps.format(highestRunsMaker);
				break;

			case 8:
				try {
					System.out.println("Enter id : ");
					id = sc.nextInt();
					sc.nextLine();
					System.out.println("Enter jersy number : ");
					jn = sc.nextInt();
					sc.nextLine();
					System.out.println("Enter player name : ");
					pName = sc.nextLine();
					System.out.println("Enter runs : ");
					runs = sc.nextInt();
					sc.nextLine();
					System.out.println("Enter wickets : ");
					wk = sc.nextInt();
					sc.nextLine();
					System.out.println("Enter player specification : ");
					spec = sc.nextLine();
				} catch (Exception e) {
					System.out.println("Something went wrong while reading input: " + e.getMessage());
				}
				int row = ps.insertNewPlayer(id, jn, pName, runs, wk, tName, spec);
				System.out.println(row + " Player inserted successfully..........!");
				System.out.println("\n===============================================================\n");
				break;
				
			case 9:
				try {
					System.out.println("Enter player name : ");
					pName = sc.nextLine();
					System.out.println("Enter runs : ");
					runs = sc.nextInt();
				}catch (Exception e) {
					System.out.println("Something went wrong while reading input: " + e.getMessage());
				}
				int ack = ps.updatePlayer( pName, runs);
				System.out.println(ack + " Player updated successfully..........!");
				System.out.println("\n===============================================================\n");
				break;
				
			case 10:
				System.out.println("Exiting program... Goodbye!");
	            System.exit(0);
				break;

			default:
				ps.showMessage();
				break;
			}
		}

	}

}

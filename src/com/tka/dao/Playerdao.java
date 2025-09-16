package com.tka.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tka.entity.Player;
import com.tka.utility.PlayerUtility;

public class Playerdao {

	List<Player> db = null;
	Connection cn = null;
	Player obj = null;

	int ack = 0;

	public List<Player> getAllPlayers() {

		String query = "SELECT * FROM player";
		db = new ArrayList<>();

		try {
			cn = PlayerUtility.getConnection();

			Statement st = cn.createStatement();

			ResultSet rs = st.executeQuery(query);

			while (rs.next()) {
				int id = rs.getInt(1);
				int jn = rs.getInt(2);
				String name = rs.getString(3);
				int runs = rs.getInt(4);
				int wickets = rs.getInt(5);
				String tname = rs.getString(6);
				String spec = rs.getString(7);

				obj = new Player(id, jn, name, runs, wickets, tname, spec);
				db.add(obj);
			}
		}

		catch (SQLException e) {
			e.printStackTrace();
		}

		return db;
	}

	public int insertNewPlayer(int id, int jn, String pName, int runs, int wk, String tName, String spec) {

		String query = "INSERT INTO player VALUES (?,?,?,?,?,?,?)";
		try {
			cn = PlayerUtility.getConnection();

			PreparedStatement pst = cn.prepareStatement(query);

			pst.setInt(1, id);
			pst.setInt(2, jn);
			pst.setString(3, pName);
			pst.setInt(4, runs);
			pst.setInt(5, wk);
			pst.setString(6, tName);
			pst.setString(7, spec);

			ack = pst.executeUpdate();

		} catch (SQLException e) {
			
			e.printStackTrace();
		}

		return ack;
	}

	public int updatePlayer(String pName, int runs) {

		String query = "UPDATE player SET runs = ? WHERE pName = ?";

		try {
			cn = PlayerUtility.getConnection();

			PreparedStatement pst = cn.prepareStatement(query);

			pst.setInt(1, runs);
			pst.setString(2, pName);
			ack = pst.executeUpdate();

		} catch (SQLException e) {
			
			e.printStackTrace();
		}

		return ack;
	}

}

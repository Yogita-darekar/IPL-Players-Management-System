package com.tka.entity;

public class Player {
	private int id;
	private int jn;
	private String name;
	private int runs;
	private int wickets;
	private String tName;
	private String spec;
	
	Player()
	{
		
	}
	
	public Player(int id ,int jn, String name, int runs, int wickets, String tName, String spec) {
		super();
		this.id = id;
		this.jn = jn;
		this.name = name;
		this.runs = runs;
		this.wickets = wickets;
		this.tName = tName;
		this.spec = spec;
	}
	
	public void setSpec(String spec) {
		this.spec = spec;
	}
	
	public String getSpec() {
		return spec;
	}

	public void setJn(int jn) {
		this.jn = jn;
	}

	public int getJn() {
		return jn;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRuns() {
		return runs;
	}
	public void setRuns(int runs) {
		this.runs = runs;
	}
	public int getWickets() {
		return wickets;
	}
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public void setWickets(int wickets) {
		this.wickets = wickets;
	}
	public String gettName() {
		return tName;
	}
	public void settName(String tName) {
		this.tName = tName;
	}
	
	@Override
	public String toString() {
		return "Player [jn=" + jn + ", name=" + name + ", runs=" + runs + ", wickets=" + wickets + ", tName=" + tName
				+ "]";
	}

}

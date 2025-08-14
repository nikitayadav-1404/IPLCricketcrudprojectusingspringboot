package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity

@Table(name="player",schema = "advjavaspringbootcricketdb")

public class Player {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int pid;
	private int jno;
	private String pname;
	private String tname;
	private int runs;
	private int wickets;
	
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public Player(int jno, String pname, String tname, int runs, int wickets, int pid) {
		super();
		this.jno = jno;
		this.pname = pname;
		this.tname = tname;
		this.runs = runs;
		this.wickets = wickets;
		this.pid = pid;
	}
	public Player() {
		super();
	}
	public Player(int jno, String pname, String tname, int runs, int wickets) {
		super();
		this.jno = jno;
		this.pname = pname;
		this.tname = tname;
		this.runs = runs;
		this.wickets = wickets;
	}
	public int getJno() {
		return jno;
	}
	public void setJno(int jno) {
		this.jno = jno;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getTname() {
		return tname;
	}
	public void setTname(String tname) {
		this.tname = tname;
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
	public void setWickets(int wickets) {
		this.wickets = wickets;
	}
	@Override
	public String toString() {
		return "Player [jno=" + jno + ", pname=" + pname + ", tname=" + tname + ", runs=" + runs + ", wickets="
				+ wickets + ", pid=" + pid + ", getPid()=" + getPid() + ", getJno()=" + getJno() + ", getPname()="
				+ getPname() + ", getTname()=" + getTname() + ", getRuns()=" + getRuns() + ", getWickets()="
				+ getWickets() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}
	

}

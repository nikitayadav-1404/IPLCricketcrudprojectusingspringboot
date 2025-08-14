package com.tka.service;

import java.util.List;

import com.tka.entity.Player;

public interface IPLServiceinterface {
	List<Player> getAllPlayers();
	List<Player> getAllPlayersTeam(String tn);
	List<Player> getAllbowlers(String tn);
	List<Player> getAllbaters(String tn);
	List<Player> getAllrounders(String tn);
	List<Player> getAllmaximumruns(String tn);
	List<Player> getAllminimumruns(String tn);
	List<Player> getAllaverageruns(String tn);
	

	 
}

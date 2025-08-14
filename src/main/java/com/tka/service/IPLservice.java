package com.tka.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.tka.entity.Player;
import com.tka.repository.IPLRepository;


@Service
public class IPLservice  implements IPLServiceinterface{

	  @Autowired
	  IPLRepository iplrepository;
	@Override
	public List<Player> getAllPlayers() {
		// TODO Auto-generated method stub
		System.err.println(" in iplservice");
		List<Player> db= iplrepository.getAllPlayers();
		return db;
	}

	@Override
	public List<Player> getAllPlayersTeam(String tn) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Player> getAllbowlers(String tn) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Player> getAllbaters(String tn) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Player> getAllrounders(String tn) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Player> getAllmaximumruns(String tn) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Player> getAllminimumruns(String tn) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Player> getAllaverageruns(String tn) {
		// TODO Auto-generated method stub
		return null;
	}
	
	 public String deleteonePlayer(int jn)
	  {
		 String msg= iplrepository.deleteonePlayer(jn);
		  return msg;
	  }

	public Player getonePlayers(int jn) {
		// TODO Auto-generated method stub
		 Player obj= iplrepository.getonePlayers(jn);
			
			return obj;
		
	}

	public String addOnePlayer(Player obj) {
		String msg	= iplrepository.addOnePlayer(obj);
		
		// TODO Auto-generated method stub
		return msg;
	}

	public String addmanyPlayer(List<Player> db) {
        String msg	= iplrepository.addmanyPlayer(db);
		
		// TODO Auto-generated method stub
		return msg;
		
	}

	public String updateOnePlayer(Player obj) {
		
     String msg	= iplrepository.updateOnePlayer(obj);
		
		// TODO Auto-generated method stub
		return msg;
	}

	public String updatepatchOnePlayer(int pk, Map<String, Object> data) {
            String msg	= iplrepository.updatepatchOnePlayer(pk,data);
		
		// TODO Auto-generated method stub
		return msg;
	}

	
		
	}



package com.tka.repository;

import java.util.List;
import java.util.Map;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Player;
@Repository
public class IPLRepository {
	@Autowired
	SessionFactory sessionFactory;

	public List<Player> getAllPlayers() {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		
		@SuppressWarnings("deprecation")
		Criteria criteria = session.createCriteria(Player.class);
		
		List<Player> listofplayers = criteria.list();
		
		
		
		return listofplayers ;//rightclick+openhierarchy ctrl+alt+h for hierarchy
	}

	public Player getonePlayers(int jn) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		Player obj=session.get(Player.class, jn);
		if(obj!=null)
		{
			return obj;
		}
		else
		{
			return null;
		}
		
	}

	public String deleteonePlayer(int jn) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();//for insert updatae delete
		Player obj=session.get(Player.class, jn);
		if(obj!=null)
		{
			session.delete(obj);
			tx.commit();
			session.close();
		}
		else
		{
			return "player not found";
		}
		return " player delete";
	}

	public String addOnePlayer(Player obj) {
		Session session = sessionFactory.openSession();
		// TODO Auto-generated method stub
		Transaction tx = session.beginTransaction();
		 session.save(obj);
		 tx.commit();
			session.close();
		
		return "object added into db succesfully";
		}

	public String addmanyPlayer(List<Player> db) {
		// TODO Auto-generated method stub
		for (Player player : db) { //for each loop
			addOnePlayer(player);
			}
			return "all object save succesfully";
		
	}

	public String updateOnePlayer(Player obj) {
		// TODO Auto-generated method stub
		Session session = sessionFactory.openSession();
		
		Transaction tx = session.beginTransaction();
		//Player data=session.get(Player.class, obj.getPid());
		//data.setJno(0);
         session.update(obj);
         tx.commit();
			session.close();
		
		return "object updated succesfully into db";
	}

	public String updatepatchOnePlayer(int pk, Map<String, Object> data) {
		Session session = sessionFactory.openSession();
		Transaction tx = session.beginTransaction();//for insert updatae delete
		Player obj=session.get(Player.class, pk);
		if(obj!=null)
		{
			if(data.containsKey("tname"))
			{
				obj.setTname((String) data.get("tname"));
			}
			if(data.containsKey("runs"))
			{
				obj.setRuns((int) data.get("runs"));
			}
			session.update(obj);
			tx.commit();
			session.close();
			return "player data updated succesfully in db";
		}
		else
		{
			return "player not found";
		}
		
	}

	

	//public String addmanyPlayer(List<Player> db) {
		// TODO Auto-generated method stub
		//for (Player player : db) { //for each loop
	//		addOnePlayer(player);
		//}
	//	return "all object save succesfully";
	//}

}

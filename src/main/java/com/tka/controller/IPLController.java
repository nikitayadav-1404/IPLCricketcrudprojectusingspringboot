package com.tka.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Player;
import com.tka.service.IPLservice;


@RestController
@RequestMapping("/ipl2025")

public class IPLController {
	@Autowired
	IPLservice iplservice;
	 
	@GetMapping("/getallplayers")
	List<Player> getAllPlayers()
	{
		System.err.println(" we are in iplcontroller");
		 List<Player> db=iplservice.getAllPlayers();
	   return db;
	   
     }
	@GetMapping("/getoneplayers")
    Object getonePlayer(@RequestParam("id") int jn)
	{
		 Player obj=iplservice.getonePlayers(jn);
		 if(obj!=null)
		 {
			 return obj;
		 }
		 else
		 {
			 return "player not exist";
			 
		 }
	        }
	   @DeleteMapping("/deleteoneplayer")
	    public String deleteonePlayer(@RequestParam("id") int jn)
	   {
		   String msg=iplservice.deleteonePlayer(jn);
		   return null;
	   }
	   @PostMapping("/addOnePlayer")
	   String  addOnePlayer(@RequestBody Player obj)//inserting OnePlayer
	   {
		   String msg=iplservice.addOnePlayer(obj);
		   
		   return msg;
	   }
	   @PostMapping("/addmanyPlayer")
	   String  addmanyPlayer(@RequestBody List<Player> db)//inserting manyPlayer
	   {
		   String msg=iplservice.addmanyPlayer(db);
		   
		   return msg;
	   }
	   @PutMapping("/updateOnePlayer")
	   String  updateOnePlayer(@RequestBody Player obj)//update OnePlayer
	   {
		   String msg=iplservice.updateOnePlayer(obj);
		   
		   return msg;
	   }
	   @PatchMapping("/updatepatch")
	   String  updatepatchOnePlayer(@RequestParam("id") int pk,@RequestBody Map<String, Object>data)//update OnePlayer
	   {
		   String msg=iplservice.updatepatchOnePlayer(pk,data);
		   
		   return msg;
	   }
}  
//batch upadate of multiple data

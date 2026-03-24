package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.PersonDetails;
import com.netz.ReconTxns.Service.PersonDetailsService;

@RestController
@RequestMapping("/api")
public class PersonDetailsController {
	
	@Autowired
	public PersonDetailsService ser;
	
	@GetMapping("/hi")
	public List<PersonDetails> getAll(){
		System.out.println("entry to controller");
		return ser.getAllData();
	}
	

}

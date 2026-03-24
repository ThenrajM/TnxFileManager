package com.netz.ReconTxns.Controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.CounterFeitRepository;

@RestController
@RequestMapping(value= {"/hello"})
public class Controller {
	@Autowired
 	private CounterFeitRepository counterfeitRepo;
	 
    @RequestMapping(value={"/thaen"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
 	public String raj() {
 		return "Hello Thaen!";
 	}
}

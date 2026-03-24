package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBTransactionSearchMasterRepository;

@RestController
@RequestMapping("/MasterTxnsSearch")
public class TMBTransactionSearchMasterController 
{

	@Autowired
	private TMBTransactionSearchMasterRepository txnSearchRepo;
	

	@GetMapping("/TypeIt/{rcvDate}/{Tabletype}")
	public List<Object[]> txnSearch(@PathVariable("rcvDate") String rcvDate,@PathVariable("Tabletype") String Tabletype) {
		
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt(rcvDate);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt(rcvDate);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt(rcvDate);
		}
		
	}
	
	@GetMapping("/TypeIt1/{rcvDate}/{authcode}/{Tabletype}")
	public List<Object[]> txnSearch1(@PathVariable("rcvDate") String rcvDate,
			@PathVariable("authcode") String authcode,@PathVariable("Tabletype") String Tabletype) {
		
		
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt1(rcvDate, authcode);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt1(rcvDate,authcode);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt1(rcvDate,authcode);
		}
	}
	
	@GetMapping("/TypeIt2/{rcvDate}/{encPan}/{Tabletype}")
	public List<Object[]> txnSearch2(@PathVariable("rcvDate") String rcvDate,
			@PathVariable("encPan") String encPan ,@PathVariable("Tabletype") String Tabletype) {
		
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt2(rcvDate, encPan);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt2(rcvDate, encPan);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt2(rcvDate, encPan);
		}
	}
	
	@GetMapping("/TypeIt3/{rcvDate}/{encPan}/{authcode}/{Tabletype}")
	public List<Object[]> txnSearch3(@PathVariable("rcvDate") String rcvDate,
			@PathVariable("encPan") String encPan,
			@PathVariable("authcode") String authcode,@PathVariable("Tabletype") String Tabletype) {
		
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt3(rcvDate, encPan, authcode);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt3(rcvDate, encPan, authcode);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt3(rcvDate, encPan, authcode);
		}
	}
	

	@GetMapping("/TypeIt4/{rcvDate}/{cardNo}/{Tabletype}")
	public List<Object[]> txnSearch4(@PathVariable("rcvDate") String rcvDate, 
			@PathVariable("cardNo") String cardNo,@PathVariable("Tabletype") String Tabletype)
	{
			
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt4(rcvDate, cardNo);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt4(rcvDate, cardNo);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt4(rcvDate, cardNo);
		}

	}
	
	@GetMapping("/TypeIt5/{rcvDate}/{cardNo}/{authcode}/{Tabletype}")
	public List<Object[]> txnSearch5(@PathVariable("rcvDate") String rcvDate, @PathVariable("cardNo") String cardNo,
			@PathVariable("authcode") String authcode,@PathVariable("Tabletype") String Tabletype) {
		
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt5(rcvDate, cardNo, authcode);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt5(rcvDate, cardNo, authcode);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt5(rcvDate, cardNo, authcode);
		}
	}
	

	@GetMapping("/TypeIt6/{rcvDate}/{cardNo}/{encPan}/{Tabletype}")
	public List<Object[]> txnSearch6(@PathVariable("rcvDate") String rcvDate, @PathVariable("cardNo") String cardNo,
			@PathVariable("encPan") String encPan,@PathVariable("Tabletype") String Tabletype) {
		
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt6(rcvDate, cardNo, encPan);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt6(rcvDate, cardNo, encPan);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt6(rcvDate, cardNo, encPan);
		}
	}
	

	@GetMapping("/TypeIt7/{rcvDate}/{cardNo}/{encPan}/{authcode}/{Tabletype}")
	public List<Object[]> txnSearch7(@PathVariable("rcvDate") String rcvDate, @PathVariable("cardNo") String cardNo,
			@PathVariable("encPan") String encPan, @PathVariable("authcode") String authcode
			,@PathVariable("Tabletype") String Tabletype) {
		
		if(Tabletype.equals("MASTERIT")) {
			return txnSearchRepo.getTxnSearchMasterIt7(rcvDate, cardNo, encPan, authcode);
		}
		else if(Tabletype.equals("HOSTIT")) {
			return txnSearchRepo.getTxnSearchHostIt7(rcvDate, cardNo, encPan, authcode);
		}
		else {
			return txnSearchRepo.getTxnSearchSwitchIt7(rcvDate, cardNo, encPan, authcode);
		}

	}
	
	@GetMapping("/TypeIt8/{rcvDate}/{arnNo}")
	public List<Object[]> txnSearch8(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo) {
		return txnSearchRepo.getTxnSearchMasterIt8(rcvDate, arnNo);
	}
	

	@GetMapping("/TypeIt9/{rcvDate}/{arnNo}/{authcode}")
	public List<Object[]> txnSearch9(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo,
			@PathVariable("authcode") String authcode) {
		return txnSearchRepo.getTxnSearchMasterIt9(rcvDate, arnNo, authcode);
	}
	

	@GetMapping("/TypeIt10/{rcvDate}/{arnNo}/{encPan}")
	public List<Object[]> txnSearch10(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo,
			@PathVariable("encPan") String encPan) {
		return txnSearchRepo.getTxnSearchMasterIt10(rcvDate, arnNo, encPan);
	}
	

	@GetMapping("/TypeIt11/{rcvDate}/{arnNo}/{encPan}/{authcode}")
	public List<Object[]> txnSearch11(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo,
		 @PathVariable("encPan") String encPan,	@PathVariable("authcode") String authcode) {
		return txnSearchRepo.getTxnSearchMasterIt11(rcvDate,arnNo,encPan, authcode);
	}

	@GetMapping("/TypeIt12/{rcvDate}/{arnNo}/{cardNo}")
	public List<Object[]> txnSearch12(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo,
			@PathVariable("cardNo") String cardNo) {
		return txnSearchRepo.getTxnSearchMasterIt12(rcvDate, arnNo, cardNo);
	}

	@GetMapping("/TypeIt13/{rcvDate}/{arnNo}/{cardNo}/{authcode}")
	public List<Object[]> txnSearch13(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo,
		 @PathVariable("cardNo") String cardNo,	@PathVariable("authcode") String authcode) {
		return txnSearchRepo.getTxnSearchMasterIt13(rcvDate,arnNo,cardNo, authcode);
	}
	

	@GetMapping("/TypeIt14/{rcvDate}/{arnNo}/{cardNo}/{encPan}")
	public List<Object[]> txnSearch14(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo,
			@PathVariable("cardNo") String cardNo, @PathVariable("encPan") String encPan) {
		return txnSearchRepo.getTxnSearchMasterIt14(rcvDate, arnNo, cardNo, encPan);
	}

	@GetMapping("/TypeIt15/{rcvDate}/{arnNo}/{cardNo}/{encPan}/{authcode}")
	public List<Object[]> txnSearch15(@PathVariable("rcvDate") String rcvDate, @PathVariable("arnNo") String arnNo,
			@PathVariable("cardNo") String cardNo, @PathVariable("encPan") String encPan,
			@PathVariable("authcode") String authcode) {
		return txnSearchRepo.getTxnSearchMasterIt15(rcvDate, arnNo, cardNo, encPan, authcode);
	}

	@GetMapping("/cardno/{frmDate}/{toDate}/{cardNo}")
	public List<Object[]> getTxnSearchMasterItCard(@PathVariable("frmDate") String frmDate, @PathVariable("toDate") String toDate,
			@PathVariable("cardNo") String cardNo) {
		return txnSearchRepo.getTxnSearchMasterItCard(frmDate, toDate, cardNo);
	}
	
	@GetMapping("/accno/{frmDate}/{toDate}/{encPan}")
	public List<Object[]> getTxnSearchMasterItAcc(@PathVariable("frmDate") String frmDate, @PathVariable("toDate") String toDate
			, @PathVariable("encPan") String encPan) {
		return txnSearchRepo.getTxnSearchMasterItAcc(frmDate,toDate, encPan);
	}
}

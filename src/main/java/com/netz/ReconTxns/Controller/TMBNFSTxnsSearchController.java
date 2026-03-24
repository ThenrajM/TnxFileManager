package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBNFSTxnsSearchRepository;

@RestController
@RequestMapping("/txnstatus")
public class TMBNFSTxnsSearchController {

	@Autowired
	private TMBNFSTxnsSearchRepository txnStatusAcqRepo;
	
	@GetMapping("/acqIss/{curRecDate}/{IorA}")
	public List<Object[]> txnSearch(@PathVariable("curRecDate") String curRecDate, @PathVariable("IorA") String IorA) {
		
		if (IorA.equals("A")) {
			return txnStatusAcqRepo.getTxnAcqStatus(curRecDate);

		} 
		else {
			return txnStatusAcqRepo.getTxnIssStatus(curRecDate);
		}
	}
	
	@GetMapping("/acqIss1/{curRecDate}/{txnAmt}/{IorA}")
	public List<Object[]> txnSearch1(@PathVariable("curRecDate") String curRecDate,
			@PathVariable("txnAmt") String txnAmt, @PathVariable("IorA") String IorA) {

		if (IorA.equals("A")) 
		{
			return txnStatusAcqRepo.getTxnAcqStatus1(curRecDate, txnAmt);
		} else {
			return txnStatusAcqRepo.getTxnIssStatus1(curRecDate, txnAmt);
		}

	}

		@GetMapping("/acqIss2/{curRecDate}/{refNo}/{IorA}")
		public List<Object[]> txnSearch2(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("refNo") String refNo, @PathVariable("IorA") String IorA) 
		{
			
			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus2(curRecDate, refNo);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus2(curRecDate, refNo);
			}

		}

		@GetMapping("/acqIss3/{curRecDate}/{refNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch3(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("refNo") String refNo,@PathVariable("txnAmt") String txnAmt, @PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus3(curRecDate, refNo,txnAmt);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus3(curRecDate, refNo,txnAmt);
			}

		}

		@GetMapping("/acqIss4/{curRecDate}/{atmid}/{IorA}")
		public List<Object[]> txnSearch4(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("atmid") String atmid, @PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus4(curRecDate, atmid);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus4(curRecDate, atmid);
			}

		}

		@GetMapping("/acqIss5/{curRecDate}/{atmid}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch5(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("atmid") String atmid, @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus5(curRecDate, atmid, txnAmt);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus5(curRecDate, atmid, txnAmt);
			}

		}

		@GetMapping("/acqIss6/{curRecDate}/{atmid}/{refNo}/{IorA}")
		public List<Object[]> txnSearch6(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("atmid") String atmid, @PathVariable("refNo") String refNo,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus6(curRecDate, atmid, refNo);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus6(curRecDate, atmid, refNo);
			}

		}

		@GetMapping("/acqIss7/{curRecDate}/{atmid}/{refNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch7(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("atmid") String atmid,@PathVariable("refNo") String refNo,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus7(curRecDate, atmid,refNo, txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus7(curRecDate, atmid,refNo, txnAmt);
			}

		}
		
		@GetMapping("/acqIss8/{curRecDate}/{accNo}/{IorA}")
		public List<Object[]> txnSearch8(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("accNo") String accNo,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus8(curRecDate, accNo);

			} else {
				return txnStatusAcqRepo.getTxnIssStatus8(curRecDate, accNo);

			}

		}

		@GetMapping("/acqIss9/{curRecDate}/{accNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch9(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("accNo") String accNo,@PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus9(curRecDate, accNo,txnAmt);

			} else {
				return txnStatusAcqRepo.getTxnIssStatus9(curRecDate, accNo,txnAmt);

			}

		}

	    @GetMapping("/acqIss10/{curRecDate}/{refNo}/{accNo}/{IorA}")
	    public List<Object[]> txnSearch10(
	            @PathVariable("curRecDate") String curRecDate,
	            @PathVariable("accNo") String accNo,
	            @PathVariable("refNo") String refNo,
	            @PathVariable("IorA") String IorA    ) {
	    	
	    	if (IorA.equals("A")) {
	    		 return txnStatusAcqRepo.getTxnAcqStatus10(curRecDate, accNo,refNo);

			} else {
				 return txnStatusAcqRepo.getTxnIssStatus10(curRecDate, accNo,refNo);

				}

			}

	    @GetMapping("/acqIss11/{curRecDate}/{accNo}/{refNo}/{pan}/{IorA}")
	    public List<Object[]> txnSearch11(
	            @PathVariable("curRecDate") String curRecDate,
	            @PathVariable("accNo") String accNo,
	            @PathVariable("refNo") String refNo,
	            @PathVariable("txnAmt") String txnAmt,@PathVariable("IorA") String IorA) {
	    	
	    	if (IorA.equals("A")) {
	    		 return txnStatusAcqRepo.getTxnAcqStatus11(curRecDate,accNo,refNo, txnAmt);

			} else {
				 return txnStatusAcqRepo.getTxnIssStatus11(curRecDate,accNo,refNo, txnAmt);
				}

			}

	    @GetMapping("/acqIss12/{curRecDate}/{accNo}/{atmid}/{IorA}")
	    public List<Object[]> txnSearch12(
	            @PathVariable("curRecDate") String curRecDate,
	            @PathVariable("accNo") String accNo,
	            @PathVariable("atmid") String atmid,
	            @PathVariable("IorA") String IorA ) {
	    	
	    	if (IorA.equals("A")) {
	    		 return txnStatusAcqRepo.getTxnAcqStatus12(curRecDate, accNo,atmid);

				} else {
					return txnStatusAcqRepo.getTxnIssStatus12(curRecDate, accNo,atmid);
				}

			}

	    @GetMapping("/acqIss13/{curRecDate}/{accNo}/{atmid}/{txnAmt}/{IorA}")
	    public List<Object[]> txnSearch13(
	            @PathVariable("curRecDate") String curRecDate,
	            @PathVariable("accNo") String accNo,
	            @PathVariable("atmid") String atmid,
	            @PathVariable("txnAmt") String txnAmt,
	            @PathVariable("IorA") String IorA  ) {
	    	
	    	if (IorA.equals("A")) {
	    		return txnStatusAcqRepo.getTxnAcqStatus13(curRecDate,accNo, atmid, txnAmt);

			} else {
				return txnStatusAcqRepo.getTxnIssStatus13(curRecDate,accNo, atmid, txnAmt);
			}

		}

	    @GetMapping("/acqIss14/{curRecDate}/{accNo}/{atmid}/{refNo}/{IorA}")
	    public List<Object[]> txnSearch14(
	            @PathVariable("curRecDate") String curRecDate,
	            @PathVariable("accNo") String accNo,
	            @PathVariable("atmid") String atmid,
	            @PathVariable("refNo") String refNo,
	            @PathVariable("IorA") String IorA  ) {
	    	
	    	if (IorA.equals("A")) {
	    		return txnStatusAcqRepo.getTxnAcqStatus14(curRecDate,accNo, atmid, refNo);

			} else {
				return txnStatusAcqRepo.getTxnIssStatus14(curRecDate,accNo, atmid, refNo);
			}

		}
	    
	    @GetMapping("/acqIss15/{curRecDate}/{accNo}/{atmid}/{refNo}/{txnAmt}/{IorA}")
	    public List<Object[]> txnSearch15(
	            @PathVariable("curRecDate") String curRecDate,
	            @PathVariable("accNo") String accNo,
	            @PathVariable("atmid") String atmid,
	            @PathVariable("refNo") String refNo,
	            @PathVariable("txnAmt") String txnAmt,
	            @PathVariable("IorA") String IorA  ) {
	    	
	    	if (IorA.equals("A")) {
	    		return txnStatusAcqRepo.getTxnAcqStatus15(curRecDate,accNo, atmid, refNo,txnAmt);

			} else {
				return txnStatusAcqRepo.getTxnIssStatus15(curRecDate,accNo, atmid, refNo,txnAmt);
			}

		}
	    
		@GetMapping("/acqIss16/{curRecDate}/{pan}/{IorA}")
		public List<Object[]> txnSearch16(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("pan") String pan, @PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus16(curRecDate, pan);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus16(curRecDate, pan);
			}

		}

		@GetMapping("/acqIss17/{curRecDate}/{pan}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch17(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("pan") String pan, @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus17(curRecDate, pan, txnAmt);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus17(curRecDate, pan, txnAmt);
			}

		}

		@GetMapping("/acqIss18/{curRecDate}/{pan}/{refNo}/{IorA}")
		public List<Object[]> txnSearch18(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("pan") String pan, @PathVariable("refNo") String refNo,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus18(curRecDate, pan, refNo);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus18(curRecDate, pan, refNo);
			}

		}

		@GetMapping("/acqIss19/{curRecDate}/{pan}/{refNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch19(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("refNo") String refNo,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus19(curRecDate, pan,refNo, txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus19(curRecDate, pan,refNo, txnAmt);
			}

		}
		
		@GetMapping("/acqIss20/{curRecDate}/{pan}/{atmId}/{IorA}")
		public List<Object[]> txnSearch20(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("pan") String pan, @PathVariable("atmId") String atmId,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus20(curRecDate, pan, atmId);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus20(curRecDate, pan, atmId);
			}

		}


		@GetMapping("/acqIss21/{curRecDate}/{pan}/{atmid}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch21(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("atmid") String atmid,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus21(curRecDate, pan,atmid, txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus21(curRecDate, pan,atmid, txnAmt);
			}

		}

		
		@GetMapping("/acqIss22/{curRecDate}/{pan}/{atmid}/{refNo}/{IorA}")
		public List<Object[]> txnSearch22(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("atmid") String atmid,
				 @PathVariable("refNo") String refNo,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus22(curRecDate, pan,atmid, refNo);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus22(curRecDate, pan,atmid, refNo);
			}

		}
		
		@GetMapping("/acqIss23/{curRecDate}/{pan}/{atmid}/{refNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch23(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("atmid") String atmid,
				 @PathVariable("refNo") String refNo,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus23(curRecDate, pan,atmid,refNo, txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus23(curRecDate, pan,atmid,refNo, txnAmt);
			}

		}

		@GetMapping("/acqIss24/{curRecDate}/{pan}/{accNo}/{IorA}")
		public List<Object[]> txnSearch24(@PathVariable("curRecDate") String curRecDate,
				@PathVariable("pan") String pan, @PathVariable("accNo") String accNo,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus24(curRecDate, pan, accNo);
			} else {
				return txnStatusAcqRepo.getTxnIssStatus24(curRecDate, pan, accNo);
			}

		}


		@GetMapping("/acqIss25/{curRecDate}/{pan}/{accNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch25(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("accNo") String accNo,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus25(curRecDate, pan,accNo, txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus25(curRecDate, pan,accNo, txnAmt);
			}

		}

		
		@GetMapping("/acqIss26/{curRecDate}/{pan}/{accNo}/{refNo}/{IorA}")
		public List<Object[]> txnSearch26(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("accNo") String accNo,
				 @PathVariable("refNo") String refNo,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus26(curRecDate, pan,accNo, refNo);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus26(curRecDate, pan,accNo, refNo);
			}

		}
		
		@GetMapping("/acqIss27/{curRecDate}/{pan}/{accNo}/{refNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch27(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("accNo") String accNo,
				 @PathVariable("refNo") String refNo,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus27(curRecDate, pan,accNo,refNo, txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus27(curRecDate, pan,accNo,refNo, txnAmt);
			}

		}
		
		@GetMapping("/acqIss28/{curRecDate}/{pan}/{accNo}/{atmid}/{IorA}")
		public List<Object[]> txnSearch28(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("accNo") String accNo,
				 @PathVariable("atmid") String atmid,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus28(curRecDate, pan,accNo, atmid);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus28(curRecDate, pan,accNo, atmid);
			}

		}
		
		@GetMapping("/acqIss29/{curRecDate}/{pan}/{accNo}/{atmid}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch29(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("accNo") String accNo,
				 @PathVariable("atmid") String atmid,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus29(curRecDate, pan,accNo,atmid, txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus29(curRecDate, pan,accNo,atmid, txnAmt);
			}

		}
		
		@GetMapping("/acqIss30/{curRecDate}/{pan}/{accNo}/{atmid}/{refNo}/{IorA}")
		public List<Object[]> txnSearch30(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("accNo") String accNo,
				 @PathVariable("atmid") String atmid,
				 @PathVariable("refNo") String refNo,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus30(curRecDate, pan,accNo,atmid, refNo);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus30(curRecDate, pan,accNo,atmid, refNo);
			}

		}
		
		@GetMapping("/acqIss31/{curRecDate}/{pan}/{accNo}/{atmid}/{refNo}/{txnAmt}/{IorA}")
		public List<Object[]> txnSearch31(@PathVariable("curRecDate") String curRecDate,
				 @PathVariable("pan") String pan,@PathVariable("accNo") String accNo,
				 @PathVariable("atmid") String atmid,
				 @PathVariable("refNo") String refNo,
				 @PathVariable("txnAmt") String txnAmt,
				@PathVariable("IorA") String IorA) {

			if (IorA.equals("A")) {
				return txnStatusAcqRepo.getTxnAcqStatus31(curRecDate, pan,accNo,atmid,refNo,txnAmt);
				
			} else {
				return txnStatusAcqRepo.getTxnIssStatus31(curRecDate, pan,accNo,atmid, refNo,txnAmt);
			}

		}
		
		}
	



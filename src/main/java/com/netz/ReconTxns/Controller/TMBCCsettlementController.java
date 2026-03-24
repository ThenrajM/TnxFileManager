package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Model.MASTERIT;
import com.netz.ReconTxns.Model.VISAIT;
import com.netz.ReconTxns.Repository.TMBCCsettlementMasterRepository;
import com.netz.ReconTxns.Repository.TMBCCsettlementRupayRepository;
import com.netz.ReconTxns.Repository.TMBCCsettlementVisaRepository;



@RestController
@RequestMapping("/TMBCCSET")
public class TMBCCsettlementController 
{
	@Autowired
	private TMBCCsettlementMasterRepository ccSetMRepo;
	
	@Autowired
	private TMBCCsettlementVisaRepository ccSetVRepo;
	
	@Autowired
	private TMBCCsettlementRupayRepository ccSetRURepo;
	
	
	@PostMapping("/saveCCSetMastCard")
	public ResponseEntity<MASTERIT> saveCCSetMastCard(@RequestBody List<MASTERIT> list) 
	{
		ccSetMRepo.save(list);
		return new ResponseEntity<MASTERIT>(HttpStatus.OK);
	}
	
	@PostMapping("/saveCCSetVisaCard")
	public ResponseEntity<VISAIT> saveCCSetVisaCard(@RequestBody List<VISAIT> list) 
	{
		ccSetVRepo.save(list);
		return new ResponseEntity<VISAIT>(HttpStatus.OK);
	}

//-------MASTER-------//-------MASTER-------//-------MASTER-------//-------MASTER-------//-------MASTER-------//-------MASTER-------//-------MASTER-------//-------MASTER-------//
	
	@RequestMapping(value = "/getM01DomATMoffusCash/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DomATMoffusCash(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01DomATMoffusCash(receiveddate);
	}
	
	@RequestMapping(value = "/getM01DomPurchase/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DomPurchase(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01DomPurchase(receiveddate);
	}
	
	@RequestMapping(value = "/getM01DomCreditReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DomCreditReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01DomCreditReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01IntATMoffusCash/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01IntATMoffusCash(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01IntATMoffusCash(receiveddate);
	}
	
	@RequestMapping(value = "/getM01IntPurchase/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01IntPurchase(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01IntPurchase(receiveddate);
	}
	
	@RequestMapping(value = "/getM01IntCreditReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01IntCreditReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01IntCreditReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01DomRefund/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DomRefund(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01DomRefund(receiveddate);
	}
	
	@RequestMapping(value = "/getM01DomCardPayment/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DomCardPayment(@PathVariable("receiveddate") String receiveddate)
	{		
		//return ccSetMRepo.getM01DomCardPayment(receiveddate);
		return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01DomPurchaseReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DomPurchaseReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01DomPurchaseReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01DomATMCashReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DomATMCashReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01DomATMCashReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01IntRefund/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01IntRefund(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01IntRefund(receiveddate);
	}
	
	@RequestMapping(value = "/getM01IntCardPayment/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01IntCardPayment(@PathVariable("receiveddate") String receiveddate)
	{		
		//return ccSetMRepo.getM01IntCardPayment(receiveddate);
		return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01IntPurchaseReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01IntPurchaseReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01IntPurchaseReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01IntATMCashReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01IntATMCashReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01IntATMCashReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getM01DisputeChargebackDebit/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DisputeChargebackDebit(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetMRepo.getM01DisputeChargebackDebit(receiveddate);
	}
	
	@RequestMapping(value = "/getM01DisputeChargebackCredit/{receiveddate}", method = RequestMethod.GET)
	public String[] getM01DisputeChargebackCredit(@PathVariable("receiveddate") String receiveddate)
	{		
		//return ccSetMRepo.getM01DisputeChargebackCredit(receiveddate);
		return new String[]{"0, 0.00, 0.00"};
	}

	
//-------VISA-------//-------VISA-------//-------VISA-------//-------VISA-------//-------VISA-------//-------VISA-------//-------VISA-------//-------VISA-------//-------VISA-------//
	
	
	@RequestMapping(value = "/getV01DomATMoffusCash/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DomATMoffusCash(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DomATMoffusCash(receiveddate);
	}
	
	@RequestMapping(value = "/getV01DomPurchase/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DomPurchase(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DomPurchase(receiveddate);
	}
	
	@RequestMapping(value = "/getV01DomCreditReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DomCreditReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DomCreditReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getV01IntATMoffusCash/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01IntATMoffusCash(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01IntATMoffusCash(receiveddate);
	}
	
	@RequestMapping(value = "/getV01IntPurchase/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01IntPurchase(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01IntPurchase(receiveddate);
	}
	
	@RequestMapping(value = "/getV01IntCreditReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01IntCreditReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01IntCreditReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getV01DomRefund/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DomRefund(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DomRefund(receiveddate);
	}
	
	@RequestMapping(value = "/getV01DomCardPayment/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DomCardPayment(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DomCardPayment(receiveddate);
	}
	
	@RequestMapping(value = "/getV01DomPurchaseReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DomPurchaseReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DomPurchaseReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getV01DomATMCashReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DomATMCashReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DomATMCashReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getV01IntRefund/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01IntRefund(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01IntRefund(receiveddate);
	}
	
	@RequestMapping(value = "/getV01IntCardPayment/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01IntCardPayment(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01IntCardPayment(receiveddate);
	}
	
	@RequestMapping(value = "/getV01IntPurchaseReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01IntPurchaseReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01IntPurchaseReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getV01IntATMCashReversal/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01IntATMCashReversal(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01IntATMCashReversal(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getV01DisputeChargebackDebit/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DisputeChargebackDebit(@PathVariable("receiveddate") String receiveddate)
	{		
		return ccSetVRepo.getV01DisputeChargebackDebit(receiveddate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getV01DisputeChargebackCredit/{receiveddate}", method = RequestMethod.GET)
	public String[] getV01DisputeChargebackCredit(@PathVariable("receiveddate") String receiveddate)
	{		
		//return ccSetVRepo.getV01DisputeChargebackCredit(receiveddate);
		return new String[]{"0, 0.00, 0.00"};
	}
	
	
//-------RUPAY-------//-------RUPAY-------//-------RUPAY-------//-------RUPAY-------////-------RUPAY-------//-------RUPAY-------//-------RUPAY-------//-------RUPAY-------//
	
	
//	@RequestMapping(value = "/getR01DomATMoffusCash/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01DomATMoffusCash(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01DomATMoffusCash(receiveddate);
//	}
	
	@RequestMapping(value = "/getR01DomPurchase/{filedate}", method = RequestMethod.GET)
	public String[] getR01DomPurchase(@PathVariable("filedate") String filedate)
	{		
		System.out.println(filedate);
		return ccSetRURepo.getR01DomPurchase(filedate);
	}
	
//	@RequestMapping(value = "/getR01DomCreditReversal/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01DomCreditReversal(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01DomCreditReversal(receiveddate);
//		//return new String[]{"0, 0.00, 0.00"};
//	}
	
//	@RequestMapping(value = "/getR01IntATMoffusCash/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01IntATMoffusCash(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01IntATMoffusCash(receiveddate);
//	}
	
	@RequestMapping(value = "/getR01IntPurchase/{filedate}", method = RequestMethod.GET)
	public String[] getR01IntPurchase(@PathVariable("filedate") String filedate)
	{		
		return ccSetRURepo.getR01IntPurchase(filedate);
	}
	
//	@RequestMapping(value = "/getR01IntCreditReversal/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01IntCreditReversal(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01IntCreditReversal(receiveddate);
//		//return new String[]{"0, 0.00, 0.00"};
//	}
	
	@RequestMapping(value = "/getR01DomRefund/{filedate}", method = RequestMethod.GET)
	public String[] getR01DomRefund(@PathVariable("filedate") String filedate)
	{		
		return ccSetRURepo.getR01DomRefund(filedate);
	}
	
//	@RequestMapping(value = "/getR01DomCardPayment/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01DomCardPayment(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01DomCardPayment(receiveddate);
//	}
//	
//	@RequestMapping(value = "/getR01DomPurchaseReversal/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01DomPurchaseReversal(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01DomPurchaseReversal(receiveddate);
//		//return new String[]{"0, 0.00, 0.00"};
//	}
//	
//	@RequestMapping(value = "/getR01DomATMCashReversal/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01DomATMCashReversal(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01DomATMCashReversal(receiveddate);
//		//return new String[]{"0, 0.00, 0.00"};
//	}
	
	@RequestMapping(value = "/getR01IntRefund/{filedate}", method = RequestMethod.GET)
	public String[] getR01IntRefund(@PathVariable("filedate") String filedate)
	{		
		return ccSetRURepo.getR01IntRefund(filedate);
	}
	
//	@RequestMapping(value = "/getR01IntCardPayment/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01IntCardPayment(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01IntCardPayment(receiveddate);
//	}
//	
//	@RequestMapping(value = "/getR01IntPurchaseReversal/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01IntPurchaseReversal(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01IntPurchaseReversal(receiveddate);
//		//return new String[]{"0, 0.00, 0.00"};
//	}
//	
//	@RequestMapping(value = "/getR01IntATMCashReversal/{receiveddate}", method = RequestMethod.GET)
//	public String[] getR01IntATMCashReversal(@PathVariable("receiveddate") String receiveddate)
//	{		
//		return ccSetRURepo.getR01IntATMCashReversal(receiveddate);
//		//return new String[]{"0, 0.00, 0.00"};
//	}
	
	@RequestMapping(value = "/getR01DisputeChargebackDomesticDebit/{filedate}", method = RequestMethod.GET)
	public String[] getR01DisputeChargebackDomesticDebit(@PathVariable("filedate") String filedate)
	{		
		return ccSetRURepo.getR01DisputeChargebackDomesticDebit(filedate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getR01DisputeChargebackInternationalDebit/{filedate}", method = RequestMethod.GET)
	public String[] getR01DisputeChargebackInternationalDebit(@PathVariable("filedate") String filedate)
	{		
		return ccSetRURepo.getR01DisputeChargebackInternationalDebit(filedate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getR01DisputeChargebackDomesticCredit/{filedate}", method = RequestMethod.GET)
	public String[] getR01DisputeChargebackDomesticCredit(@PathVariable("filedate") String filedate)
	{		
		return ccSetRURepo.getR01DisputeChargebackDomesticCredit(filedate);
		//return new String[]{"0, 0.00, 0.00"};
	}
	
	@RequestMapping(value = "/getR01DisputeChargebackInternationalCredit/{filedate}", method = RequestMethod.GET)
	public String[] getR01DisputeChargebackInternationalCredit(@PathVariable("filedate") String filedate)
	{		
		return ccSetRURepo.getR01DisputeChargebackInternationalCredit(filedate);
		//return new String[]{"0, 0.00, 0.00"};
	}
}
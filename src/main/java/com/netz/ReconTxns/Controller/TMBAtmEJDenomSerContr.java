package com.netz.ReconTxns.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.netz.ReconTxns.Repository.TMBAtmEJDenomRepo;

@RestController
@RequestMapping(value={"/TMBATM_EJ"})
public class TMBAtmEJDenomSerContr 
{
    @Autowired
    private TMBAtmEJDenomRepo AtmDenomRepo;
    
    @RequestMapping(value={"/ATMCashDenomDetailAll/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashdetailAll(@PathVariable ("recvDate") String recvDate)
    {
		        return AtmDenomRepo.getATMCashdetailAll(recvDate);
    }
    
    @RequestMapping(value={"/ATMCashDenomDetailAllAtmW/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashdetailAllAtmW(@PathVariable ("recvDate") String recvDate)
    {
		        return AtmDenomRepo.getATMCashdetailAllAtmW(recvDate);
    }
    @RequestMapping(value={"/ATMCashDenomDetailAllAtmD/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashdetailAllAtmD(@PathVariable ("recvDate") String recvDate)
    {
		        return AtmDenomRepo.getATMCashdetailAllAtmD(recvDate);
    }
    
    @RequestMapping(value={"/ATMCashDenomDetailAlltxn/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashdetailAlltxn(@PathVariable ("recvDate") String recvDate,@PathVariable("atmid") String atmid)
    {
		        return AtmDenomRepo.getATMCashdetailAlltxn(recvDate,atmid);
    }   
    @RequestMapping(value={"/ATMCashDenomDetailListW/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashdetailListW(@PathVariable ("recvDate") String recvDate,@PathVariable("atmid") String atmid)
    {
		        return AtmDenomRepo.getATMCashdetailListW(recvDate,atmid);
    }
    @RequestMapping(value={"/ATMCashDenomDetailListD/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashdetailListD(@PathVariable ("recvDate") String recvDate,@PathVariable("atmid") String atmid)
    {
		        return AtmDenomRepo.getATMCashdetailListD(recvDate,atmid);
    }   
    
    @RequestMapping(value={"/ATMCashDenomDetailAll500/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAll500(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAll500(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAll500G/{recvDate}/{cas2}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAll500G(@PathVariable("recvDate") String recvDate, @PathVariable("cas2") String cas2) {
        return AtmDenomRepo.getATMCashdetailAll500G(recvDate, cas2);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAll200/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAll200(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAll200(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAll200G/{recvDate}/{cas3}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAll200G(@PathVariable("recvDate") String recvDate, @PathVariable("cas3") String cas3) {
        return AtmDenomRepo.getATMCashdetailAll200G(recvDate, cas3);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAll100/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAlatmDenomRepol100(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAll100(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAll100G/{recvDate}/{cas4}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAll100G(@PathVariable("recvDate") String recvDate, @PathVariable("cas4") String cas4) {
        return AtmDenomRepo.getATMCashdetailAll100G(recvDate, cas4);
    }
    
    @RequestMapping(value={"/ATMCashDenomDetailAllAtmW500/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmW500(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAllAtmW500(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmW500G/{recvDate}/{cas2}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmW500G(@PathVariable("recvDate") String recvDate, @PathVariable("cas2") String cas2) {
        return AtmDenomRepo.getATMCashdetailAllAtmW500G(recvDate, cas2);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmW200/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmW200(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAllAtmW200(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmW200G/{recvDate}/{cas3}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmW200G(@PathVariable("recvDate") String recvDate, @PathVariable("cas3") String cas3) {
        return AtmDenomRepo.getATMCashdetailAllAtmW200G(recvDate, cas3);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmW100/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmW100(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAllAtmW100(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmW100G/{recvDate}/{cas4}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmW100G(@PathVariable("recvDate") String recvDate, @PathVariable("cas4") String cas4) {
        return AtmDenomRepo.getATMCashdetailAllAtmW100G(recvDate, cas4);
    }
    
    @RequestMapping(value={"/ATMCashDenomDetailAllAtmD500/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmD500(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAllAtmD500(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmD500G/{recvDate}/{cas2}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmD500G(@PathVariable("recvDate") String recvDate, @PathVariable("cas2") String cas2) {
        return AtmDenomRepo.getATMCashdetailAllAtmD500G(recvDate, cas2);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmD200/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmD200(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAllAtmD200(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmD200G/{recvDate}/{cas3}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmD200G(@PathVariable("recvDate") String recvDate, @PathVariable("cas3") String cas3) {
        return AtmDenomRepo.getATMCashdetailAllAtmD200G(recvDate, cas3);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmD100/{recvDate}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmD100(@PathVariable("recvDate") String recvDate) {
        return AtmDenomRepo.getATMCashdetailAllAtmD100(recvDate);
    }

    @RequestMapping(value={"/ATMCashDenomDetailAllAtmD100G/{recvDate}/{cas4}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailAllAtmD100G(@PathVariable("recvDate") String recvDate, @PathVariable("cas4") String cas4) {
        return AtmDenomRepo.getATMCashdetailAllAtmD100G(recvDate, cas4);
    }
    
    @RequestMapping(value={"/ATMCashDenomDetailListW500/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListW500(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailListW500(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListW500G/{recvDate}/{atmid}/{cas2}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListW500G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas2") String cas2) {
        return AtmDenomRepo.getATMCashdetailListW500G(recvDate, atmid, cas2);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListW200/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListW200(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailListW200(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListW200G/{recvDate}/{atmid}/{cas3}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListW200G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas3") String cas3) {
        return AtmDenomRepo.getATMCashdetailListW200G(recvDate, atmid, cas3);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListW100/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListW100(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailListW100(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListW100G/{recvDate}/{atmid}/{cas4}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListW100G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas4") String cas4) {
        return AtmDenomRepo.getATMCashdetailListW100G(recvDate, atmid, cas4);
    }
    
    @RequestMapping(value={"/ATMCashDenomDetailListD500/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListD500(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailListD500(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListD500G/{recvDate}/{atmid}/{cas2}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListD500G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas2") String cas2) {
        return AtmDenomRepo.getATMCashdetailListD500G(recvDate, atmid, cas2);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListD200/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListD200(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailListD200(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListD200G/{recvDate}/{atmid}/{cas3}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListD200G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas3") String cas3) {
        return AtmDenomRepo.getATMCashdetailListD200G(recvDate, atmid, cas3);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListD100/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListD100(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailListD100(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListD100G/{recvDate}/{atmid}/{cas4}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListD100G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas4") String cas4) {
        return AtmDenomRepo.getATMCashdetailListD100G(recvDate, atmid, cas4);
                
    }
    
    @RequestMapping(value={"/ATMCashDenomDetailListAllTxn500/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListAllTxn500(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailAlltxn500(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListAllTxn500G/{recvDate}/{atmid}/{cas2}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListAllTxn500G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas2") String cas2) {
        return AtmDenomRepo.getATMCashdetailAlltxn500G(recvDate, atmid, cas2);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListAllTxn200/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListAllTxn200(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailAlltxn200(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListAllTxn200G/{recvDate}/{atmid}/{cas3}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListAllTxn200G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas3") String cas3) {
        return AtmDenomRepo.getATMCashdetailAlltxn200G(recvDate, atmid, cas3);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListAllTxn100/{recvDate}/{atmid}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListAllTxn100(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid) {
        return AtmDenomRepo.getATMCashdetailAlltxn100(recvDate, atmid);
    }

    @RequestMapping(value={"/ATMCashDenomDetailListAllTxn100G/{recvDate}/{atmid}/{cas4}"}, method={RequestMethod.GET}, headers={"Accept=application/json"})
    public List<Object[]> getATMCashDetailListAllTxn100G(@PathVariable("recvDate") String recvDate, @PathVariable("atmid") String atmid, @PathVariable("cas4") String cas4) {
        return AtmDenomRepo.getATMCashdetailAlltxn100G(recvDate, atmid, cas4);
    }
}
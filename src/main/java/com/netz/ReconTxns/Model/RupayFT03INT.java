package com.netz.ReconTxns.Model;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class RupayFT03INT 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int sno;
	private String byWhom="NA";
	private String filename="NA";
	private String filedate="NA";
	private String fileType="NA";
	private String msgSys="NA";
	private String remarks="NA";
	private String iOrA="NA";
	private String mti="NA";
	private String funCd="NA";
	private String recNum="NA";
	private String dtTmLcTxn="NA";
	private String pan="NA";
	private String ard="NA";
	private String rrn="NA";
	private String acqInstCd="NA";
	private String apprvlCd="NA";
	private String crdAcptTrmId="NA";
	private String amtTxn="000000000000000";
	private String ccyCdTxn="NA";
	private String amtAdd="000000000000000";
	private String replAmt="000000000000000";
	private String txnOrgInstCd="NA";
	private String uid="NA";
	private String crdHldrITPan="NA";
	private String crdAcpAddAdrs="NA";
	private String crdAcpZipCd="NA";
	private String merTelNum="NA";
	private String contNum="NA";
	private String dtTmTrns="NA";
	private String procCd="NA";
	private String posEntMode="NA";
	private String posCondCd="NA";
	private String posDataCd="NA";
	private String crdSeqNo="NA";
	private String crdAcpBussCd="NA";
	private String actnCd="NA";
	private String crdAcpIDCd="NA";
	private String prodCd="NA";
	private String txnDesInstCd="NA";
	private String recrPymtCd="NA";
	private String stipFlg="NA";
	private String loytPts="NA";
	private String arqcAuthID="NA";
	private String advRsnCd="NA";
	private String ics1RsltCd="NA";
	private String icsCPS="NA";
	private String icsTxnId="NA";
	private String servCd="NA";
	private String adRespData="NA";
	private String cvd2MtchRsltCd="NA";
	private String cvdMtchRsltCd="NA";
	private String ecIInd="NA";
	private String imgCd="NA";
	private String perPhr="NA";
	private String ics2RsltCd="NA";
	private String txnId="NA";
	private String orgData="NA";
	private String acIdnt="NA";
	private String fwdInstCd="NA";
	private String crsBrdFlg="NA";
	private String frdScor="NA";
	private String nwid="NA";
	private String nwData="NA";
	private String authAmt="NA";
	private String authCcyCd="NA";
	private String authOrgAmt="NA";
	private String authSetAmt="NA";
	private String authSetCcyCd="NA";
	private String authSetConvRt="NA";
	private String authBilAmt="NA";
	private String authBilCcyCd="NA";
	private String authBilConvRt="NA";
	private String crdAcpNm="NA";
	private String crdAcpLoc="NA";
	private String crdAcpCity="NA";
	private String crdAcpStNm="NA";
	private String crdAcpCtryCd="NA";
	private String msgRsnCd="NA";
	private String intrnTrackNum="NA";
	private String memMsgTxt="NA";
	private String docInd="NA";
	private String fulParInd="NA";
	private String caseNum="NA";
	private String unFlNm="NA";
	private String dtSet="NA";
	private String setDCInd="NA";
	private String amtSet="NA";
	private String ccyCdSet="NA";
	private String convRtSet="NA";
	private String amtBil="NA";
	private String convRtBil="NA";
	private String ccyCdBil="NA";
	private String ltPrsntInd="NA";
	private String rgcsRcvdDt="NA";
	private String orgSetDt="NA";
	private String vrdctFvrAgn="NA";
	private String prvtFld="NA";
	private String procSts="NA";
	private String rgcsRejRsnCd="NA";
	private String addData="NA";
	private String atd="NA";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getByWhom() {
		return byWhom;
	}
	public void setByWhom(String byWhom) {
		this.byWhom = byWhom;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFiledate() {
		return filedate;
	}
	public void setFiledate(String filedate) {
		this.filedate = filedate;
	}
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	public String getMsgSys() {
		return msgSys;
	}
	public void setMsgSys(String msgSys) {
		this.msgSys = msgSys;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getiOrA() {
		return iOrA;
	}
	public void setiOrA(String iOrA) {
		this.iOrA = iOrA;
	}
	public String getMti() {
		return mti;
	}
	public void setMti(String mti) {
		this.mti = mti;
	}
	public String getFunCd() {
		return funCd;
	}
	public void setFunCd(String funCd) {
		this.funCd = funCd;
	}
	public String getRecNum() {
		return recNum;
	}
	public void setRecNum(String recNum) {
		this.recNum = recNum;
	}
	public String getDtTmLcTxn() {
		return dtTmLcTxn;
	}
	public void setDtTmLcTxn(String dtTmLcTxn) {
		this.dtTmLcTxn = dtTmLcTxn;
	}
	public String getPan() {
		return pan;
	}
	public void setPan(String pan) {
		this.pan = pan;
	}
	public String getArd() {
		return ard;
	}
	public void setArd(String ard) {
		this.ard = ard;
	}
	public String getRrn() {
		return rrn;
	}
	public void setRrn(String rrn) {
		this.rrn = rrn;
	}
	public String getAcqInstCd() {
		return acqInstCd;
	}
	public void setAcqInstCd(String acqInstCd) {
		this.acqInstCd = acqInstCd;
	}
	public String getApprvlCd() {
		return apprvlCd;
	}
	public void setApprvlCd(String apprvlCd) {
		this.apprvlCd = apprvlCd;
	}
	public String getCrdAcptTrmId() {
		return crdAcptTrmId;
	}
	public void setCrdAcptTrmId(String crdAcptTrmId) {
		this.crdAcptTrmId = crdAcptTrmId;
	}
	public String getAmtTxn() {
		return amtTxn;
	}
	public void setAmtTxn(String amtTxn) {
		this.amtTxn = amtTxn;
	}
	public String getCcyCdTxn() {
		return ccyCdTxn;
	}
	public void setCcyCdTxn(String ccyCdTxn) {
		this.ccyCdTxn = ccyCdTxn;
	}
	public String getAmtAdd() {
		return amtAdd;
	}
	public void setAmtAdd(String amtAdd) {
		this.amtAdd = amtAdd;
	}
	public String getReplAmt() {
		return replAmt;
	}
	public void setReplAmt(String replAmt) {
		this.replAmt = replAmt;
	}
	public String getTxnOrgInstCd() {
		return txnOrgInstCd;
	}
	public void setTxnOrgInstCd(String txnOrgInstCd) {
		this.txnOrgInstCd = txnOrgInstCd;
	}
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getCrdHldrITPan() {
		return crdHldrITPan;
	}
	public void setCrdHldrITPan(String crdHldrITPan) {
		this.crdHldrITPan = crdHldrITPan;
	}
	public String getCrdAcpAddAdrs() {
		return crdAcpAddAdrs;
	}
	public void setCrdAcpAddAdrs(String crdAcpAddAdrs) {
		this.crdAcpAddAdrs = crdAcpAddAdrs;
	}
	public String getCrdAcpZipCd() {
		return crdAcpZipCd;
	}
	public void setCrdAcpZipCd(String crdAcpZipCd) {
		this.crdAcpZipCd = crdAcpZipCd;
	}
	public String getMerTelNum() {
		return merTelNum;
	}
	public void setMerTelNum(String merTelNum) {
		this.merTelNum = merTelNum;
	}
	public String getContNum() {
		return contNum;
	}
	public void setContNum(String contNum) {
		this.contNum = contNum;
	}
	public String getDtTmTrns() {
		return dtTmTrns;
	}
	public void setDtTmTrns(String dtTmTrns) {
		this.dtTmTrns = dtTmTrns;
	}
	public String getProcCd() {
		return procCd;
	}
	public void setProcCd(String procCd) {
		this.procCd = procCd;
	}
	public String getPosEntMode() {
		return posEntMode;
	}
	public void setPosEntMode(String posEntMode) {
		this.posEntMode = posEntMode;
	}
	public String getPosCondCd() {
		return posCondCd;
	}
	public void setPosCondCd(String posCondCd) {
		this.posCondCd = posCondCd;
	}
	public String getPosDataCd() {
		return posDataCd;
	}
	public void setPosDataCd(String posDataCd) {
		this.posDataCd = posDataCd;
	}
	public String getCrdSeqNo() {
		return crdSeqNo;
	}
	public void setCrdSeqNo(String crdSeqNo) {
		this.crdSeqNo = crdSeqNo;
	}
	public String getCrdAcpBussCd() {
		return crdAcpBussCd;
	}
	public void setCrdAcpBussCd(String crdAcpBussCd) {
		this.crdAcpBussCd = crdAcpBussCd;
	}
	public String getActnCd() {
		return actnCd;
	}
	public void setActnCd(String actnCd) {
		this.actnCd = actnCd;
	}
	public String getCrdAcpIDCd() {
		return crdAcpIDCd;
	}
	public void setCrdAcpIDCd(String crdAcpIDCd) {
		this.crdAcpIDCd = crdAcpIDCd;
	}
	public String getProdCd() {
		return prodCd;
	}
	public void setProdCd(String prodCd) {
		this.prodCd = prodCd;
	}
	public String getTxnDesInstCd() {
		return txnDesInstCd;
	}
	public void setTxnDesInstCd(String txnDesInstCd) {
		this.txnDesInstCd = txnDesInstCd;
	}
	public String getRecrPymtCd() {
		return recrPymtCd;
	}
	public void setRecrPymtCd(String recrPymtCd) {
		this.recrPymtCd = recrPymtCd;
	}
	public String getStipFlg() {
		return stipFlg;
	}
	public void setStipFlg(String stipFlg) {
		this.stipFlg = stipFlg;
	}
	public String getLoytPts() {
		return loytPts;
	}
	public void setLoytPts(String loytPts) {
		this.loytPts = loytPts;
	}
	public String getArqcAuthID() {
		return arqcAuthID;
	}
	public void setArqcAuthID(String arqcAuthID) {
		this.arqcAuthID = arqcAuthID;
	}
	public String getAdvRsnCd() {
		return advRsnCd;
	}
	public void setAdvRsnCd(String advRsnCd) {
		this.advRsnCd = advRsnCd;
	}
	public String getIcs1RsltCd() {
		return ics1RsltCd;
	}
	public void setIcs1RsltCd(String ics1RsltCd) {
		this.ics1RsltCd = ics1RsltCd;
	}
	public String getIcsCPS() {
		return icsCPS;
	}
	public void setIcsCPS(String icsCPS) {
		this.icsCPS = icsCPS;
	}
	public String getIcsTxnId() {
		return icsTxnId;
	}
	public void setIcsTxnId(String icsTxnId) {
		this.icsTxnId = icsTxnId;
	}
	public String getServCd() {
		return servCd;
	}
	public void setServCd(String servCd) {
		this.servCd = servCd;
	}
	public String getAdRespData() {
		return adRespData;
	}
	public void setAdRespData(String adRespData) {
		this.adRespData = adRespData;
	}
	public String getCvd2MtchRsltCd() {
		return cvd2MtchRsltCd;
	}
	public void setCvd2MtchRsltCd(String cvd2MtchRsltCd) {
		this.cvd2MtchRsltCd = cvd2MtchRsltCd;
	}
	public String getCvdMtchRsltCd() {
		return cvdMtchRsltCd;
	}
	public void setCvdMtchRsltCd(String cvdMtchRsltCd) {
		this.cvdMtchRsltCd = cvdMtchRsltCd;
	}
	public String getEcIInd() {
		return ecIInd;
	}
	public void setEcIInd(String ecIInd) {
		this.ecIInd = ecIInd;
	}
	public String getImgCd() {
		return imgCd;
	}
	public void setImgCd(String imgCd) {
		this.imgCd = imgCd;
	}
	public String getPerPhr() {
		return perPhr;
	}
	public void setPerPhr(String perPhr) {
		this.perPhr = perPhr;
	}
	public String getIcs2RsltCd() {
		return ics2RsltCd;
	}
	public void setIcs2RsltCd(String ics2RsltCd) {
		this.ics2RsltCd = ics2RsltCd;
	}
	public String getTxnId() {
		return txnId;
	}
	public void setTxnId(String txnId) {
		this.txnId = txnId;
	}
	public String getOrgData() {
		return orgData;
	}
	public void setOrgData(String orgData) {
		this.orgData = orgData;
	}
	public String getAcIdnt() {
		return acIdnt;
	}
	public void setAcIdnt(String acIdnt) {
		this.acIdnt = acIdnt;
	}
	public String getFwdInstCd() {
		return fwdInstCd;
	}
	public void setFwdInstCd(String fwdInstCd) {
		this.fwdInstCd = fwdInstCd;
	}
	public String getCrsBrdFlg() {
		return crsBrdFlg;
	}
	public void setCrsBrdFlg(String crsBrdFlg) {
		this.crsBrdFlg = crsBrdFlg;
	}
	public String getFrdScor() {
		return frdScor;
	}
	public void setFrdScor(String frdScor) {
		this.frdScor = frdScor;
	}
	public String getNwid() {
		return nwid;
	}
	public void setNwid(String nwid) {
		this.nwid = nwid;
	}
	public String getNwData() {
		return nwData;
	}
	public void setNwData(String nwData) {
		this.nwData = nwData;
	}
	public String getAuthAmt() {
		return authAmt;
	}
	public void setAuthAmt(String authAmt) {
		this.authAmt = authAmt;
	}
	public String getAuthCcyCd() {
		return authCcyCd;
	}
	public void setAuthCcyCd(String authCcyCd) {
		this.authCcyCd = authCcyCd;
	}
	public String getAuthOrgAmt() {
		return authOrgAmt;
	}
	public void setAuthOrgAmt(String authOrgAmt) {
		this.authOrgAmt = authOrgAmt;
	}
	public String getAuthSetAmt() {
		return authSetAmt;
	}
	public void setAuthSetAmt(String authSetAmt) {
		this.authSetAmt = authSetAmt;
	}
	public String getAuthSetCcyCd() {
		return authSetCcyCd;
	}
	public void setAuthSetCcyCd(String authSetCcyCd) {
		this.authSetCcyCd = authSetCcyCd;
	}
	public String getAuthSetConvRt() {
		return authSetConvRt;
	}
	public void setAuthSetConvRt(String authSetConvRt) {
		this.authSetConvRt = authSetConvRt;
	}
	public String getAuthBilAmt() {
		return authBilAmt;
	}
	public void setAuthBilAmt(String authBilAmt) {
		this.authBilAmt = authBilAmt;
	}
	public String getAuthBilCcyCd() {
		return authBilCcyCd;
	}
	public void setAuthBilCcyCd(String authBilCcyCd) {
		this.authBilCcyCd = authBilCcyCd;
	}
	public String getAuthBilConvRt() {
		return authBilConvRt;
	}
	public void setAuthBilConvRt(String authBilConvRt) {
		this.authBilConvRt = authBilConvRt;
	}
	public String getCrdAcpNm() {
		return crdAcpNm;
	}
	public void setCrdAcpNm(String crdAcpNm) {
		this.crdAcpNm = crdAcpNm;
	}
	public String getCrdAcpLoc() {
		return crdAcpLoc;
	}
	public void setCrdAcpLoc(String crdAcpLoc) {
		this.crdAcpLoc = crdAcpLoc;
	}
	public String getCrdAcpCity() {
		return crdAcpCity;
	}
	public void setCrdAcpCity(String crdAcpCity) {
		this.crdAcpCity = crdAcpCity;
	}
	public String getCrdAcpStNm() {
		return crdAcpStNm;
	}
	public void setCrdAcpStNm(String crdAcpStNm) {
		this.crdAcpStNm = crdAcpStNm;
	}
	public String getCrdAcpCtryCd() {
		return crdAcpCtryCd;
	}
	public void setCrdAcpCtryCd(String crdAcpCtryCd) {
		this.crdAcpCtryCd = crdAcpCtryCd;
	}
	public String getMsgRsnCd() {
		return msgRsnCd;
	}
	public void setMsgRsnCd(String msgRsnCd) {
		this.msgRsnCd = msgRsnCd;
	}
	public String getIntrnTrackNum() {
		return intrnTrackNum;
	}
	public void setIntrnTrackNum(String intrnTrackNum) {
		this.intrnTrackNum = intrnTrackNum;
	}
	public String getMemMsgTxt() {
		return memMsgTxt;
	}
	public void setMemMsgTxt(String memMsgTxt) {
		this.memMsgTxt = memMsgTxt;
	}
	public String getDocInd() {
		return docInd;
	}
	public void setDocInd(String docInd) {
		this.docInd = docInd;
	}
	public String getFulParInd() {
		return fulParInd;
	}
	public void setFulParInd(String fulParInd) {
		this.fulParInd = fulParInd;
	}
	public String getCaseNum() {
		return caseNum;
	}
	public void setCaseNum(String caseNum) {
		this.caseNum = caseNum;
	}
	public String getUnFlNm() {
		return unFlNm;
	}
	public void setUnFlNm(String unFlNm) {
		this.unFlNm = unFlNm;
	}
	public String getDtSet() {
		return dtSet;
	}
	public void setDtSet(String dtSet) {
		this.dtSet = dtSet;
	}
	public String getSetDCInd() {
		return setDCInd;
	}
	public void setSetDCInd(String setDCInd) {
		this.setDCInd = setDCInd;
	}
	public String getAmtSet() {
		return amtSet;
	}
	public void setAmtSet(String amtSet) {
		this.amtSet = amtSet;
	}
	public String getCcyCdSet() {
		return ccyCdSet;
	}
	public void setCcyCdSet(String ccyCdSet) {
		this.ccyCdSet = ccyCdSet;
	}
	public String getConvRtSet() {
		return convRtSet;
	}
	public void setConvRtSet(String convRtSet) {
		this.convRtSet = convRtSet;
	}
	public String getAmtBil() {
		return amtBil;
	}
	public void setAmtBil(String amtBil) {
		this.amtBil = amtBil;
	}
	public String getConvRtBil() {
		return convRtBil;
	}
	public void setConvRtBil(String convRtBil) {
		this.convRtBil = convRtBil;
	}
	public String getCcyCdBil() {
		return ccyCdBil;
	}
	public void setCcyCdBil(String ccyCdBil) {
		this.ccyCdBil = ccyCdBil;
	}
	public String getLtPrsntInd() {
		return ltPrsntInd;
	}
	public void setLtPrsntInd(String ltPrsntInd) {
		this.ltPrsntInd = ltPrsntInd;
	}
	public String getRgcsRcvdDt() {
		return rgcsRcvdDt;
	}
	public void setRgcsRcvdDt(String rgcsRcvdDt) {
		this.rgcsRcvdDt = rgcsRcvdDt;
	}
	public String getOrgSetDt() {
		return orgSetDt;
	}
	public void setOrgSetDt(String orgSetDt) {
		this.orgSetDt = orgSetDt;
	}
	public String getVrdctFvrAgn() {
		return vrdctFvrAgn;
	}
	public void setVrdctFvrAgn(String vrdctFvrAgn) {
		this.vrdctFvrAgn = vrdctFvrAgn;
	}
	public String getPrvtFld() {
		return prvtFld;
	}
	public void setPrvtFld(String prvtFld) {
		this.prvtFld = prvtFld;
	}
	public String getProcSts() {
		return procSts;
	}
	public void setProcSts(String procSts) {
		this.procSts = procSts;
	}
	public String getRgcsRejRsnCd() {
		return rgcsRejRsnCd;
	}
	public void setRgcsRejRsnCd(String rgcsRejRsnCd) {
		this.rgcsRejRsnCd = rgcsRejRsnCd;
	}
	public String getAddData() {
		return addData;
	}
	public void setAddData(String addData) {
		this.addData = addData;
	}
	public String getAtd() {
		return atd;
	}
	public void setAtd(String atd) {
		this.atd = atd;
	}
}
package com.netz.ReconTxns.Model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
@Entity
@Table(name="bbps")

public class BbpsWork {
     	@Id
		@GeneratedValue(strategy=GenerationType.SEQUENCE, generator = "id_Sequence")
		@SequenceGenerator(name = "id_Sequence", sequenceName = "ID_SEQ")
		private int sno;
		private String ouid="NA";
		private String msgid="NA";
		private String refid="NA";
		private String origrefid="NA";
		private String mti="NA";
		private String txnreferenceid="NA";
		private String txntype="NA";
		private String originaltxndate="NA";
		private String customerouid="NA";
		private String billerouid="NA";
		private String responsecode="NA";
		private String txncurrencycode="NA";
		private String txnamount="000000000000000";
		private String custconfee="NA";
		private String billerfee="0";
		private String billerouswfee="0";
		private String penaltyfee="0";
		private String clearingtimestamp="NA";
		private String paymentchannel="NA";
		private String paymentmode="NA";
		private String billeroucountmonth="NA";
		private String billerid="NA";
		private String billercategory="NA";
		private String splitpay="NA";
		private String reversal="NA";
		private String decline="NA";
		private String casprocessed="NA";
		private String settlementcycleid="NA";
		private String custconfeecgst="NA";
		private String custconfeeigst="NA";
		private String custconfeesutgst="NA";
		private String billerfeecgst="NA";
		private String billerfeeigst="NA";
		private String billerfeesutgst="NA";
		private String billerouswfeecgst="NA";
		private String billerouswfeeigst="NA";
		private String billerouswfeesutgst="NA";
		private String penaltyfeecgst="NA";
		private String penaltyfeeigst="NA";
		private String penaltyfeesutgst="NA";
		private String offuspay="NA";
		private String txnremarks="NA";
		private String compliancecode="NA";
		private String servfee="NA";
		private String servfeedesc="NA";
		private String servfeecgst="NA";
		private String servfeeigst="NA";
		private String servfeesutgst="NA";
		private String rrn="NA";
		private String originalrevcode="NA";
		private String txnkey1="NA";
		private String txnkey2="NA";
		private String txnkey3="NA";
		private String defaultcurr="356";
		private String iora="NA";
		private String instid="NA";
		private String entityid="NA";
		private String originicid="NA";
		private String desticid="NA";
		private String extractedfrom="NA";
		private String receivedfrm="NA";
		private String forwardto="NA";
		private String matchstatus="UNMATCH";
		private String revstatus="NA";
		private String dupstatus="NA";
		private String oreconstatus="0";
		private int    oupdcount=0;
		private String oparammatch="NA";
		private String oreconday="NA";
		private String dreconstatus="0";
		private int    dupdcount = 0;
		private String dparammatch="NA";
		private String dreconday="NA";
		private String reconstage="NA";
		private String recondate="NA";
		private String txndate="NA";
		private String receiveddate="NA";
		private String bywhom="NA";
		private String createdtime="NA";
		private String remarks="NA";
		private String correction="NA";
		private String reviseddate="NA";
		private String forcematchstatus="NA";
		private String fmdoneby="NA";
		private String fmdate="NA";
		private String fmkey="NA";
		private String fmremarks="NA";
		private String fmchkdoneby="NA";
		private String fmchkdate="NA";
		private String fmchkkey="NA";
		private String fmchkremarks="NA";
		private String dum1="NA";
		private String dum2="NA";
		private String dum3="NA";
		private String dum4="NA";
		private String dum5="NA";
		private String cord="NA";
		private String txnamountcr="000000000000000";
		private String txnamountdr="000000000000000";
		private String swtxntype="NA";
		private String channel="NA";
		private String txncycle="NA";
		private String cycledate="NA";
		
		
		public int getSno() {
			return sno;
		}
		public void setSno(int sno) {
			this.sno = sno;
		}
		public String getOuid() {
			return ouid;
		}
		public void setOuid(String ouid) {
			this.ouid = ouid;
		}
		public String getMsgid() {
			return msgid;
		}
		public void setMsgid(String msgid) {
			this.msgid = msgid;
		}
		public String getRefid() {
			return refid;
		}
		public void setRefid(String refid) {
			this.refid = refid;
		}
		public String getOrigrefid() {
			return origrefid;
		}
		public void setOrigrefid(String origrefid) {
			this.origrefid = origrefid;
		}
		public String getMti() {
			return mti;
		}
		public void setMti(String mti) {
			this.mti = mti;
		}
		public String getTxnreferenceid() {
			return txnreferenceid;
		}
		public void setTxnreferenceid(String txnreferenceid) {
			this.txnreferenceid = txnreferenceid;
		}
		public String getTxntype() {
			return txntype;
		}
		public void setTxntype(String txntype) {
			this.txntype = txntype;
		}
		public String getOriginaltxndate() {
			return originaltxndate;
		}
		public void setOriginaltxndate(String originaltxndate) {
			this.originaltxndate = originaltxndate;
		}
		public String getCustomerouid() {
			return customerouid;
		}
		public void setCustomerouid(String customerouid) {
			this.customerouid = customerouid;
		}
		public String getBillerouid() {
			return billerouid;
		}
		public void setBillerouid(String billerouid) {
			this.billerouid = billerouid;
		}
		public String getResponsecode() {
			return responsecode;
		}
		public void setResponsecode(String responsecode) {
			this.responsecode = responsecode;
		}
		public String getTxncurrencycode() {
			return txncurrencycode;
		}
		public void setTxncurrencycode(String txncurrencycode) {
			this.txncurrencycode = txncurrencycode;
		}
		public String getTxnamount() {
			return txnamount;
		}
		public void setTxnamount(String txnamount) {
			this.txnamount = txnamount;
		}
		public String getCustconfee() {
			return custconfee;
		}
		public void setCustconfee(String custconfee) {
			this.custconfee = custconfee;
		}
		public String getBillerfee() {
			return billerfee;
		}
		public void setBillerfee(String billerfee) {
			this.billerfee = billerfee;
		}
		public String getBillerouswfee() {
			return billerouswfee;
		}
		public void setBillerouswfee(String billerouswfee) {
			this.billerouswfee = billerouswfee;
		}
		public String getPenaltyfee() {
			return penaltyfee;
		}
		public void setPenaltyfee(String penaltyfee) {
			this.penaltyfee = penaltyfee;
		}
		public String getClearingtimestamp() {
			return clearingtimestamp;
		}
		public void setClearingtimestamp(String clearingtimestamp) {
			this.clearingtimestamp = clearingtimestamp;
		}
		public String getPaymentchannel() {
			return paymentchannel;
		}
		public void setPaymentchannel(String paymentchannel) {
			this.paymentchannel = paymentchannel;
		}
		public String getPaymentmode() {
			return paymentmode;
		}
		public void setPaymentmode(String paymentmode) {
			this.paymentmode = paymentmode;
		}
		public String getBilleroucountmonth() {
			return billeroucountmonth;
		}
		public void setBilleroucountmonth(String billeroucountmonth) {
			this.billeroucountmonth = billeroucountmonth;
		}
		public String getBillerid() {
			return billerid;
		}
		public void setBillerid(String billerid) {
			this.billerid = billerid;
		}
		public String getBillercategory() {
			return billercategory;
		}
		public void setBillercategory(String billercategory) {
			this.billercategory = billercategory;
		}
		public String getSplitpay() {
			return splitpay;
		}
		public void setSplitpay(String splitpay) {
			this.splitpay = splitpay;
		}
		public String getReversal() {
			return reversal;
		}
		public void setReversal(String reversal) {
			this.reversal = reversal;
		}
		public String getDecline() {
			return decline;
		}
		public void setDecline(String decline) {
			this.decline = decline;
		}
		public String getCasprocessed() {
			return casprocessed;
		}
		public void setCasprocessed(String casprocessed) {
			this.casprocessed = casprocessed;
		}
		public String getSettlementcycleid() {
			return settlementcycleid;
		}
		public void setSettlementcycleid(String settlementcycleid) {
			this.settlementcycleid = settlementcycleid;
		}
		public String getCustconfeecgst() {
			return custconfeecgst;
		}
		public void setCustconfeecgst(String custconfeecgst) {
			this.custconfeecgst = custconfeecgst;
		}
		public String getCustconfeeigst() {
			return custconfeeigst;
		}
		public void setCustconfeeigst(String custconfeeigst) {
			this.custconfeeigst = custconfeeigst;
		}
		public String getCustconfeesutgst() {
			return custconfeesutgst;
		}
		public void setCustconfeesutgst(String custconfeesutgst) {
			this.custconfeesutgst = custconfeesutgst;
		}
		public String getBillerfeecgst() {
			return billerfeecgst;
		}
		public void setBillerfeecgst(String billerfeecgst) {
			this.billerfeecgst = billerfeecgst;
		}
		public String getBillerfeeigst() {
			return billerfeeigst;
		}
		public void setBillerfeeigst(String billerfeeigst) {
			this.billerfeeigst = billerfeeigst;
		}
		public String getBillerfeesutgst() {
			return billerfeesutgst;
		}
		public void setBillerfeesutgst(String billerfeesutgst) {
			this.billerfeesutgst = billerfeesutgst;
		}
		public String getBillerouswfeecgst() {
			return billerouswfeecgst;
		}
		public void setBillerouswfeecgst(String billerouswfeecgst) {
			this.billerouswfeecgst = billerouswfeecgst;
		}
		public String getBillerouswfeeigst() {
			return billerouswfeeigst;
		}
		public void setBillerouswfeeigst(String billerouswfeeigst) {
			this.billerouswfeeigst = billerouswfeeigst;
		}
		public String getBillerouswfeesutgst() {
			return billerouswfeesutgst;
		}
		public void setBillerouswfeesutgst(String billerouswfeesutgst) {
			this.billerouswfeesutgst = billerouswfeesutgst;
		}
		public String getPenaltyfeecgst() {
			return penaltyfeecgst;
		}
		public void setPenaltyfeecgst(String penaltyfeecgst) {
			this.penaltyfeecgst = penaltyfeecgst;
		}
		public String getPenaltyfeeigst() {
			return penaltyfeeigst;
		}
		public void setPenaltyfeeigst(String penaltyfeeigst) {
			this.penaltyfeeigst = penaltyfeeigst;
		}
		public String getPenaltyfeesutgst() {
			return penaltyfeesutgst;
		}
		public void setPenaltyfeesutgst(String penaltyfeesutgst) {
			this.penaltyfeesutgst = penaltyfeesutgst;
		}
		public String getOffuspay() {
			return offuspay;
		}
		public void setOffuspay(String offuspay) {
			this.offuspay = offuspay;
		}
		public String getTxnremarks() {
			return txnremarks;
		}
		public void setTxnremarks(String txnremarks) {
			this.txnremarks = txnremarks;
		}
		public String getCompliancecode() {
			return compliancecode;
		}
		public void setCompliancecode(String compliancecode) {
			this.compliancecode = compliancecode;
		}
		public String getServfee() {
			return servfee;
		}
		public void setServfee(String servfee) {
			this.servfee = servfee;
		}
		public String getServfeedesc() {
			return servfeedesc;
		}
		public void setServfeedesc(String servfeedesc) {
			this.servfeedesc = servfeedesc;
		}
		public String getServfeecgst() {
			return servfeecgst;
		}
		public void setServfeecgst(String servfeecgst) {
			this.servfeecgst = servfeecgst;
		}
		public String getServfeeigst() {
			return servfeeigst;
		}
		public void setServfeeigst(String servfeeigst) {
			this.servfeeigst = servfeeigst;
		}
		public String getServfeesutgst() {
			return servfeesutgst;
		}
		public void setServfeesutgst(String servfeesutgst) {
			this.servfeesutgst = servfeesutgst;
		}
		public String getRrn() {
			return rrn;
		}
		public void setRrn(String rrn) {
			this.rrn = rrn;
		}
		public String getOriginalrevcode() {
			return originalrevcode;
		}
		public void setOriginalrevcode(String originalrevcode) {
			this.originalrevcode = originalrevcode;
		}
		public String getTxnkey1() {
			return txnkey1;
		}
		public void setTxnkey1(String txnkey1) {
			this.txnkey1 = txnkey1;
		}
		public String getTxnkey2() {
			return txnkey2;
		}
		public void setTxnkey2(String txnkey2) {
			this.txnkey2 = txnkey2;
		}
		public String getTxnkey3() {
			return txnkey3;
		}
		public void setTxnkey3(String txnkey3) {
			this.txnkey3 = txnkey3;
		}
		public String getDefaultcurr() {
			return defaultcurr;
		}
		public void setDefaultcurr(String defaultcurr) {
			this.defaultcurr = defaultcurr;
		}
		public String getIora() {
			return iora;
		}
		public void setIora(String iora) {
			this.iora = iora;
		}
		public String getInstid() {
			return instid;
		}
		public void setInstid(String instid) {
			this.instid = instid;
		}
		public String getEntityid() {
			return entityid;
		}
		public void setEntityid(String entityid) {
			this.entityid = entityid;
		}
		public String getOriginicid() {
			return originicid;
		}
		public void setOriginicid(String originicid) {
			this.originicid = originicid;
		}
		public String getDesticid() {
			return desticid;
		}
		public void setDesticid(String desticid) {
			this.desticid = desticid;
		}
		public String getExtractedfrom() {
			return extractedfrom;
		}
		public void setExtractedfrom(String extractedfrom) {
			this.extractedfrom = extractedfrom;
		}
		public String getReceivedfrm() {
			return receivedfrm;
		}
		public void setReceivedfrm(String receivedfrm) {
			this.receivedfrm = receivedfrm;
		}
		public String getForwardto() {
			return forwardto;
		}
		public void setForwardto(String forwardto) {
			this.forwardto = forwardto;
		}
		public String getMatchstatus() {
			return matchstatus;
		}
		public void setMatchstatus(String matchstatus) {
			this.matchstatus = matchstatus;
		}
		public String getRevstatus() {
			return revstatus;
		}
		public void setRevstatus(String revstatus) {
			this.revstatus = revstatus;
		}
		public String getDupstatus() {
			return dupstatus;
		}
		public void setDupstatus(String dupstatus) {
			this.dupstatus = dupstatus;
		}
		public String getOreconstatus() {
			return oreconstatus;
		}
		public void setOreconstatus(String oreconstatus) {
			this.oreconstatus = oreconstatus;
		}
		public int getOupdcount() {
			return oupdcount;
		}
		public void setOupdcount(int oupdcount) {
			this.oupdcount = oupdcount;
		}
		public String getOparammatch() {
			return oparammatch;
		}
		public void setOparammatch(String oparammatch) {
			this.oparammatch = oparammatch;
		}
		public String getOreconday() {
			return oreconday;
		}
		public void setOreconday(String oreconday) {
			this.oreconday = oreconday;
		}
		public String getDreconstatus() {
			return dreconstatus;
		}
		public void setDreconstatus(String dreconstatus) {
			this.dreconstatus = dreconstatus;
		}
		public int getDupdcount() {
			return dupdcount;
		}
		public void setDupdcount(int dupdcount) {
			this.dupdcount = dupdcount;
		}
		public String getDparammatch() {
			return dparammatch;
		}
		public void setDparammatch(String dparammatch) {
			this.dparammatch = dparammatch;
		}
		public String getDreconday() {
			return dreconday;
		}
		public void setDreconday(String dreconday) {
			this.dreconday = dreconday;
		}
		public String getReconstage() {
			return reconstage;
		}
		public void setReconstage(String reconstage) {
			this.reconstage = reconstage;
		}
		public String getRecondate() {
			return recondate;
		}
		public void setRecondate(String recondate) {
			this.recondate = recondate;
		}
		public String getTxndate() {
			return txndate;
		}
		public void setTxndate(String txndate) {
			this.txndate = txndate;
		}
		public String getReceiveddate() {
			return receiveddate;
		}
		public void setReceiveddate(String receiveddate) {
			this.receiveddate = receiveddate;
		}
		public String getBywhom() {
			return bywhom;
		}
		public void setBywhom(String bywhom) {
			this.bywhom = bywhom;
		}
		public String getCreatedtime() {
			return createdtime;
		}
		public void setCreatedtime(String createdtime) {
			this.createdtime = createdtime;
		}
		public String getRemarks() {
			return remarks;
		}
		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}
		public String getCorrection() {
			return correction;
		}
		public void setCorrection(String correction) {
			this.correction = correction;
		}
		public String getReviseddate() {
			return reviseddate;
		}
		public void setReviseddate(String reviseddate) {
			this.reviseddate = reviseddate;
		}
		public String getForcematchstatus() {
			return forcematchstatus;
		}
		public void setForcematchstatus(String forcematchstatus) {
			this.forcematchstatus = forcematchstatus;
		}
		public String getFmdoneby() {
			return fmdoneby;
		}
		public void setFmdoneby(String fmdoneby) {
			this.fmdoneby = fmdoneby;
		}
		public String getFmdate() {
			return fmdate;
		}
		public void setFmdate(String fmdate) {
			this.fmdate = fmdate;
		}
		public String getFmkey() {
			return fmkey;
		}
		public void setFmkey(String fmkey) {
			this.fmkey = fmkey;
		}
		public String getFmremarks() {
			return fmremarks;
		}
		public void setFmremarks(String fmremarks) {
			this.fmremarks = fmremarks;
		}
		public String getFmchkdoneby() {
			return fmchkdoneby;
		}
		public void setFmchkdoneby(String fmchkdoneby) {
			this.fmchkdoneby = fmchkdoneby;
		}
		public String getFmchkdate() {
			return fmchkdate;
		}
		public void setFmchkdate(String fmchkdate) {
			this.fmchkdate = fmchkdate;
		}
		public String getFmchkkey() {
			return fmchkkey;
		}
		public void setFmchkkey(String fmchkkey) {
			this.fmchkkey = fmchkkey;
		}
		public String getFmchkremarks() {
			return fmchkremarks;
		}
		public void setFmchkremarks(String fmchkremarks) {
			this.fmchkremarks = fmchkremarks;
		}
		public String getDum1() {
			return dum1;
		}
		public void setDum1(String dum1) {
			this.dum1 = dum1;
		}
		public String getDum2() {
			return dum2;
		}
		public void setDum2(String dum2) {
			this.dum2 = dum2;
		}
		public String getDum3() {
			return dum3;
		}
		public void setDum3(String dum3) {
			this.dum3 = dum3;
		}
		public String getDum4() {
			return dum4;
		}
		public void setDum4(String dum4) {
			this.dum4 = dum4;
		}
		public String getDum5() {
			return dum5;
		}
		public void setDum5(String dum5) {
			this.dum5 = dum5;
		}
		public String getCord() {
			return cord;
		}
		public void setCord(String cord) {
			this.cord = cord;
		}
		public String getTxnamountcr() {
			return txnamountcr;
		}
		public void setTxnamountcr(String txnamountcr) {
			this.txnamountcr = txnamountcr;
		}
		public String getTxnamountdr() {
			return txnamountdr;
		}
		public void setTxnamountdr(String txnamountdr) {
			this.txnamountdr = txnamountdr;
		}
		public String getSwtxntype() {
			return swtxntype;
		}
		public void setSwtxntype(String swtxntype) {
			this.swtxntype = swtxntype;
		}
		public String getChannel() {
			return channel;
		}
		public void setChannel(String channel) {
			this.channel = channel;
		}
		public String getTxncycle() {
			return txncycle;
		}
		public void setTxncycle(String txncycle) {
			this.txncycle = txncycle;
		}
		public String getCycledate() {
			return cycledate;
		}
		public void setCycledate(String cycledate) {
			this.cycledate = cycledate;
		}

		public String toString(String splitter) 
		{
			return (Integer.toString(this.sno)+splitter+
					this.ouid+splitter+
					this.msgid+splitter+
					this.refid+splitter+
					this.origrefid+splitter+
					this.mti+splitter+
					this.txnreferenceid+splitter+
					this.txntype+splitter+
					this.originaltxndate+splitter+
					this.customerouid+splitter+
					this.billerouid+splitter+
					this.responsecode+splitter+
					this.txncurrencycode+splitter+
					this.txnamount+splitter+
					this.custconfee+splitter+
					this.billerfee+splitter+
					this.billerouswfee+splitter+
					this.penaltyfee+splitter+
					this.clearingtimestamp+splitter+
					this.paymentchannel+splitter+
					this.paymentmode+splitter+
					this.billeroucountmonth+splitter+
					this.billerid+splitter+
					this.billercategory+splitter+
					this.splitpay+splitter+
					this.reversal+splitter+
					this.decline+splitter+
					this.casprocessed+splitter+
					this.settlementcycleid+splitter+
					this.custconfeecgst+splitter+
					this.custconfeeigst+splitter+
					this.custconfeesutgst+splitter+
					this.billerfeecgst+splitter+
					this.billerfeeigst+splitter+
					this.billerfeesutgst+splitter+
					this.billerouswfeecgst+splitter+
					this.billerouswfeeigst+splitter+
					this.billerouswfeesutgst+splitter+
					this.penaltyfeecgst+splitter+
					this.penaltyfeeigst+splitter+
					this.penaltyfeesutgst+splitter+
					this.offuspay+splitter+
					this.txnremarks+splitter+
					this.compliancecode+splitter+
					this.servfee+splitter+
					this.servfeedesc+splitter+
					this.servfeecgst+splitter+
					this.servfeeigst+splitter+
					this.servfeesutgst+splitter+
					this.rrn+splitter+
					this.originalrevcode+splitter+
					this.txnkey1+splitter+
					this.txnkey2+splitter+
					this.txnkey3+splitter+
					this.defaultcurr+splitter+
					this.iora+splitter+
					this.instid+splitter+
					this.entityid+splitter+
					this.originicid+splitter+
					this.desticid+splitter+
					this.extractedfrom+splitter+
					this.receivedfrm+splitter+
					this.forwardto+splitter+
					this.matchstatus+splitter+
					this.revstatus+splitter+
					this.dupstatus+splitter+
					this.oreconstatus+splitter+
					this.oupdcount+splitter+
					this.oparammatch+splitter+
					this.oreconday+splitter+
					this.dreconstatus+splitter+
					this.dupdcount+splitter+
					this.dparammatch+splitter+
					this.dreconday+splitter+
					this.reconstage+splitter+
					this.recondate+splitter+
					this.txndate+splitter+
					this.receiveddate+splitter+
					this.bywhom+splitter+
					this.createdtime+splitter+
					this.remarks+splitter+
					this.correction+splitter+
					this.reviseddate+splitter+
					this.forcematchstatus+splitter+
					this.fmdoneby+splitter+
					this.fmdate+splitter+
					this.fmkey+splitter+
					this.fmremarks+splitter+
					this.fmchkdoneby+splitter+
					this.fmchkdate+splitter+
					this.fmchkkey+splitter+
					this.fmchkremarks+splitter+
					this.dum1+splitter+
					this.dum2+splitter+
					this.dum3+splitter+
					this.dum4+splitter+
					this.dum5+splitter+
					this.cord+splitter+
					this.txnamountcr+splitter+
					this.txnamountdr+splitter+
					this.swtxntype+splitter+
					this.channel+splitter+
					this.txncycle+splitter+
					this.cycledate);
		}
		
		
	}


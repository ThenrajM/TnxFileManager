package com.netz.ReconTxns.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name="switestmc")
public class TcTcrObject1 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int sno;
	@Transient
	public String TransactionCode="05";
	@Transient
	public String TransactionCodeQualifier="0";
	@Transient
	public String TransactionComponentSequenceNumber="1";
	@Transient
	public String IssuerWorkstationBIN="      ";
	@Column(name="de31")
	public String AcquirerWorkstationBIN="      ";
	@Transient
	public String ChargebackReferenceNumber="000000";
	@Transient
	public String DocumentationIndicator=" ";
	@Transient
	public String MemberMessageText="                                                  ";
	@Transient
	public String SpecialConditionIndicators="  ";
	@Transient
	public String FeeProgramIndicator="   ";
	@Transient
	public String IssuerCharge=" ";
	@Transient
	public String Reserved=" ";
	@Column(name="de42")
	public String CardAcceptorID="";
	@Column(name="de41")
	public String TerminalID="";
	@Transient
	public String NationalReimbursementFee="000000000000";
	@Transient
	public String MailTelephoneorElectronicCommerceIndicator=" ";
	@Transient
	public String SpecialChargebackIndicator=" ";
	@Transient
	public String InterfaceTraceNumber="000000";
	@Transient
	public String UnattendedAcceptanceTerminalIndicator=" ";
	@Transient
	public String PrepaidCardIndicator=" ";
	@Transient
	public String ServiceDevelopmentField="0";
	@Transient
	public String AVSResponseCode=" ";
	@Transient
	public String AuthorizationSourceCode=" ";
	@Transient
	public String PurchaseIdentifierFormat=" ";
	@Transient
	public String AccountSelection="0";
	@Transient
	public String InstallmentPaymentCount="  ";
	@Transient
	public String PurchaseIdentifier="                         ";
	@Transient
	public String Cashback="000000000";
	@Transient
	public String ChipConditionCode=" ";
	@Transient
	public String POSEnvironment=" ";
	
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getTransactionCode() {
		return TransactionCode;
	}
	public void setTransactionCode(String transactionCode) {
		TransactionCode = transactionCode;
	}
	public String getTransactionCodeQualifier() {
		return TransactionCodeQualifier;
	}
	public void setTransactionCodeQualifier(String transactionCodeQualifier) {
		TransactionCodeQualifier = transactionCodeQualifier;
	}
	public String getTransactionComponentSequenceNumber() {
		return TransactionComponentSequenceNumber;
	}
	public void setTransactionComponentSequenceNumber(String transactionComponentSequenceNumber) {
		TransactionComponentSequenceNumber = transactionComponentSequenceNumber;
	}
	public String getIssuerWorkstationBIN() {
		return IssuerWorkstationBIN;
	}
	public void setIssuerWorkstationBIN(String issuerWorkstationBIN) {
		IssuerWorkstationBIN = issuerWorkstationBIN;
	}
	public String getAcquirerWorkstationBIN() {
		return AcquirerWorkstationBIN;
	}
	public void setAcquirerWorkstationBIN(String acquirerWorkstationBIN) {
		AcquirerWorkstationBIN = acquirerWorkstationBIN;
	}
	public String getChargebackReferenceNumber() {
		return ChargebackReferenceNumber;
	}
	public void setChargebackReferenceNumber(String chargebackReferenceNumber) {
		ChargebackReferenceNumber = chargebackReferenceNumber;
	}
	public String getDocumentationIndicator() {
		return DocumentationIndicator;
	}
	public void setDocumentationIndicator(String documentationIndicator) {
		DocumentationIndicator = documentationIndicator;
	}
	public String getMemberMessageText() {
		return MemberMessageText;
	}
	public void setMemberMessageText(String memberMessageText) {
		MemberMessageText = memberMessageText;
	}
	public String getSpecialConditionIndicators() {
		return SpecialConditionIndicators;
	}
	public void setSpecialConditionIndicators(String specialConditionIndicators) {
		SpecialConditionIndicators = specialConditionIndicators;
	}
	public String getFeeProgramIndicator() {
		return FeeProgramIndicator;
	}
	public void setFeeProgramIndicator(String feeProgramIndicator) {
		FeeProgramIndicator = feeProgramIndicator;
	}
	public String getIssuerCharge() {
		return IssuerCharge;
	}
	public void setIssuerCharge(String issuerCharge) {
		IssuerCharge = issuerCharge;
	}
	public String getReserved() {
		return Reserved;
	}
	public void setReserved(String reserved) {
		Reserved = reserved;
	}
	public String getCardAcceptorID() {
		return CardAcceptorID;
	}
	public void setCardAcceptorID(String cardAcceptorID) {
		CardAcceptorID = cardAcceptorID;
	}
	public String getTerminalID() {
		return TerminalID;
	}
	public void setTerminalID(String terminalID) {
		TerminalID = terminalID;
	}
	public String getNationalReimbursementFee() {
		return NationalReimbursementFee;
	}
	public void setNationalReimbursementFee(String nationalReimbursementFee) {
		NationalReimbursementFee = nationalReimbursementFee;
	}
	public String getMailTelephoneorElectronicCommerceIndicator() {
		return MailTelephoneorElectronicCommerceIndicator;
	}
	public void setMailTelephoneorElectronicCommerceIndicator(String mailTelephoneorElectronicCommerceIndicator) {
		MailTelephoneorElectronicCommerceIndicator = mailTelephoneorElectronicCommerceIndicator;
	}
	public String getSpecialChargebackIndicator() {
		return SpecialChargebackIndicator;
	}
	public void setSpecialChargebackIndicator(String specialChargebackIndicator) {
		SpecialChargebackIndicator = specialChargebackIndicator;
	}
	public String getInterfaceTraceNumber() {
		return InterfaceTraceNumber;
	}
	public void setInterfaceTraceNumber(String interfaceTraceNumber) {
		InterfaceTraceNumber = interfaceTraceNumber;
	}
	public String getUnattendedAcceptanceTerminalIndicator() {
		return UnattendedAcceptanceTerminalIndicator;
	}
	public void setUnattendedAcceptanceTerminalIndicator(String unattendedAcceptanceTerminalIndicator) {
		UnattendedAcceptanceTerminalIndicator = unattendedAcceptanceTerminalIndicator;
	}
	public String getPrepaidCardIndicator() {
		return PrepaidCardIndicator;
	}
	public void setPrepaidCardIndicator(String prepaidCardIndicator) {
		PrepaidCardIndicator = prepaidCardIndicator;
	}
	public String getServiceDevelopmentField() {
		return ServiceDevelopmentField;
	}
	public void setServiceDevelopmentField(String serviceDevelopmentField) {
		ServiceDevelopmentField = serviceDevelopmentField;
	}
	public String getAVSResponseCode() {
		return AVSResponseCode;
	}
	public void setAVSResponseCode(String aVSResponseCode) {
		AVSResponseCode = aVSResponseCode;
	}
	public String getAuthorizationSourceCode() {
		return AuthorizationSourceCode;
	}
	public void setAuthorizationSourceCode(String authorizationSourceCode) {
		AuthorizationSourceCode = authorizationSourceCode;
	}
	public String getPurchaseIdentifierFormat() {
		return PurchaseIdentifierFormat;
	}
	public void setPurchaseIdentifierFormat(String purchaseIdentifierFormat) {
		PurchaseIdentifierFormat = purchaseIdentifierFormat;
	}
	public String getAccountSelection() {
		return AccountSelection;
	}
	public void setAccountSelection(String accountSelection) {
		AccountSelection = accountSelection;
	}
	public String getInstallmentPaymentCount() {
		return InstallmentPaymentCount;
	}
	public void setInstallmentPaymentCount(String installmentPaymentCount) {
		InstallmentPaymentCount = installmentPaymentCount;
	}
	public String getPurchaseIdentifier() {
		return PurchaseIdentifier;
	}
	public void setPurchaseIdentifier(String purchaseIdentifier) {
		PurchaseIdentifier = purchaseIdentifier;
	}
	public String getCashback() {
		return Cashback;
	}
	public void setCashback(String cashback) {
		Cashback = cashback;
	}
	public String getChipConditionCode() {
		return ChipConditionCode;
	}
	public void setChipConditionCode(String chipConditionCode) {
		ChipConditionCode = chipConditionCode;
	}
	public String getPOSEnvironment() {
		return POSEnvironment;
	}
	public void setPOSEnvironment(String pOSEnvironment) {
		POSEnvironment = pOSEnvironment;
	}
}

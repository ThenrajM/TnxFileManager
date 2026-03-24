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
public class TcTcrObject0 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public int sno;
	@Transient
	public String TransactionCode="05";
	@Transient
	public String TransactionCodeQualifier="0";
	@Transient
	public String TransactionComponentSequenceNumber="0";
	@Column(name="de2")
	public String AccountNumber="";
	@Transient
	public String AccountNumberExtension="000";
	@Transient
	public String FloorLimitIndicator="I";
	@Transient
	public String CRBExceptionFileIndicator="I";
	@Transient
	public String PCASIndicator=" ";
	@Column(name="de31")
	public String AcquirerReferenceNumber="";
	@Column(name="de33")
	public String AcquirersBusinessID="";
	@Column(name="de12")
	public String PurchaseDate="";
	@Transient
	public String DestinationAmount="000000000000";
	@Transient
	public String DestinationCurrencyCode="   ";
	@Column(name="de4")
	public String SourceAmount="";
	@Column(name="de49")
	public String SourceCurrencyCode="";
	@Column(name="de43",insertable=false,updatable=false)
	public String MerchantName="";
	@Column(name="de43",insertable=false,updatable=false)
	public String MerchantCity="";
	@Column(name="de43",insertable=false,updatable=false)
	public String MerchantCountryCode="";
	@Column(name="de26")
	public String MerchantCategoryCode="";
	@Transient
	public String MerchantZIPCode="00000";
	@Transient
	public String MerchantStateProvinceCode="   ";
	@Transient
	public String RequestedPaymentService=" ";
	@Transient
	public String Reserved=" ";
	@Transient
	public String UsageCode="1";
	@Transient
	public String ReasonCode="00";
	@Transient
	public String SettlementFlag="9";
	@Transient
	public String AuthorizationCharacteristicsIndicator=" ";
	@Column(name="de38")
	public String AuthorizationCode="";
	@Column(name="de22",insertable=false,updatable=false)
	public String POSTerminalCapability=" ";
	@Transient
	public String InternationalFeeIndicator=" ";
	@Transient
	public String CardholderIDMethod=" ";
	@Transient
	public String CollectionOnlyFlag=" ";
	@Column(name="de22",insertable=false,updatable=false)
	public String POSEntryMode=" ";
	@Transient
	public String CentralProcessingDate="0000";
	@Transient
	public String ReimbursementAttribute="0";
	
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
	public String getAccountNumber() {
		return AccountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		AccountNumber = accountNumber;
	}
	public String getAccountNumberExtension() {
		return AccountNumberExtension;
	}
	public void setAccountNumberExtension(String accountNumberExtension) {
		AccountNumberExtension = accountNumberExtension;
	}
	public String getFloorLimitIndicator() {
		return FloorLimitIndicator;
	}
	public void setFloorLimitIndicator(String floorLimitIndicator) {
		FloorLimitIndicator = floorLimitIndicator;
	}
	public String getCRBExceptionFileIndicator() {
		return CRBExceptionFileIndicator;
	}
	public void setCRBExceptionFileIndicator(String cRBExceptionFileIndicator) {
		CRBExceptionFileIndicator = cRBExceptionFileIndicator;
	}
	public String getPCASIndicator() {
		return PCASIndicator;
	}
	public void setPCASIndicator(String pCASIndicator) {
		PCASIndicator = pCASIndicator;
	}
	public String getAcquirerReferenceNumber() {
		return AcquirerReferenceNumber;
	}
	public void setAcquirerReferenceNumber(String acquirerReferenceNumber) {
		AcquirerReferenceNumber = acquirerReferenceNumber;
	}
	public String getAcquirersBusinessID() {
		return AcquirersBusinessID;
	}
	public void setAcquirersBusinessID(String acquirersBusinessID) {
		AcquirersBusinessID = acquirersBusinessID;
	}
	public String getPurchaseDate() {
		return PurchaseDate;
	}
	public void setPurchaseDate(String purchaseDate) {
		PurchaseDate = purchaseDate;
	}
	public String getDestinationAmount() {
		return DestinationAmount;
	}
	public void setDestinationAmount(String destinationAmount) {
		DestinationAmount = destinationAmount;
	}
	public String getDestinationCurrencyCode() {
		return DestinationCurrencyCode;
	}
	public void setDestinationCurrencyCode(String destinationCurrencyCode) {
		DestinationCurrencyCode = destinationCurrencyCode;
	}
	public String getSourceAmount() {
		return SourceAmount;
	}
	public void setSourceAmount(String sourceAmount) {
		SourceAmount = sourceAmount;
	}
	public String getSourceCurrencyCode() {
		return SourceCurrencyCode;
	}
	public void setSourceCurrencyCode(String sourceCurrencyCode) {
		SourceCurrencyCode = sourceCurrencyCode;
	}
	public String getMerchantName() {
		return MerchantName;
	}
	public void setMerchantName(String merchantName) {
		MerchantName = merchantName;
	}
	public String getMerchantCity() {
		return MerchantCity;
	}
	public void setMerchantCity(String merchantCity) {
		MerchantCity = merchantCity;
	}
	public String getMerchantCountryCode() {
		return MerchantCountryCode;
	}
	public void setMerchantCountryCode(String merchantCountryCode) {
		MerchantCountryCode = merchantCountryCode;
	}
	public String getMerchantCategoryCode() {
		return MerchantCategoryCode;
	}
	public void setMerchantCategoryCode(String merchantCategoryCode) {
		MerchantCategoryCode = merchantCategoryCode;
	}
	public String getMerchantZIPCode() {
		return MerchantZIPCode;
	}
	public void setMerchantZIPCode(String merchantZIPCode) {
		MerchantZIPCode = merchantZIPCode;
	}
	public String getMerchantStateProvinceCode() {
		return MerchantStateProvinceCode;
	}
	public void setMerchantStateProvinceCode(String merchantStateProvinceCode) {
		MerchantStateProvinceCode = merchantStateProvinceCode;
	}
	public String getRequestedPaymentService() {
		return RequestedPaymentService;
	}
	public void setRequestedPaymentService(String requestedPaymentService) {
		RequestedPaymentService = requestedPaymentService;
	}
	public String getReserved() {
		return Reserved;
	}
	public void setReserved(String reserved) {
		Reserved = reserved;
	}
	public String getUsageCode() {
		return UsageCode;
	}
	public void setUsageCode(String usageCode) {
		UsageCode = usageCode;
	}
	public String getReasonCode() {
		return ReasonCode;
	}
	public void setReasonCode(String reasonCode) {
		ReasonCode = reasonCode;
	}
	public String getSettlementFlag() {
		return SettlementFlag;
	}
	public void setSettlementFlag(String settlementFlag) {
		SettlementFlag = settlementFlag;
	}
	public String getAuthorizationCharacteristicsIndicator() {
		return AuthorizationCharacteristicsIndicator;
	}
	public void setAuthorizationCharacteristicsIndicator(String authorizationCharacteristicsIndicator) {
		AuthorizationCharacteristicsIndicator = authorizationCharacteristicsIndicator;
	}
	public String getAuthorizationCode() {
		return AuthorizationCode;
	}
	public void setAuthorizationCode(String authorizationCode) {
		AuthorizationCode = authorizationCode;
	}
	public String getPOSTerminalCapability() {
		return POSTerminalCapability;
	}
	public void setPOSTerminalCapability(String pOSTerminalCapability) {
		POSTerminalCapability = pOSTerminalCapability;
	}
	public String getInternationalFeeIndicator() {
		return InternationalFeeIndicator;
	}
	public void setInternationalFeeIndicator(String internationalFeeIndicator) {
		InternationalFeeIndicator = internationalFeeIndicator;
	}
	public String getCardholderIDMethod() {
		return CardholderIDMethod;
	}
	public void setCardholderIDMethod(String cardholderIDMethod) {
		CardholderIDMethod = cardholderIDMethod;
	}
	public String getCollectionOnlyFlag() {
		return CollectionOnlyFlag;
	}
	public void setCollectionOnlyFlag(String collectionOnlyFlag) {
		CollectionOnlyFlag = collectionOnlyFlag;
	}
	public String getPOSEntryMode() {
		return POSEntryMode;
	}
	public void setPOSEntryMode(String pOSEntryMode) {
		POSEntryMode = pOSEntryMode;
	}
	public String getCentralProcessingDate() {
		return CentralProcessingDate;
	}
	public void setCentralProcessingDate(String centralProcessingDate) {
		CentralProcessingDate = centralProcessingDate;
	}
	public String getReimbursementAttribute() {
		return ReimbursementAttribute;
	}
	public void setReimbursementAttribute(String reimbursementAttribute) {
		ReimbursementAttribute = reimbursementAttribute;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
}

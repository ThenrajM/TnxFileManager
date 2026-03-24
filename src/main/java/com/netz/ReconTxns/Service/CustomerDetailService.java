package com.netz.ReconTxns.Service;

import com.netz.ReconTxns.Model.CBCustomerDetail;

public interface CustomerDetailService 
{
	public void cusSave(CBCustomerDetail cbcd);
	public CBCustomerDetail getAttachment(String complaintId);
	public boolean check(String complaintId);

}

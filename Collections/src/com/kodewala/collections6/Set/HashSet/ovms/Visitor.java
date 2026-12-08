package com.kodewala.collections6.Set.HashSet.ovms;

import java.util.Objects;

public class Visitor {

	private  String visitorId;
	private String visitorName;
	private String email;
	private String mobileNumber;
	private String purpose;
	private String companyName;
	
	
	
	
	@Override
	public String toString() {
		return "Visitor [visitorId=" + visitorId + ", visitorName=" + visitorName + "Purpose" + purpose + ", companyName=" + companyName + "]";
	}

	public Visitor() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Visitor(String visitorId, String visitorName,
            String email, String mobileNumber,
            String purpose, String companyName) {

 setVisitorId(visitorId);
 setVisitorName(visitorName);
 setEmail(email);
 setMobileNumber(mobileNumber);
 setPurpose(purpose);
 setCompanyName(companyName);
}
	
	public String getVisitorId() {
		return visitorId;
	}
	public void setVisitorId(String visitorId) {
		
		if(visitorId == null || visitorId.isBlank()) {
			throw new IllegalArgumentException("Visitor id can't be blank");
		}
		this.visitorId = visitorId;
	}
	public String getVisitorName() {
		return visitorName;
	}
	public void setVisitorName(String visitorName) {
		
		if(visitorName == null || visitorName.isBlank()) {
			throw new IllegalArgumentException("Visitor Name can't be blank");
		}
		this.visitorName = visitorName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		if(email == null || email.isBlank()) {
			throw new IllegalArgumentException("Email can't be blank");
		}
		
		this.email = email;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		if(mobileNumber == null || mobileNumber.isBlank()) {
			throw new IllegalArgumentException("MobileNumber can't be blank");
		}
		this.mobileNumber = mobileNumber;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		if(purpose == null || purpose.isBlank()) {
			throw new IllegalArgumentException("Purpose can't be blank");
		}
		this.purpose = purpose;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		if(companyName == null || companyName.isBlank()) {
			throw new IllegalArgumentException("CompanyName can't be blank");
		}
		this.companyName = companyName;
	}
	@Override
	public int hashCode() {
		return Objects.hash(visitorId);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Visitor other = (Visitor) obj;
		return Objects.equals(visitorId, other.visitorId);
	}
	
	
	
}

package com.alpha.theaterservice.dto;

public class UpdateTheaterDto {

    private String name;
    private String description;
    private String city;
    private Long contactNumber;
    private String mailId;
    private String address;
    private Integer totalScreen;
    private String status;

    public UpdateTheaterDto() {
        super();
    }

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Long getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(Long contactNumber) {
		this.contactNumber = contactNumber;
	}

	public String getMailId() {
		return mailId;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getTotalScreen() {
		return totalScreen;
	}

	public void setTotalScreen(Integer totalScreen) {
		this.totalScreen = totalScreen;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
    
}
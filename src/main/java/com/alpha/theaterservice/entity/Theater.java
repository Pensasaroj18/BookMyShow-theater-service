
package com.alpha.theaterservice.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Theater {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String name;
    private String description;
    private String city;
    private long contactNumber;
    private String mailId;
    private String address;
    private int totalScreen;
    private String status;

    @OneToMany
    private List<Show> allShowList;

    public Theater() {
        super();
    }

    public Theater(String name, String description, String city,
            long contactNumber, String mailId, String address,
            int totalScreen, String status, List<Show> allShowList) {

        this.name = name;
        this.description = description;
        this.city = city;
        this.contactNumber = contactNumber;
        this.mailId = mailId;
        this.address = address;
        this.totalScreen = totalScreen;
        this.status = status;
        this.allShowList = allShowList;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public long getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(long contactNumber) {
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

    public int getTotalScreen() {
        return totalScreen;
    }

    public void setTotalScreen(int totalScreen) {
        this.totalScreen = totalScreen;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

	public List<Show> getAllShowList() {
		return allShowList;
	}

	public void setAllShowList(List<Show> allShowList) {
		this.allShowList = allShowList;
	}

   
}

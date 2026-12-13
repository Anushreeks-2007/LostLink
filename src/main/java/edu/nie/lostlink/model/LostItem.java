package edu.nie.lostlink.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="items")
public class LostItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String title;
    @NotBlank @Column(length=2000) private String description;
    @NotBlank private String category;
    @NotBlank private String itemType; // LOST or FOUND
    private String location;
    private LocalDate incidentDate;
    private String imageUrl;
    private String contactInfo;
    private String status = "OPEN";
    private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(optional=false) private UserAccount reporter;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getCategory(){return category;} public void setCategory(String v){category=v;}
    public String getItemType(){return itemType;} public void setItemType(String v){itemType=v;}
    public String getLocation(){return location;} public void setLocation(String v){location=v;}
    public LocalDate getIncidentDate(){return incidentDate;} public void setIncidentDate(LocalDate v){incidentDate=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public String getContactInfo(){return contactInfo;} public void setContactInfo(String v){contactInfo=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public UserAccount getReporter(){return reporter;} public void setReporter(UserAccount v){reporter=v;}
}

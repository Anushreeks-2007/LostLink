package edu.nie.lostlink.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity @Table(name="claims")
public class ClaimRequest {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private LostItem item;
    @ManyToOne(optional=false) private UserAccount claimant;
    @NotBlank @Column(length=1500) private String message;
    private String status="PENDING";
    private LocalDateTime createdAt=LocalDateTime.now();
    public Long getId(){return id;} public LostItem getItem(){return item;} public void setItem(LostItem v){item=v;}
    public UserAccount getClaimant(){return claimant;} public void setClaimant(UserAccount v){claimant=v;}
    public String getMessage(){return message;} public void setMessage(String v){message=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}

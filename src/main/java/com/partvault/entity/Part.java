package com.partvault.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Part {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    
    private String partNumber;

    
    private String name;
    
    private String description;
    
    private String status;

    //req by JPA for springboot v4
    public Part(){
        
    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getPartNumber(){
        return partNumber;
    }

    public void setPartNumber(String partNumber){
        this.partNumber = partNumber;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }
  
    public String getStatus(){
        return status;
    }

    public void setStatus(String status){
        this.status = status;
    }
}

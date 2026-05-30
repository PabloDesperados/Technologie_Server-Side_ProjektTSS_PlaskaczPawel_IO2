
package com.tss.entities;

import java.io.Serializable;
import javax.persistence.*;
/**
 *
 * @author pawel
 */
@Entity
@Table(name = "t_patients")
public class Patient implements Serializable {
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String surname;
    private String illnessDescription;
    private Integer roomNumber;
    
    public Patient() {}
    
    public Patient(String name, String surname, String illnessDescription, Integer roomNumber){
        this.name = name;
        this.surname = surname;
        this.illnessDescription = illnessDescription;
        this.roomNumber = roomNumber;
    }
    
    public Long getId(){
        return id;
    }
    
    public void setId(Long id){
        this.id = id;
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String name){
        this.name = name;
    }
    
    public String getSurname(){
        return surname;
    }
    
    public void setSurname(String surname){
        this.surname = surname;
    }
    
    public String getIllnessDescription(){
        return illnessDescription;
    }
    
    public void setIllnessDescription(String illnessDescription){
        this.illnessDescription = illnessDescription;
    }
    
    public Integer getRoomNumber(){
        return roomNumber;
    }
    
    public void setRoomNumber(Integer roomNumber){
        this.roomNumber = roomNumber;
    }
    
}

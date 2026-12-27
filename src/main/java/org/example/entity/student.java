package org.example.entity;

public class student {
    private Long Id;
    private String Name;
    private String eMail;

    public void setName(String Name){
        this.Name=Name;
    }
    public String getName(){
        return Name;
    }
    public void seteMail(String email){
        this.eMail=eMail;
    }
    public String geteMAil(){
        return eMail;
    }
    public void setId(Long Id){
        this.Name=Name;
    }
    public Long getId(){
        return Id;
    }
}



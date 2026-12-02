package com.restservices.demo.hello;

public class UserDetails {
    private String firstName;
    private String lastName;
    private String city;

    public UserDetails(String firstName,String lastName,String city){
        this.firstName = firstName;
        this.lastName = lastName;
        this.city = city;
    }
    public String getFirstName(){
        return this.firstName;
    }
    public String getLastName(){
        return this.lastName;
    }
    public String getCity(){
        return this.city;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setCity(String city){
        this.city = city;
    }

    @Override
    public String toString(){
        return "UserDetails [firstName=" + firstName + ", lastName=" + lastName + ", city=" + city + "]";
    }
}

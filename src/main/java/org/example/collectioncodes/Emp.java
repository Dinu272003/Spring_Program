package org.example.collectioncodes;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Emp {
    private String name;
    private String lastName;
    private Set<String> address;
    private List<String> mobileNumber;
    private Map<Integer,String> course;

    public String getName() {

        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public String getLastName() {

        return lastName;
    }

    public void setLastName(String lastName) {

        this.lastName = lastName;
    }

    public Set<String> getAddress() {
        return address;
    }

    public void setAddress(Set<String> address) {

        this.address = address;
    }

    public List<String> getMobileNumber() {

        return mobileNumber;
    }

    public void setMobileNumber(List<String> mobileNumber) {

        this.mobileNumber = mobileNumber;
    }

    public Map<Integer, String> getCourse() {

        return course;
    }

    public void setCourse(Map<Integer, String> course) {

        this.course = course;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "First Name::" + name + "\n" +
                "Last Name::" + lastName + "\n" +
                "Adress::" + address + "\n" +
                "MobileNumber::" + mobileNumber +"\n"+
                "course::" + course +
                '}';
    }

    public void init(){

        System.out.println("Init Method..");
    }
    public void destroy(){

        System.out.println("Destroy Method....");
    }



}

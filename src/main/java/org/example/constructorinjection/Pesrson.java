package org.example.constructorinjection;

public class Pesrson {
    private int personId;
    private String firstName;
    private String lastName;

    public Pesrson(int personId, String firstName, String lastName) {
        this.personId = personId;
        this.firstName = firstName;
        this.lastName = lastName;
        System.out.println("Id---First name---Last name");
    }

    public Pesrson(String lastName,String firstName ,int personId){
        this.personId = personId;
        this.firstName = firstName;
        this.lastName = lastName;
        System.out.println("Last name---First Name---Person Id");
    }

    public void show(){
        System.out.println(this.personId+"::"+this.firstName+"::"+ this.lastName);

    }


//    @Override
//    public String toString() {
//        return "Pesrson{" +
//                " personId::" + personId +"\n"+
//                "firstName::" + firstName  +"\n"+
//                "lastName::" + lastName +
//                " }";
//    }
}

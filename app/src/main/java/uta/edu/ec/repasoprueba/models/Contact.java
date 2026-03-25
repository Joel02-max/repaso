package uta.edu.ec.repasoprueba.models;

import java.io.Serializable;
public class Contact implements Serializable{

    private String code;
    private String name;
    private int age;

    // Constructor: Para crear el objeto con datos de golpe
    public Contact(String code, String name, int age){
        this.code = code;
        this.name = name;
        this.age = age;

    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //toString: Esto es lo que el ListView mostrará por defecto
    @Override
    public String toString() {
        return name + " (Edad: " + age +")";
    }
}

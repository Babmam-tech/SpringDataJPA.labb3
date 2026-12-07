package se.iths.eitvydas.laboration3.model;

import java.time.LocalDate;

public class Person {
    private Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;

    public Person(Integer id, String firstname, String lastname, LocalDate dob, Double income) {
        this.id = id;
        this.firstName = firstname;
        this.lastName = lastname;
        this.dob = dob;
        this.income = income;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }

    @Override
    public String toString() {
        return id + ": " + firstName + " " + lastName + " " + dob + " " + income;
    }
}

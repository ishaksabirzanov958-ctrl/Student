package model;

import jakarta.persistence.*;

@Entity
@Table(name="Student")
public class student {
    @Column(name = "id" )
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column (name= "first name")
    private String firstName;
    @Column (name= "last name")
    private String lastName;

    public int getId() {
        return id;



    }

    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;

    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}

package com.makers.makersbnb.model;
import jakarta.persistence.*;



@Entity
// @Table - those records can be found in the spaces table
@Table(name = "staff")
public class Staff {

    // the following field (id) is the primary key for this Entity
    @Id
    // the value of id is generated automatically
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // a second field that holds the name of each space
    private String name;

    // a zero-arguments constructor
    public Staff() {}


    // a one-argument constructor
    public Staff(String name, String role) {
        this.name = name;
        this.role = role;

    }

    // methods that get and set name
    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }


    private String role;
    public String getRole() { return this.role; }
    public void setRole(String role) {this.role = role; }


}

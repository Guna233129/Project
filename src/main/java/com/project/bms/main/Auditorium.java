package com.project.bms.main;

import jakarta.persistence.*;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="audit")
public class Auditorium {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//use Auto-Increment
    private Long id;
    @Column(name = "audi_name")
    private String name;

    @Column(name = "audi_seat_rows")
    private Integer seatRows;

    @Column(name = "audi_seat_columns")
    private Integer seatColumns;

    @OneToOne(cascade = CascadeType.ALL)//Type of Assc.
    @JoinColumn(name = "address_id")//Creates FK
    private Address address;

    @OneToMany(cascade = CascadeType.ALL)//Type of Assc.
    @JoinColumn(name = "audi_id")//Creates FK in Shows Table
    private List<Shows> shows = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSeatRows() {
        return seatRows;
    }

    public void setSeatRows(Integer seatRows) {
        this.seatRows = seatRows;
    }

    public Integer getSeatColumns() {
        return seatColumns;
    }

    public void setSeatColumns(Integer seatColumns) {
        this.seatColumns = seatColumns;
    }

    public Address getAudiAddress() {
        return address;
    }

    public void setAudiAddress(Address address) {
        this.address = address;
    }

    public List<Shows> getShows() {
        return shows;
    }

    public void setShows(List<Shows> shows) {
        this.shows = shows;
    }
}

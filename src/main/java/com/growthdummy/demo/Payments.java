package com.growthdummy.demo;

public class Payments {
    private Long id;
    private String name;
    private String notes;

    public Payments() {
    }

    public Payments(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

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
}

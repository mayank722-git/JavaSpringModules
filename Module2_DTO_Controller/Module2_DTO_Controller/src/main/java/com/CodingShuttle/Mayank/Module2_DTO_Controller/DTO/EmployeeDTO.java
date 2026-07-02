package com.CodingShuttle.Mayank.Module2_DTO_Controller.DTO;

import java.time.LocalDate;

public class EmployeeDTO {
    public EmployeeDTO(String name, String email, long id, Integer age, LocalDate dateOfJoining, Boolean isActive) {
        this.name = name;
        this.email = email;
        Id = id;
        this.age = age;
        this.dateOfJoining = dateOfJoining;
        this.isActive = isActive;
    }
EmployeeDTO()
{}
    private String name;

    private String email;

    private long Id;

    private Integer age;

    private LocalDate dateOfJoining;

    private Boolean isActive;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getId() {
        return Id;
    }

    public void setId(long id) {
        Id = id;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}

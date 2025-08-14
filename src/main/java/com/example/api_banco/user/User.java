package com.example.api_banco.user;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "\"user\"")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(nullable = false, unique = true)
    private String dni;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String phonePrefix;
    @Column(nullable = false)
    private String phoneNumber;
    @Column(nullable = false)
    private String city;

    public User() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dni);
    }

    public User(CreateUserDto userDto) {
        this.dni = userDto.dni();
        this.email = userDto.email();
        this.name = userDto.name();
        this.phonePrefix = userDto.phonePrefix();
        this.phoneNumber = userDto.phoneNumber();
        this.city = userDto.city();
    }

    public Long getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getPhonePrefix() {
        return phonePrefix;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDni() {
        return dni;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", dni='" + dni + '\'' +
                ", email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", phonePrefix='" + phonePrefix + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
package com.example.hospital;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Hospital {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    int id;
    String name;
    String city;
    // String gmailid;
    String contact;
}

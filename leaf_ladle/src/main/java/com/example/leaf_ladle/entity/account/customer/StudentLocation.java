package com.example.leaf_ladle.entity.account.customer;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Entity(name = "student_location")
@Builder
public class StudentLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "location_id")
    private UUID locationId;

    @Column(name = "college_name" , nullable = false)
    @NotBlank
    private String collegeName;

    @Column(name = "hostel", nullable = false)
    @NotBlank
    private String hostel;

    @Column(name = "block_name", nullable = false)
    @NotBlank
    private String blockName;

    @Column(name = "floor_number", nullable = false)
    private int floorNumber;

    @Column(name = "room_number", nullable = false)
    private int roomNumber;

    @ManyToOne(optional = true)
    @JoinColumn(
            name = "account_id"
    )
    private CustomerAccount account;
}

package com.example.leaf_ladle.dto.account.customer.student;


import lombok.*;

import java.time.Instant;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateStudentAccountResponseDto {
    private String userName;
    private Instant createdAt;
    private StudentLocation studentLocation;
    private Location location;
    private String token;

    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter
    public static class StudentLocation {
        private String collegeName;
        private String hostel;
        private String blockName;
        private int floorNumber;
        private int roomNumber;
    }

    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @Getter
    @Setter
    public static class Location {
        private String streetAddress;
        private String locality;
        private String region;
        private String country;
        private String postalCode;
    }
}

package com.university.studentManagement.dtos;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
public class userRequest {
    private String username;
    private String password;
    private String email;

}

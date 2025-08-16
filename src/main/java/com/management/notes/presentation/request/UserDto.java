package com.management.notes.presentation.request;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class UserDto {

    private String email;

    private String password;

    private String name;

    private String lastName;
}

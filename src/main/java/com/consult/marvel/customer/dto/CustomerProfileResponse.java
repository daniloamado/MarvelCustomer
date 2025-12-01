package com.consult.marvel.customer.dto;

import lombok.Getter;
import lombok.Setter;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

@Getter
@Setter
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public class CustomerProfileResponse {

    private String title;
    private String firstName;
    private String middleName;
    private String lastName;
    private String dateOfBirth;
    private String sex_type;
    private String maritalStatus;

}

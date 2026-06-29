package in.belenits.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PersonResponse {

    private Long id;

    private String name;

    private String gender;

    private String phoneNumber;

    private String passportNumber;

    private String issueDate;

    private String expiryDate;

}
package co.com.pragma.r2dbc;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(schema = "USERS")
public class UserData {

    @Id
    @Column(name = "USER_ID")
    private String id;

    @Column(name = "FIRST_NAME")
    private String names;

    @Column(name = "LAST_NAMES")
    private String lastNames;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "ADDRESS")
    private String address;

    @Column(name = "PHONE_NUMBER")
    private String phoneNumber;

    @Column(name = "BIRTH_DATE")
    private LocalDate birthDate;

    @Column(name = "PASSWORD_HASH")
    private String passwordHash;

    @Column(name = "BASIC_SALARY")
    private Double basicSalary;
}

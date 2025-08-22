package co.com.pragma.model.usuario;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {

    private String id;

    private String names;

    private String lastNames;

    private String email;

    private String address;

    private String phoneNumber;

    private LocalDate birthDate;

    private String passwordHash;

    private Double basicSalary;
}

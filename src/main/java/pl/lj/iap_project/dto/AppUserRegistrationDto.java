package pl.lj.iap_project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AppUserRegistrationDto {

    private String recaptchaResponse;

    @NotBlank(message = "Imię jest wymagane")
    private String firstName;

    @NotBlank(message = "Nazwisko jest wymagane")
    private String lastName;

    @Email(message = "Nieprawidłowy format e-maila")
    @NotBlank(message = "E-mail jest wymagany")
    private String email;

    @NotBlank(message = "Hasło jest wymagane")
    private String password;
}

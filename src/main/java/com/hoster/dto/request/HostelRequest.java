package com.hoster.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HostelRequest {

    @NotBlank
    private String hostelName;

    @NotBlank
    private String address;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    @NotBlank @Pattern(regexp = "^[0-9]{6}$", message = "pincode must be 6 digits")
    private String pincode;

    @NotBlank @Pattern(regexp = "^[0-9]{10}$", message = "contact number must be 10 digits")
    private String contactNumber;
}

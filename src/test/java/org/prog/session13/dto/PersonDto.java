package org.prog.session13.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode
public class PersonDto {
    private String gender;
    private NameDto name;
    private String nat;
}

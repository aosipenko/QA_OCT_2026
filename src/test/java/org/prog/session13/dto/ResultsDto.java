package org.prog.session13.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode
public class ResultsDto {
    private List<PersonDto> results;
}

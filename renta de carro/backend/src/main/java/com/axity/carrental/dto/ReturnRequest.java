package com.axity.carrental.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ReturnRequest {
    @NotNull(message = "La fecha real de devolución es obligatoria")
    private LocalDate actualReturnDate;

    @NotNull(message = "Debe indicar si presenta fallas mecánicas")
    private Boolean hasMechanicalFailure;

    private String returnNotes;
}

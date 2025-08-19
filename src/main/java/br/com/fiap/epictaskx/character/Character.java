package br.com.fiap.epictaskx.character;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Character {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{character.name.notblank}")
    @Size(min = 4, max = 39, message = "{character.name.size}")
    private String name;

    @Pattern(regexp = "^(HUMAN|CYBORG|ALIEN|ANDROID)$", message = "{character.species.value}")
    private String species;

    @Min(value = 2, message = "{character.startingLevel.min}") @Max(value = 99, message = "character.startingLevel.max")
    @Column(name = "startinglevel")
    private int startingLevel;

    @NotBlank(message = "{character.specialAbility.notblank}")
    @Size(max = 60, message = "{character.specialAbility.max}")
    @Column(name = "specialability")
    private String specialAbility;

    @Size(max = 280, message = "{character.bio.max}")
    private String bio;

    @PastOrPresent(message = "{character.creationDate.pastOrPresent}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "creationdate")
    private LocalDate creationDate;

}

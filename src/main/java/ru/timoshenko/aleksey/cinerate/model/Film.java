package ru.timoshenko.aleksey.cinerate.model;

import jakarta.validation.constraints.*;
import lombok.Data;
import ru.timoshenko.aleksey.cinerate.validation.MinDate;

import java.time.LocalDate;

@Data
public class Film {
    private Integer id;
    @NotBlank(message = "Название фильма не может быть пустым")
    private String name;
    @Size(max = 200, message = "Описание не должно быть длинее 200 символов")
    private String description;
    @NotNull(message = "Дата релиза обязательна")
    @MinDate(message = "Фильм не мог выйти в прокат ранее 28 декабря 1895 года")
    private LocalDate releaseDate;
    @NotNull(message = "Продолжительность фильма обязательна")
    @Positive(message = "Продолжительность фильма не может быть меньше 1")
    private Integer duration;

}

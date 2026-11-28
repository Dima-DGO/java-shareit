package ru.practicum.shareit.item.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateItemDto {
    @Size(max = 255)
    private String name;

    @Size(max = 512)
    private String description;

    private Boolean available;
}

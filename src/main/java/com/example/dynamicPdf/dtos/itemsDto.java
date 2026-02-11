package com.example.dynamicPdf.dtos;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class itemsDto {
    private String item;
    private int rate;
    private int quantity;
    private int amount;
}

package com.restaurant.ex5_ss2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WishItem {

    private Long id;

    private String name;

    private String status;
}
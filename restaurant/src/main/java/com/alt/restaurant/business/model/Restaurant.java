package com.alt.restaurant.business.model;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Restaurant {
    private String code;
    private String name;
    private String address;
    private List<Table> tables;
}

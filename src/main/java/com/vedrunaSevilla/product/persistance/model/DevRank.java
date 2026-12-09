package com.vedrunaSevilla.product.persistance.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class DevRank {
    private Long devId;
    private String name;
    private int projectCount;
}

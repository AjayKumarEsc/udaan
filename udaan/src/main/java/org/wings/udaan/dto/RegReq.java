package org.wings.udaan.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RegReq {
    private String email;
    private String password;
    private String name;
}

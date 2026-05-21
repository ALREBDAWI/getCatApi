package com.getcat.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserBasicDTO {
    private Integer id;

    private String firstname;

    private String lastname;

    private String email;

    private String userPhoto;
}

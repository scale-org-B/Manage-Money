package com.karth.moneyManager.Dto;

import java.time.LocalDateTime;


import com.karth.moneyManager.Entity.ProfileEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryDto {

    private Long id;
	private String name;
	private Long profileId;
	private LocalDateTime createAt;
	private LocalDateTime updateAt;
	private String type;
 	private String icon;
}

package com.prolink.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobResponseDTO {
	private Long id;
	private String jobTitle;
	private String companyName;
}

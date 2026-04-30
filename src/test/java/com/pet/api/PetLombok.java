package com.pet.api;

import java.util.List;
import java.util.Locale.Category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PetLombok 
{
	private Integer id;
	private Category category;
	private String name;
	private List<String> photoUrls;
	private List<Tag> tags;
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	
	public static class Category
	{
		private Integer id;
		private String name;
	}
	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	
	public static class Tag
	{
		private Integer id;
		private String name;
	}

}

package com.devsuperior.aula.dto;

import java.util.ArrayList;
import java.util.List;

import com.devsuperior.aula.entities.Category;
import com.devsuperior.aula.entities.Product;

public class ProductDTO {

	private Long id;
	private String name;
	private Double price;

	private List<CategoryDTO> categories = new ArrayList<>();

	public ProductDTO() {
	}

	// coloca todos campos exceto coleções
	public ProductDTO(Long id, String name, Double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public Double getPrice() {
		return price;
	}

	public List<CategoryDTO> getCategories() {
		return categories;
	}

	public ProductDTO(Product entity) {
		super();
		this.id = entity.getId();
		this.name = entity.getName();
		this.price = entity.getPrice();

		for (Category cat : entity.getCategories()) {
			categories.add(new CategoryDTO(cat));
		}
	}

}

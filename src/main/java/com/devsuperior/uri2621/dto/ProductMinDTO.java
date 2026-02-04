package com.devsuperior.uri2621.dto;

import com.devsuperior.uri2621.projections.ProductsMinProjection;

public class ProductMinDTO {
	
	private Long id;
	private String name;
	
	public ProductMinDTO() {
	}

	public ProductMinDTO(Long id, String name) {
		this.id = id;
		this.name = name;
	}
	
	public ProductMinDTO(ProductsMinProjection projection) {
		name = projection.getName();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "ProductMinDTO [name=" + name + "]";
	}
	
	
	
	
}

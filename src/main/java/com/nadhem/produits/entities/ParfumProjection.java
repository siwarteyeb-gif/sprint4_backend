package com.nadhem.produits.entities;

import org.springframework.data.rest.core.config.Projection;

@Projection(name = "nomParfum", types = { Parfum.class })
public interface ParfumProjection {
	public String getNomParfum();
}

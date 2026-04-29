package com.nadhem.produits.service;

import java.util.List;

import com.nadhem.produits.entities.Genre;
import com.nadhem.produits.entities.Parfum;

public interface ParfumService {
	Parfum saveParfum(Parfum p);
	Parfum updateParfum(Parfum p);
	void deleteParfum(Parfum p);
	void deleteParfumById(Long id);
	Parfum getParfum(Long id);
	List<Parfum> getAllParfums();

	List<Parfum> findByNomParfum(String nom);
	List<Parfum> findByNomParfumContains(String nom);
	List<Parfum> findByNomPrix(String nom, Double prix);
	List<Parfum> findByGenre(Genre genre);
	List<Parfum> findByGenreIdGenre(Long id);
	List<Parfum> findByOrderByNomParfumAsc();
	List<Parfum> trierParfumsNomsPrix();
}

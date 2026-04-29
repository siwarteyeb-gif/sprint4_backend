package com.nadhem.produits.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nadhem.produits.entities.Genre;
import com.nadhem.produits.entities.Parfum;

public interface ParfumRepository extends JpaRepository<Parfum, Long> {
	List<Parfum> findByNomParfum(String nom);
	List<Parfum> findByNomParfumContains(String nom);

	@Query("select p from Parfum p where p.nomParfum like %:nom and p.prixParfum > :prix")
	List<Parfum> findByNomPrix(@Param("nom") String nom, @Param("prix") Double prix);

	@Query("select p from Parfum p where p.genre = ?1")
	List<Parfum> findByGenre(Genre genre);

	List<Parfum> findByGenreIdGenre(Long id);

	List<Parfum> findByOrderByNomParfumAsc();

	@Query("select p from Parfum p order by p.nomParfum ASC, p.prixParfum DESC")
	List<Parfum> trierParfumsNomsPrix();
}

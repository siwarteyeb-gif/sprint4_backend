package com.nadhem.produits.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.nadhem.produits.entities.Parfum;
import com.nadhem.produits.service.ParfumService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ParfumRESTController {

	@Autowired
	ParfumService parfumService;

	/** Diagnostic OAuth2 - vérifier les rôles extraits du token Keycloak */
	@RequestMapping(path = "/auth", method = RequestMethod.GET)
	public Authentication getAuth(Authentication auth) {
		return auth;
	}

	@RequestMapping(path = "all", method = RequestMethod.GET)
	public List<Parfum> getAllParfums() {
		return parfumService.getAllParfums();
	}

	@RequestMapping(value = "/getbyid/{id}", method = RequestMethod.GET)
	public Parfum getParfumById(@PathVariable("id") Long id) {
		return parfumService.getParfum(id);
	}

	@RequestMapping(value = "/addparf", method = RequestMethod.POST)
	public Parfum createParfum(@RequestBody Parfum parfum) {
		return parfumService.saveParfum(parfum);
	}

	@RequestMapping(value = "/updateparf", method = RequestMethod.PUT)
	public Parfum updateParfum(@RequestBody Parfum parfum) {
		return parfumService.updateParfum(parfum);
	}

	@RequestMapping(value = "/delparf/{id}", method = RequestMethod.DELETE)
	public void deleteParfum(@PathVariable("id") Long id) {
		parfumService.deleteParfumById(id);
	}

	@RequestMapping(value = "/parfsgenre/{idGenre}", method = RequestMethod.GET)
	public List<Parfum> getParfumsByGenreId(@PathVariable("idGenre") Long idGenre) {
		return parfumService.findByGenreIdGenre(idGenre);
	}
}

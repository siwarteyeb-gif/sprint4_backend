package com.nadhem.produits.security;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

/**
 * ╔══════════════════════════════════════════════════════════╗
 * ║           KeycloakRoleConverter - ATELIER 03             ║
 * ╚══════════════════════════════════════════════════════════╝
 *
 * POURQUOI CE CONVERTER ?
 * ───────────────────────
 * Keycloak met les rôles dans le JWT sous cette structure :
 *   {
 *     "realm_access": {
 *       "roles": ["USER", "ADMIN", "offline_access", ...]
 *     }
 *   }
 *
 * Par défaut, Spring Security ne lit PAS "realm_access.roles".
 * Il ne voit que les SCOPE_* (SCOPE_email, SCOPE_profile).
 * Résultat : tous les endpoints protégés par ADMIN/USER → 403 même avec token valide !
 *
 * Ce converter extrait les rôles de realm_access et les ajoute
 * aux authorities Spring Security.
 *
 * ──────────────────────────────────────────────────────────
 * TEST pour vérifier que ça marche :
 *
 *   GET http://localhost:8080/produits/api/auth
 *   Authorization: Bearer <token>
 *
 *   AVANT ce converter :
 *     "authorities": [ {"authority":"SCOPE_email"}, {"authority":"SCOPE_profile"} ]
 *
 *   APRÈS ce converter :
 *     "authorities": [ {"authority":"USER"}, {"authority":"SCOPE_email"}, {"authority":"SCOPE_profile"} ]
 * ──────────────────────────────────────────────────────────
 */
@Component
public class KeycloakRoleConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    // Converter par défaut Spring → extrait les SCOPE_* du JWT
    private final JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter =
            new JwtGrantedAuthoritiesConverter();

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {

        // 1. Lire "realm_access" depuis le JWT Keycloak
        Map<String, Object> realmAccess = (Map<String, Object>) jwt.getClaims().get("realm_access");

        if (realmAccess == null || realmAccess.isEmpty()) {
            return null;
        }

        // 2. Convertir chaque rôle en GrantedAuthority Spring Security
        Collection<GrantedAuthority> realmRoles = ((List<String>) realmAccess.get("roles"))
                .stream()
                .map(role -> new SimpleGrantedAuthority(role))
                .collect(Collectors.toList());

        // 3. Fusionner : rôles Keycloak + scopes OAuth2 (SCOPE_email, SCOPE_profile...)
        Collection<GrantedAuthority> authorities = Stream.concat(
                jwtGrantedAuthoritiesConverter.convert(jwt).stream(),
                realmRoles.stream()
        ).collect(Collectors.toSet());

        // 4. Retourner le token avec le username Keycloak comme principal
        return new JwtAuthenticationToken(
                jwt,
                authorities,
                jwt.getClaim("preferred_username")  // username = "nadhem" ou "admin"
        );
    }
}

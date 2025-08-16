package pl.lj.iap_project.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Collection;

public class RoleUtils {

    public static String getDashboardRedirectPath() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || auth.getAuthorities() == null) {
            return "/login";
        }

        Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();

        boolean isAdmin = authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean isManager = authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_MANAGER"));
        boolean isClient = authorities.stream().anyMatch(a -> a.getAuthority().equals("ROLE_CLIENT"));

        if (isAdmin) return "/dashboard-admin";
        if (isManager) return "/dashboard-manager";
        if (isClient) return "/dashboard";

        return "/login";
    }

    // Przydatne jeśli chcesz użyć logiki roli w innych miejscach
    public static boolean hasRole(String role) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals(role));
    }
}

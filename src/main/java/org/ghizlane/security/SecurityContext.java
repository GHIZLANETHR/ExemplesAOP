package org.ghizlane.security;

public class SecurityContext {

    private static String username;
    private static String password;
    private static String[] roles;

    public static void authenticate(
            String u,
            String p,
            String... r) {

        if ("root".equals(u) && "1234".equals(p)) {

            username = u;
            password = p;
            roles = r;

            System.out.println("Authentification réussie !");

        } else {
            throw new RuntimeException(
                    "Authentification échouée !"
            );
        }
    }

    public static boolean hasRole(String role) {

        if (roles == null) {
            return false;
        }

        for (String r : roles) {

            if (r.equals(role)) {
                return true;
            }
        }

        return false;
    }
}

package org.ghizlane.aspect;

public class AuditableImpl implements Auditable {

    @Override
    public void effectuerAudit() {

        System.out.println(
                "[AUDIT] Vérification du compte bancaire"
        );
    }
}

package mc;
// Bridge for mc.pk from package net.badlion.a: the simple name 'pk' there is
// bound to the same-package click-handler class net.badlion.a.pk, shadowing
// any import, so bpo.a(UUID) -> mc.pk is re-exported from package mc where
// 'pk' resolves to the entity class (whose public field 'o' is mc.adm).

public final class pkHelper {
   private pkHelper() {
   }

   public static pk a(bpo var0, java.util.UUID var1) {
      return var0.a(var1);
   }
}

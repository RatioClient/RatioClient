package net.badlion.a;
import mc.*;

public class EL<T extends EL<?>> extends Ab<T> {
   private final EC afc;

   public EL() {
      this("");
   }

   public EL(String var1) {
      this(var1, "", null, null);
   }

   public EL(String var1, String var2) {
      this(var1, var2, null, null);
   }

   public EL(net.badlion.clientcommon.util.cx<String> var1) {
      this("", var1);
   }

   public EL(net.badlion.clientcommon.util.cx<String> var1, net.badlion.clientcommon.util.cx<String> var2) {
      this("", "", var1, var2);
   }

   public EL(String var1, net.badlion.clientcommon.util.cx<String> var2) {
      this(var1, "", var2);
   }

   public EL(String var1, String var2, net.badlion.clientcommon.util.cx<String> var3) {
      this(var1, var2, var3, null);
   }

   public EL(String var1, String var2, net.badlion.clientcommon.util.cx<String> var3, net.badlion.clientcommon.util.cx<String> var4) {
      this.bT("transparent-input-field")
         .d(
            new zu[]{
               this.afc = new EC.a().cj(var1).v(var3).w(var4).b(EV.aff).DX().cf(var2).ce(true).bT("transparent-input-field-input"),
               ((AJ)((AJ)new AJ(gP.vP, gP.vQ, new EM(this)).bT("transparent-password-field-menu-eye")).bx(true)).a(Ae.a.BOTH)
            }
         );
   }

   public EL<T> cm(String var1) {
      this.afc.a(var1, true, false);
      return this;
   }

   public EC Ej() {
      return this.afc;
   }
}

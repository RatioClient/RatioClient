package net.badlion.a;
import mc.*;

public class zp extends Ab<zp> {
   private final Ah<?> CG;
   private final String ED;
   private zp.a VN;
   private String url;

   public zp(String var1, String var2, zp.a var3) {
      this(var1, var2, var3, null);
   }

   public zp(String var1, String var2, zp.a var3, String var4) {
      this.VN = var3;
      this.ED = var1;
      this.url = var4;
      this.bT("alert").d(new zu[]{this.CG = new Ah<Ah<?>>(var2).bT("alert-message")});
      if (var1 != null && !var1.isEmpty()) {
         this.bT(var1 + "-alert");
         this.CG.bT(var1 + "-alert-message");
      }

      this.AL();
      this.a(new Kc[]{Kc.CURSOR_TYPE, Kc.MOUSE_CLICK});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.url != null && this.H(var1, var2)) {
         db.minecraft.dI(this.url);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.url != null && this.H(var1, var2) ? gG.a.HAND : super.B(var1, var2);
   }

   public zp a(zp.a var1) {
      this.AK();
      this.VN = var1;
      this.AL();
      this.AM();
      return this;
   }

   public zp bR(String var1) {
      this.CG.ca(var1);
      return this;
   }

   public zp bS(String var1) {
      this.url = var1;
      return this;
   }

   public zp ao(float var1) {
      this.CG.aa(var1);
      if (this.CG.isRegistered()) {
         this.CG.bm(true);
      }

      return this;
   }

   private void AK() {
      this.bU("alert-" + this.VN.classSuffix);
      this.CG.bU("alert-message-" + this.VN.classSuffix);
      if (this.ED != null && !this.ED.isEmpty()) {
         this.bU(this.ED + "-alert-" + this.VN.classSuffix);
         this.CG.bU(this.ED + "-alert-message-" + this.VN.classSuffix);
      }
   }

   private void AL() {
      this.bT("alert-" + this.VN.classSuffix);
      this.CG.bT("alert-message-" + this.VN.classSuffix);
      if (this.ED != null && !this.ED.isEmpty()) {
         this.bT(this.ED + "-alert-" + this.VN.classSuffix);
         this.CG.bT(this.ED + "-alert-message-" + this.VN.classSuffix);
      }
   }

   private void AM() {
      this.nx();
      this.CG.nx();
   }

   public static enum a {
      SUCCESS("success"),
      INFO("info"),
      ERROR("error"),
      WARNING("warning");

      private final String classSuffix;

      private a(String var3) {
         this.classSuffix = var3;
      }
   }
}

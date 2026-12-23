package net.badlion.a;
import mc.*;

public final class gO {
   private String key;
   private String domain = "minecraft";
   private String tg;
   private boolean th = true;
   private boolean ti = true;
   private boolean tj = true;
   private boolean tk;
   private boolean tl;

   public gO oI() {
      this.key = null;
      this.domain = "minecraft";
      this.tg = null;
      this.th = true;
      this.ti = true;
      this.tj = true;
      this.tk = false;
      this.tl = false;
      return this;
   }

   public gO ap(String var1) {
      this.key = var1;
      return this;
   }

   public gO aq(String var1) {
      this.domain = var1;
      return this;
   }

   public gO ar(String var1) {
      this.tg = var1;
      return this;
   }

   public gO R(boolean var1) {
      this.th = var1;
      return this;
   }

   public gO S(boolean var1) {
      this.ti = var1;
      return this;
   }

   public gO T(boolean var1) {
      this.tj = var1;
      return this;
   }

   public gO U(boolean var1) {
      this.tk = var1;
      return this;
   }

   public gO V(boolean var1) {
      this.tl = var1;
      return this;
   }

   public gO oJ() {
      return this.U(true);
   }

   public gO oK() {
      return this.V(true);
   }

   public gO oL() {
      this.th = false;
      this.ti = false;
      this.tj = false;
      return this;
   }

   public gN oM() {
      return new gK(db.jl.a(this.oO(), this.domain, this.tg, this.th, this.ti, this.tj, this.tk, this.tl));
   }

   public gN oN() {
      return new gJ(this.oO(), this.domain, this.tg, this.th, this.ti, this.tj, this.tk, this.tl);
   }

   private String oO() {
      String var1 = this.key;
      return var1 == null ? db.jl.bAb() : this.key;
   }

   public static gO oP() {
      return new gO();
   }

   public static gO as(String var0) {
      return new gO().ar(var0);
   }

   public static gO b(String var0, String var1) {
      return new gO().ap(var0).ar(var1);
   }

   public static gO c(String var0, String var1, String var2) {
      return new gO().ap(var0).aq(var1).ar(var2);
   }
}

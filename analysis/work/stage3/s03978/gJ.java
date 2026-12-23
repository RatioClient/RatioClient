package net.badlion.a;
import mc.*;

public final class gJ extends net.badlion.clientcommon.util.aY<String> implements gN {
   private final String key;
   private final String domain;
   private final String tg;
   private final boolean th;
   private final boolean ti;
   private final boolean tj;
   private final boolean tk;
   private final boolean tl;

   public gJ(String var1, String var2, String var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      this.key = var1;
      this.domain = var2;
      this.tg = var3;
      this.th = var4;
      this.ti = var5;
      this.tj = var6;
      this.tk = var7;
      this.tl = var8;
   }

   protected String run() {
      return db.jl.a(this.key, this.domain, this.tg, this.th, this.ti, this.tj, this.tk, this.tl);
   }

   @Override
   public String nz() {
      return this.get();
   }
}

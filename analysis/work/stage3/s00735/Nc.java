package net.badlion.a;
import mc.*;

public class Nc {
   private final int id;
   private final Nc.b aAh;
   private final Nc.c aAi;
   private final Nc.a aAj;
   private final int aAk;

   Nc(int var1, Nc.b var2, Nc.c var3, Nc.a var4, int var5) {
      this.id = var1;
      this.aAh = var2;
      this.aAi = var3;
      this.aAj = var4;
      this.aAk = var5;
   }

   public int getId() {
      return this.id;
   }

   public Nc.b PZ() {
      return this.aAh;
   }

   public Nc.c Qa() {
      return this.aAi;
   }

   public int Qb() {
      return this.aAk;
   }

   public Nc.a Qc() {
      return this.aAj;
   }

   public static class a {
      public final int aAl;
      public final int aAm;

      public a() {
         this.aAl = 33071;
         this.aAm = 9728;
      }

      public a(int var1, int var2) {
         this.aAl = var1;
         this.aAm = var2;
      }
   }

   public static enum b {
      TEXTURE,
      BUFFER,
      BUFFER_MULTI_SAMPLE;
   }

   public static enum c {
      COLOR_FLOAT,
      COLOR,
      DEPTH,
      DEPTH_16,
      MC_DEPTH,
      STENCIL;
   }
}

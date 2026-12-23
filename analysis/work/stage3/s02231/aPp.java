package net.badlion.a;
import mc.*;

import java.util.UUID;

public class aPp implements VH {
   private final bdc cVh;

   public aPp(bdc var1) {
      this.cVh = var1;
   }

   @Override
   public int acY() {
      return this.cVh.c();
   }

   @Override
   public WJ acZ() {
      return new aQl(this.cVh.g());
   }

   @Override
   public UUID getId() {
      return this.cVh.a().getId();
   }

   @Override
   public String getName() {
      return this.cVh.a().getName();
   }

   public bdc bJo() {
      return this.cVh;
   }

   @Override
   public Xl YU() {
      eu var1 = this.cVh.k();
      return var1 == null ? null : new aQu(var1);
   }

   @Override
   public XV Zs() {
      return XV.fromMinecraftEnum(this.cVh.b());
   }

   @Override
   public String ada() {
      return this.cVh.getPlayerName();
   }
}

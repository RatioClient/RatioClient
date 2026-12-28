package net.badlion.a;
import mc.*;


import java.util.Collection;

public class nk extends ns {
   @Override
   public nm b(nc var1) {
      return this.c(var1);
   }
   @Override
   public Fo b(mR var1) {
      return this.c(var1);
   }

   private final ayS section;

   public nk(ayS var1) {
      this.section = var1;
   }

   @Override
   public String getDisplayName() {
      return this.section.getName();
   }

   @Override
   public Collection<Yv> sx() {
      return this.section.getFilters();
   }

   @Override
   public String getDescription() {
      return this.section.getDescription();
   }

   @Override
   public boolean isFavorite() {
      return this.section.isFavorite();
   }

   @Override
   public boolean isEnabled() {
      return false;
   }

   public nm c(nc var1) {
      return new nm(var1, this.section);
   }

   public Fo c(mR var1) {
      return new Fo(this.section);
   }
}

package net.badlion.a;
import mc.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class ayS {
   private final Set<String> coq = new HashSet<>();
   private final String name;
   private final String description;
   private final List<Yv> HA;
   private WJ iconTexture;
   private String iconTextureKey;

   ayS(String var1, String var2, Yv... var3) {
      this.name = var1;
      this.description = var2;
      this.HA = Arrays.asList(var3);
   }

   private void bnb() {
      if (this.iconTexture == null) {
         try {
            this.iconTexture = db.jd.dY(this.getIconPath());
            URL var1 = this.getClass().getResource("/assets/minecraft/" + this.iconTexture.ais());
            if (var1 != null) {
               this.iconTextureKey = db.jl.ad("mod-icon-" + this.getName(), this.iconTexture.ais());
            }
         } catch (Exception var2) {
         }
      }
   }

   private String getIconPath() {
      return "blc/textures/mod/menu/icon/" + this.name.replace(" ", "").toLowerCase(Locale.US) + ".png";
   }

   public boolean isFavorite() {
      for (Yq var2 : this.bnc()) {
         if (var2.isFavorite()) {
            return true;
         }
      }

      return false;
   }

   public void setFavorite(boolean var1) {
      for (Yq var3 : this.bnc()) {
         var3.setFavorite(var1);
      }
   }

   public void s(Yq var1) {
      this.coq.add(var1.getName());
   }

   public String getName() {
      return this.name;
   }

   public Collection<Yq> bnc() {
      ArrayList var1 = new ArrayList();

      for (String var3 : this.coq) {
         Yq var4 = db.getInstance().getWrapper().getActiveModProfile().getModFromName(var3);
         if (var4 != null) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public WJ getIconTexture() {
      this.bnb();
      return this.iconTexture;
   }

   public String getIconTextureKey() {
      this.bnb();
      return this.iconTextureKey;
   }

   public boolean bnd() {
      for (Yq var2 : this.bnc()) {
         if (var2.isForceAdded()) {
            return false;
         }
      }

      return true;
   }

   public void gQ(boolean var1) {
      for (Yq var3 : this.bnc()) {
         var3.setModAdded(var1);
      }
   }

   public boolean bne() {
      for (Yq var2 : this.bnc()) {
         if (var2.isModAdded()) {
            return true;
         }
      }

      return false;
   }

   public String getDescription() {
      return this.description;
   }

   public List<Yv> getFilters() {
      return this.HA;
   }

   public void disable() {
      for (Yq var2 : this.bnc()) {
         var2.setEnabled(false);
      }
   }

   @Override
   public String toString() {
      return "ModSection(name=" + this.name + ")";
   }
}

package net.badlion.clientcommon.util;
import mc.*;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import net.badlion.a.Yq;
import net.badlion.a.aBN;
import net.badlion.a.db;

@aBN
public class bn {
   private final LinkedList<bo> categories = new LinkedList<>();

   public bn() {
      this.categories.add(new bo("Favorites"));
      this.categories.add(new bo("Default"));
   }

   public LinkedList<bo> bCi() {
      this.bCn();
      this.bCm();
      this.bCl();
      return this.categories;
   }

   public bo mw(String var1) {
      bo var2 = this.mx(var1);
      if (var2 == null) {
         var2 = new bo(var1);
         this.categories.add(var2);
         return var2;
      } else {
         return null;
      }
   }

   public void a(bo var1, String var2) {
      var1.setName(var2);
   }

   public void f(bo var1) {
      this.categories.remove(var1);
      this.bCj().bCo().addAll(var1.bCo());
   }

   private bo mx(String var1) {
      for (bo var3 : this.categories) {
         if (var3.bCo().contains(var1)) {
            return var3;
         }
      }

      return null;
   }

   public bo bCj() {
      for (bo var2 : this.categories) {
         if ("Default".equals(var2.getName())) {
            return var2;
         }
      }

      bo var3 = new bo("Default");
      this.categories.add(var3);
      return var3;
   }

   public bo bCk() {
      for (bo var2 : this.categories) {
         if ("Favorites".equals(var2.getName())) {
            return var2;
         }
      }

      bo var3 = new bo("Favorites");
      this.categories.addFirst(var3);
      return var3;
   }

   private void bCl() {
      bo var1 = this.bCj();

      for (Yq var3 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (var3.isShowInModslist()) {
            bo var4 = this.mx(var3.getName());
            if (var4 == null) {
               var1.a(var3, true);
            }
         }
      }
   }

   private void bCm() {
      bo var1 = this.bCk();

      for (Yq var3 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (var3.isShowInModslist() && var3.isFavorite()) {
            bo var4 = this.mx(var3.getName());
            if (var4 != null && var4.getName().equals("Default")) {
               var4.w(var3);
               var1.a(var3, true);
            }
         }
      }
   }

   private void bCn() {
      HashSet var1 = new HashSet();
      Iterator var2 = this.categories.iterator();

      while (var2.hasNext()) {
         bo var3 = (bo)var2.next();
         if (!var1.add(var3.getName())) {
            var2.remove();
         }
      }

      HashSet var8 = new HashSet();

      for (bo var5 : this.categories) {
         Iterator var6 = var5.bCo().iterator();

         while (var6.hasNext()) {
            String var7 = (String)var6.next();
            if (!var8.add(var7)) {
               var6.remove();
            }
         }
      }
   }

   public bo my(String var1) {
      for (bo var3 : this.categories) {
         if (var3.getName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }
}

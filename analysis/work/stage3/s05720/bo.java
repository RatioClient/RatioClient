package net.badlion.clientcommon.util;
import mc.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.Yq;
import net.badlion.a.aBN;
import net.badlion.a.db;

@aBN
public class bo {
   private String name;
   private final LinkedList<String> mods;
   private Boolean open;

   public bo(String var1) {
      this(var1, new LinkedList<>());
   }

   public bo(String var1, LinkedList<String> var2) {
      this.name = var1;
      this.mods = var2;
   }

   public String getName() {
      return this.name;
   }

   public List<String> bCo() {
      return this.mods;
   }

   public List<Yq> bCp() {
      ArrayList var1 = new ArrayList();

      for (String var3 : this.mods) {
         Yq var4 = db.getInstance().getWrapper().getActiveModProfile().getModFromNameExact(var3);
         if (var4 != null) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public void u(Yq var1) {
      this.mods.addFirst(var1.getName());
   }

   public void s(Yq var1) {
      this.a(var1, false);
   }

   public void a(int var1, Yq var2) {
      this.mods.add(var1, var2.getName());
   }

   public void a(Yq var1, boolean var2) {
      String var3 = var1.getName().toLowerCase(Locale.ROOT);
      if (var2) {
         int var4 = 0;

         for (String var6 : this.mods) {
            if (var3.compareTo(var6.toLowerCase(Locale.ROOT)) < 0) {
               break;
            }

            var4++;
         }

         this.mods.add(var4, var1.getName());
      } else {
         this.mods.add(var1.getName());
      }
   }

   public int v(Yq var1) {
      return this.mods.indexOf(var1.getName());
   }

   public void w(Yq var1) {
      this.mods.remove(var1.getName());
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public boolean isOpen() {
      if (this.open == null) {
         this.open = true;
      }

      return this.open;
   }

   public void bX(boolean var1) {
      this.open = var1;
   }
}

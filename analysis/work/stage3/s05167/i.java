package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Ve;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akh;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fo;
import net.badlion.clientcommon.util.ab;
import org.jetbrains.annotations.NotNull;

public class i extends aiP {
   private static final Pattern bkj = Pattern.compile("(?:§5§o)?§8Cooldown: (?:§r)?§a(?<cooldown>[0-9]+)s(?:§r)?");
   private static final Pattern bkk = Pattern.compile("(?:§5§o)?§8([0-9]+) Second Cooldown(?:§r)?");
   public static final Pattern bkl = Pattern.compile("(?:§5§o)?§6Item Ability: ([A-Za-z ]+) §e§l[A-Z ]+(?:§r)?");
   private final Set<akh> bkm;
   private final Map<String, Long> bkn;
   private final transient List<Long> bko = new ArrayList<>();
   private final transient List<Long> bkp = new ArrayList<>();
   private transient long bkq = -1L;
   private transient long bkr = -1L;
   @aiG
   private final ajZ.a bks = new ajZ.a()
      .aHW()
      .a(() -> aiP.getSkyblockAddons().blockZapperBuilderRulerTimer.isTrue())
      .b(Pattern.compile("Zapped \\d+ blocks! UNDO"))
      .aHW()
      .a((var1, var2) -> {
         this.bko.add(System.currentTimeMillis());
         this.aEH();
         if (this.bko.size() == 20) {
            ais.bha.a(u.b.ITEM_FATIGUE, System.currentTimeMillis());
            Xl var3 = ab.a(LC.b("Block zapper on cooldown! Go to hub and wait ~8s for it to be off cooldown."), WY.RED);
            db.minecraft.UP().f(var3);
            this.bkq = this.bko.get(0) + 480000L;
         }
      });
   @aiG
   private final ajZ.a bkt = new ajZ.a()
      .aHW()
      .a(() -> aiP.getSkyblockAddons().blockZapperBuilderRulerTimer.isTrue())
      .b(Pattern.compile("You removed \\d+ blocks?! UNDO"))
      .aHW()
      .a((var1, var2) -> {
         this.bkp.add(System.currentTimeMillis());
         this.aEH();
         if (this.bkp.size() == 20) {
            ais.bha.a(u.b.ITEM_FATIGUE, System.currentTimeMillis());
            Xl var3 = ab.a(LC.b("Builders ruler on cooldown! Go to hub and wait ~8s for it to be off cooldown."), WY.RED);
            db.minecraft.UP().f(var3);
            this.bkr = this.bkp.get(0) + 120000L;
         }
      });

   public i() {
      this.bkm = new HashSet<>();
      this.bkn = new HashMap<>();
   }

   void B(@NotNull Vg var1) {
      if (!var1.isEmpty() && var1.aaG()) {
         Ve var2 = var1.kC();
         String var3 = var1.getDisplayName();
         int var4 = this.D(var1);
         if (var4 != -1) {
            String var5 = this.E(var1);
            akh var6 = this.a(var2, var3);
            if (!var2.aan() && var5 == null) {
               return;
            }

            if (var6 != null) {
               if (var6.aIl() == 1.0) {
                  var6.aIj();
               }
            } else {
               this.bkm.add(new akh(var2, var3, var4));
            }
         }
      }
   }

   public void x(String var1, int var2) {
      if (!this.bkn.containsKey(var1)) {
         this.bkn.put(var1, System.currentTimeMillis() + var2 * 1000L);
      }
   }

   public void y(String var1, int var2) {
      this.bkn.put(var1, System.currentTimeMillis() + var2 * 1000L);
   }

   public long gF(String var1) {
      Long var2 = this.bkn.get(var1);
      if (var2 == null) {
         return 0L;
      } else {
         long var3 = var2 - System.currentTimeMillis();
         if (var3 <= 0L) {
            this.bkn.remove(var1);
            return 0L;
         } else {
            return var3;
         }
      }
   }

   public double C(Vg var1) {
      if (var1 != null) {
         Iterator var2 = this.bkm.iterator();

         while (var2.hasNext()) {
            akh var3 = (akh)var2.next();
            double var4 = var3.aIl();
            if (var4 == 1.0) {
               var2.remove();
            } else if (var3.kC().a(var1.kC()) && var3.aaF().equals(var1.getDisplayName())) {
               return var4;
            }
         }
      }

      return -1.0;
   }

   akh gG(String var1) {
      Iterator var2 = this.bkm.iterator();

      while (var2.hasNext()) {
         akh var3 = (akh)var2.next();
         double var4 = var3.aIl();
         if (var4 == 1.0) {
            var2.remove();
         } else if (var3.aaF().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   private int D(Vg var1) {
      for (String var3 : var1.dB(false)) {
         Matcher var4 = bkj.matcher(var3);
         if (var4.find()) {
            try {
               return Integer.parseInt(var4.group("cooldown"));
            } catch (NumberFormatException var6) {
            }
         } else {
            var4 = bkk.matcher(var3);
            if (var4.find()) {
               try {
                  return Integer.parseInt(var4.group(1));
               } catch (NumberFormatException var7) {
               }
            }
         }
      }

      return -1;
   }

   private String E(Vg var1) {
      for (String var3 : var1.dB(false)) {
         Matcher var4 = bkl.matcher(var3);
         if (var4.find()) {
            try {
               return var4.group(1);
            } catch (NumberFormatException var6) {
            }
         }
      }

      return null;
   }

   private akh a(Ve var1, String var2) {
      for (akh var4 : this.bkm) {
         if (var4.kC().a(var1) && var4.aaF().equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   private void aEH() {
      long var1 = System.currentTimeMillis();

      while (!this.bko.isEmpty() && this.bko.get(0) < var1 - 480000L) {
         this.bko.remove(0);
      }

      while (!this.bkp.isEmpty() && this.bkp.get(0) < var1 - 120000L) {
         this.bkp.remove(0);
      }
   }

   @aiG
   private void b(fo var1) {
      if (var1.lb()) {
         if (!db.getInstance().getActiveModProfile().getSkyblockAddons().blockZapperBuilderRulerTimer.isFalse()) {
            if (this.bko.size() == 20) {
               this.bkq = System.currentTimeMillis() + 8000L;
            }

            if (this.bkp.size() == 20) {
               this.bkr = System.currentTimeMillis() + 8000L;
            }

            this.bko.clear();
            this.bkp.clear();
         }
      }
   }

   @aiG
   private void e(fT var1) {
      if (!db.getInstance().getActiveModProfile().getSkyblockAddons().blockZapperBuilderRulerTimer.isFalse()) {
         if (this.bkq != -1L && System.currentTimeMillis() > this.bkq) {
            this.bkq = -1L;
            UP var2 = db.minecraft.UP();
            if (var2 != null) {
               ais.bha.a(u.b.ITEM_NO_FATIGUE, System.currentTimeMillis());
               Xl var3 = ab.a(LC.b("Block zapper no longer on cooldown!"), WY.RED);
               var2.f(var3);
            }
         }

         if (this.bkr != -1L && System.currentTimeMillis() > this.bkr) {
            this.bkr = -1L;
            UP var4 = db.minecraft.UP();
            if (var4 != null) {
               ais.bha.a(u.b.ITEM_NO_FATIGUE, System.currentTimeMillis());
               Xl var5 = ab.a(LC.b("Builders ruler no longer on cooldown!"), WY.RED);
               var4.f(var5);
            }
         }
      }
   }
}

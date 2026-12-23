package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class afz {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.afz.class);
   private static final Pattern bbI = Pattern.compile("^[a-zA-Z0-9_-]{3,16}$");
   private Yc bbJ;
   private final HashMap<String, afy> bbK = new HashMap<>();
   private final HashMap<Integer, afA> bbL = new HashMap<>();

   public void atP() {
      Yc var1 = db.minecraft.kA();
      if (this.bbJ != var1) {
         this.bbJ = var1;
         this.bbK.clear();
         this.bbL.clear();
      }

      if (var1 != null) {
         for (UP var3 : var1.ang()) {
            if (var3.YR() == 10) {
               long var4 = System.currentTimeMillis();
               if (this.bbK.containsKey(var3.getName())) {
                  long var6 = var4 - this.bbK.get(var3.getName()).axB();
                  if (var6 >= 15000L) {
                     this.bbK.remove(var3.getName());
                     return;
                  }
               }
            }
         }
      }
   }

   public void a(eV var1) {
      UI var2 = var1.kw();
      if (var2.WB()) {
         List var3 = db.minecraft.kA().ang();
         if (var3 == null) {
            return;
         }

         double var4 = -1.0;
         UP var6 = null;

         for (UP var8 : var3) {
            double var9 = var2.f(var8);
            if (var9 <= 30.0 && (var4 == -1.0 || var9 < var4)) {
               var4 = var9;
               var6 = var8;
            }
         }

         if (var6 != null && !this.bbL.containsKey(var2.Wy())) {
            this.bbL.put(var2.Wy(), new afA(var2.lO(), var2.lP(), var2.lQ(), var6));
         }
      }
   }

   public void a(fx var1) {
      UI var2 = var1.lu();
      if (var2 instanceof UP) {
         UP var3 = (UP)var2;
         this.a(db.minecraft.UP(), var3, afB.MELEE);
      }
   }

   public void p(UI var1) {
      if (this.bbL.containsKey(var1.Wy())) {
         UP var2 = null;
         double var3 = 0.0;

         for (UP var6 : db.minecraft.kA().ang()) {
            if (!var6.getName().equals(db.minecraft.UP().getName())
               && var1.XC().B(var1.Xh(), var1.Xi(), var1.Xj()).C(1.0, 1.0, 1.0).b(var6.XC().C(0.3, 0.3, 0.3))) {
               double var7 = var1.f(var6);
               if (!(var7 >= var3) || var3 == 0.0) {
                  var2 = var6;
                  var3 = var7;
               }
            }
         }

         if (var2 != null) {
            afA var9 = this.bbL.get(var1.Wy());
            if (var9.axD() != null && var9.axD().Wy() == db.minecraft.UP().Wy()) {
               this.a(this.bbL.get(var1.Wy()).axD(), var2, afB.THROWABLE);
            }
         }

         this.bbL.remove(var1.Wy());
      }
   }

   public void c(eO var1) {
      String var2 = var1.kE().ajo();
      String var3 = WY.getTextWithoutFormattingCodes(this.axC());
      if (!var3.isEmpty() && var2.split(" ").length != 0) {
         afC var4 = afx.axz().axx();
         if (var4.getEnabled().isTrue()) {
            Matcher var5 = Pattern.compile("(?<!\\S)([a-zA-Z0-9_-]{3,16})(?!\\S).*?killed|slain by.*?(?<!\\S).*?(" + var3 + ").*?(?!\\S)").matcher(var2);
            if (var5.find()) {
               String var6 = var5.group(1);
               if (var6 != null) {
                  afy var7 = this.bbK.remove(var6);
                  if (var7 != null) {
                     try {
                        afx.axz().a(afB.PLAYER_KILL);
                     } catch (Exception var11) {
                        LOGGER.throwing(var11);
                     }

                     return;
                  }
               }
            }
         }

         String var13 = "(\\w{1,16}).+ (by|of|to|for|with) (" + var3 + ")";
         Matcher var14 = Pattern.compile(var13).matcher(var2);
         Matcher var15 = bbI.matcher(var2.split(" ")[0]);
         if (var15.matches() && var14.find()) {
            String var8 = var14.group(1);
            if (!var8.equals(var3)) {
               try {
                  afy var9 = this.bbK.get(var8);
                  if (var9 == null) {
                     return;
                  }

                  afB var10 = var9.axA();
                  afx.axz().a(var10);
               } catch (Exception var12) {
                  LOGGER.throwing(var12);
               }
            }
         }
      }
   }

   public void a(fU var1) {
      Xl var2 = var1.kE();
      if (var2 != null) {
         if (!afx.axz().axy().getEnabled().isFalse()) {
            aKv var3 = db.getInstance().getActiveModProfile().getHypixelDetector();
            if (var3.atA()) {
               aKv.b var4 = var3.bEb();
               if (var4 != null && "bedwars".equalsIgnoreCase(var4.bEk()) && var4.beL() != null) {
                  String var5 = var2.ajq();
                  if (var5.contains("§6§lVICTORY!")) {
                     try {
                        afx.axz().a(afB.BEDWARS_WIN);
                     } catch (Exception var7) {
                        LOGGER.throwing(var7);
                     }
                  }
               }
            }
         }
      }
   }

   public void a(UP var1, UP var2, afB var3) {
      UP var4 = db.minecraft.UP();
      String var5 = WY.getTextWithoutFormattingCodes(var2.getName());
      if (var2.Wy() != var4.Wy()) {
         if (this.bbK.containsKey(var2.getName())) {
            if (var1.Wy() != var4.Wy()) {
               this.bbK.remove(var5);
            } else {
               this.bbK.put(var5, new afy(var3));
            }
         } else if (var1.Wy() == var4.Wy()) {
            this.bbK.put(var5, new afy(var3));
         }
      }
   }

   private String axC() {
      VF var1 = db.minecraft.UY();
      UP var2 = db.minecraft.UP();
      if (var1 == null) {
         return var2 == null ? "" : var2.getName();
      } else {
         List var3 = var1.acT();
         if (var3 == null) {
            return "";
         } else {
            for (VH var5 : var3) {
               if (var5.getId() != null && db.minecraft.lT().getPlayerUUID().equals(var5.getId())) {
                  return var5.getName();
               }
            }

            return var2 == null ? "" : var2.getName();
         }
      }
   }
}

package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WT;
import net.badlion.a.WY;
import net.badlion.a.Wx;
import net.badlion.a.Wy;
import net.badlion.a.XU;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aKv;
import net.badlion.a.ayT;
import net.badlion.a.fG;
import net.badlion.a.fj;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class w extends Ys {
   private static final XU[] bZD = new XU[]{XU.RED, XU.BLUE, XU.LIME, XU.YELLOW, XU.LIGHT_BLUE, XU.WHITE, XU.PINK, XU.GRAY};
   private static final Logger LOGGER = LogManager.getLogger(w.class);
   private static final Map<String, w.a> bZE = new HashMap<>();
   private final transient Map<WT, XU> bZF = new ConcurrentHashMap<>();
   private transient String bZG;
   private transient boolean bZH;
   @aBX(
      bpW = "4.0"
   )
   @aBP
   private XU practiceColor = XU.CYAN;

   public w() {
      super(LC.cW("Bed Colors"), LC.cW("Changes bed colors depending on teams"), false, Yv.HYPIXEL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(128, 128);
      this.names.addAll(Arrays.asList("Hypixel", "Colored Beds"));
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cos);
   }

   @Override
   public void init() {
      super.init();
      aTL();
      this.registerEvent(net.badlion.clientcommon.event.a.SCORE_BOARD_UPDATE_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.COLOR)
         .a(
            new Ze<>(
               LC.b("Practice Color"),
               this.practiceColor,
               bZD,
               var1x -> this.practiceColor = var1x,
               var0 -> var0.getName().toUpperCase(Locale.ROOT).replace("_", " ")
            )
         );
      return var3.r(this);
   }

   @Override
   public void reset() {
      this.practiceColor = XU.CYAN;
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fG) {
         fG var2 = (fG)var1;
         Wy var3 = var2.ly();
         Wx var4 = var3.dr(1);
         if (var4 == null) {
            this.bZH = false;
            Wx var10 = var3.es("BForeboard");
            if (var10 != null) {
               String var6 = WY.getTextWithoutFormattingCodes(var10.getDisplayName());
               this.bZH = var6.equals("BED WARS PRACTICE");
            }

            return;
         }

         String var5 = WY.getTextWithoutFormattingCodes(var4.getDisplayName());
         this.bZH = var5.equals("BED WARS");
      }

      if (var1 instanceof fj) {
         fj var7 = (fj)var1;
         aKv.b var8 = var7.kQ();
         if (var8 == null || !Objects.equals("BEDWARS", var8.bEk())) {
            this.bZG = null;
            return;
         }

         String var9 = var8.beL();
         if (var9 == null) {
            return;
         }

         this.bZG = var9.toLowerCase(Locale.ROOT);
      }

      super.onEvent(var1);
   }

   public boolean gi(boolean var1) {
      return this.bZH && var1 && this.isEnabled();
   }

   @Nullable
   public XU a(WT var1) {
      if ("practice".equals(this.bZG)) {
         return this.practiceColor;
      } else {
         w.a var2 = bZE.get(this.bZG);
         if (var2 == null) {
            return null;
         } else {
            XU var3 = var2.bZI.get(var1);
            if (var3 == null) {
               return null;
            } else {
               this.bZF.put(var1, var3);
               return var3;
            }
         }
      }
   }

   @Nullable
   public XU a(boolean var1, int var2, int var3) {
      return !this.isEnabled() && this.bZG != null && var1 ? this.bZF.get(new WT(var2 >> 4, var3 >> 4)) : null;
   }

   private static void aTL() {
      if (bZE.isEmpty()) {
         net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/bedwarsbedsv2.json", var0 -> {
            if (!var0.isSuccess()) {
               LOGGER.error("[BedwarsBeds] Loading data response is null: {}", var0.bAr());
            } else {
               w.b[] var1 = (w.b[])net.badlion.a.db.iQ.fromJson(var0.getContent(), w.b[].class);

               for (w.b var5 : var1) {
                  w.a var6 = new w.a(null);
                  byte var7 = 0;
                  byte var8 = 0;
                  a(var5, var8, var6, var7);

                  for (String var10 : var5.bZJ) {
                     bZE.put(var10.toLowerCase(Locale.ROOT), var6);
                  }
               }

               LOGGER.info("[BedwarsBeds] Loaded data {}", bZE.size());
            }
         });
      }
   }

   private static void a(w.b var0, int var1, w.a var2, int var3) {
      while (var1 < var0.bZK.size()) {
         int var4 = 2;
         Object var5 = var0.bZK.get(var1);
         if (var5 instanceof String) {
            var1++;
            var4 = Integer.parseInt((String)var5);
         }

         for (int var6 = var1; var6 < var1 + var4; var6 += 2) {
            Object var7 = var0.bZK.get(var6);
            Object var8 = var0.bZK.get(var6 + 1);
            if (var7 instanceof Double && var8 instanceof Double) {
               int var9 = ((Double)var7).intValue();
               int var10 = ((Double)var8).intValue();
               var2.bZI.put(new WT(var9, var10), bZD[var3]);
            }
         }

         var1 += var4;
         var3++;
      }
   }

   private static class a {
      private final Map<WT, XU> bZI = new HashMap<>();

      private a() {
      }
   }

   private static class b {
      @SerializedName("map")
      private final List<String> bZJ = new ArrayList<>();
      @SerializedName("c")
      private final List<Object> bZK = new ArrayList<>();
   }
}

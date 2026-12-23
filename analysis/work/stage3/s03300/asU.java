package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class asU extends net.badlion.clientcommon.mods.render.bF {
   @aBP
   private final Map<String, Map<String, Integer>> deathTypesCountPerWorld = new HashMap<>();
   private final transient auh aUF;
   private final transient Map<String, MutableInt> bYh = new HashMap<>();
   private final transient MutableInt bYi = new MutableInt(-1);
   private final transient MutableInt bYj = new MutableInt(-1);
   private transient String bYk = "";

   public asU() {
      super("SurvivalDeathCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 300.0F, 100.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public void init() {
      this.aqX();
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         String var2 = db.minecraft.VK();
         if (var2 == null) {
            return;
         }

         if (!this.bYk.equals(var2)) {
            this.bYk = var2;
            this.aqX();
         }

         Object var3 = this.deathTypesCountPerWorld.get(var2);
         if (this.deathTypesCountPerWorld.get(var2) == null) {
            this.deathTypesCountPerWorld.put(var2, (Map<String, Integer>)(var3 = new HashMap()));
         }

         asQ var4 = db.getInstance().getWrapper().getActiveModProfile().getSurvival();
         boolean var5 = this.graphicModeSettings.iG().booleanValue();
         boolean var6 = this.graphicModeSettings.jp().booleanValue();
         this.aDY();
         int var8 = var5 ? 1 : 2;
         int var9 = var8;
         int var10 = var5 ? 11 : 10;
         int var11 = this.ayg();
         int var12 = this.ayf();
         this.aUF.c(0.0F, 0.0F, var11, var12, this.graphicModeSettings.jg());
         this.a(this.bYi, var8, var8, LC.b("{0}Death Counts:", WY.BOLD), var5, var6, var4.bbz());
         if (!var3.isEmpty() && !db.getInstance().fD().isOpen()) {
            for (Entry var14 : var3.entrySet()) {
               var9 += var10;
               String var7 = " " + (String)var14.getKey() + ": " + var14.getValue();
               MutableInt var15 = this.bYh.get(var14.getKey());
               if (var15 == null) {
                  this.bYh.put((String)var14.getKey(), var15 = new MutableInt(-1));
               }

               this.a(var15, var8, var9, var7, var5, var6, var4.bbA());
            }
         } else {
            var9 = var8 + var10;
            this.a(this.bYj, var8, var9, LC.b("{0}None", WY.RED + " "), var5, var6, new aCN(-1));
         }

         this.aDZ();
      }

      super.onEvent(var1);
   }

   public Map<String, Map<String, Integer>> bbO() {
      return this.deathTypesCountPerWorld;
   }

   @Override
   public boolean isEnabled() {
      asQ var1 = db.getInstance().getWrapper().getActiveModProfile().getSurvival();
      return var1.a(asV.DEATH_COUNTER);
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getSurvival();
   }

   public void aqX() {
      String var1 = db.minecraft.VK();
      if (var1 != null) {
         Map var2 = this.deathTypesCountPerWorld.get(var1);
         int var3 = 100;
         int var4 = 1 + (var2 != null ? var2.size() : 0);
         var3 += 10 * var4;
         double var5 = this.getScaleX();
         this.aDS().setSize(300.0F, var3);
         f var7 = this.mz();
         if (var7 != null) {
            if (var7 instanceof i) {
               gy.a((i)var7);
               var7 = this.mz();
            }

            var7.setSize((float)(300.0 * var5), (float)(var3 * var5));
         }
      }
   }
}

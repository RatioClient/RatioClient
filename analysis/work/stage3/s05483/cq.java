package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Arrays;
import net.badlion.a.LC;
import net.badlion.a.WM;
import net.badlion.a.Wf;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.ayT;
import net.badlion.clientcommon.event.Event;

public class cq extends Ys {
   public transient boolean cdL = false;
   private transient boolean aRL;

   public cq() {
      super(LC.cW("Shinypots"), LC.cW("Highlight potions in your inventory"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(97, 91);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991179-ShinyPots-Mod");
      this.names.addAll(Arrays.asList("Glowing Pots", "Enchanted Potions"));
      this.forceNoLiteIcon = true;
      this.hasModOptions = false;
      this.setSection(ayT.cot);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME_PRE);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME_POST);
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
      if (var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME_PRE) {
         this.aRL = true;
      }

      if (var1.getEventType() == net.badlion.clientcommon.event.a.RENDER_GAME_POST) {
         this.aRL = false;
      }
   }

   public boolean apN() {
      if (!this.isEnabled()) {
         return false;
      } else if (!this.aRL) {
         return true;
      } else {
         net.badlion.a.db.minecraft.UM().q(net.badlion.a.db.jd.dY("blc/textures/enchanted_item_glint.png"));
         int var1 = net.badlion.a.db.getInstance().getActiveModProfile().getEnchantGlint().getGlintColor().brc();
         net.badlion.a.db.iW.dM(false);
         net.badlion.a.db.iW.adW();
         net.badlion.a.db.iW.adZ();
         net.badlion.a.db.iW.aW(768, 1);
         net.badlion.clientcommon.util.aF.matrixMode(5890, false);
         net.badlion.clientcommon.util.aF.glPushMatrix(false);
         net.badlion.clientcommon.util.aF.glScalef(8.0F, 8.0F, 8.0F, false);
         float var2 = (float)(net.badlion.a.db.minecraft.Vd() % 3000L) / 3000.0F / 8.0F;
         net.badlion.clientcommon.util.aF.glTranslatef(var2, 0.0F, 0.0F, false);
         net.badlion.clientcommon.util.aF.glRotatef(-50.0F, 0.0F, 0.0F, 1.0F, false);
         this.hb(var1);
         net.badlion.clientcommon.util.aF.glPopMatrix(false);
         net.badlion.clientcommon.util.aF.glPushMatrix(false);
         net.badlion.clientcommon.util.aF.glScalef(8.0F, 8.0F, 8.0F, false);
         float var3 = (float)(net.badlion.a.db.minecraft.Vd() % 4873L) / 4873.0F / 8.0F;
         net.badlion.clientcommon.util.aF.glTranslatef(-var3, 0.0F, 0.0F, false);
         net.badlion.clientcommon.util.aF.glRotatef(10.0F, 0.0F, 0.0F, 1.0F, false);
         this.hb(var1);
         net.badlion.clientcommon.util.aF.glPopMatrix(false);
         net.badlion.clientcommon.util.aF.matrixMode(5888, false);
         net.badlion.a.db.iW.aW(770, 771);
         net.badlion.a.db.iW.adV();
         net.badlion.a.db.iW.dM(true);
         net.badlion.a.db.minecraft.UM().q(net.badlion.a.db.jd.dY("textures/atlas/blocks.png"));
         return true;
      }
   }

   public void hb(int var1) {
      WM var2 = net.badlion.a.db.minecraft.dG("minecraft:items/potion_overlay");
      WM var3 = net.badlion.a.db.minecraft.dG("minecraft:items/potion_bottle_splash");
      Wf var4 = net.badlion.a.db.ja;
      var4.a(7, Wf.a.POSITION_TEX_COLOR);
      var4.A(0.0, 1.0, 1.0).b(var3.aiC(), var3.aiE()).dj(var1).endVertex();
      var4.A(0.0, 0.0, 1.0).b(var3.aiC(), var3.aiF()).dj(var1).endVertex();
      var4.A(1.0, 0.0, 1.0).b(var3.aiD(), var3.aiF()).dj(var1).endVertex();
      var4.A(1.0, 1.0, 1.0).b(var3.aiD(), var3.aiE()).dj(var1).endVertex();
      var4.A(0.0, 1.0, 1.0).b(var2.aiC(), var2.aiE()).dj(var1).endVertex();
      var4.A(0.0, 0.0, 1.0).b(var2.aiC(), var2.aiF()).dj(var1).endVertex();
      var4.A(1.0, 0.0, 1.0).b(var2.aiD(), var2.aiF()).dj(var1).endVertex();
      var4.A(1.0, 1.0, 1.0).b(var2.aiD(), var2.aiE()).dj(var1).endVertex();
      var4.RH();
   }
}

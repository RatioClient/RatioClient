package net.badlion.clientcommon.util;
import mc.*;

import com.google.gson.JsonObject;
import net.badlion.a.Ec;
import net.badlion.a.LC;
import net.badlion.a.No;
import net.badlion.a.WJ;
import net.badlion.a.Wf;
import net.badlion.a.Xv;
import net.badlion.a.db;
import net.badlion.a.gG;
import net.badlion.a.hL;
import net.badlion.clientcommon.main.Launch;

public class bf {
   public static final boolean hP = Launch.BADLION_UUID != null && Launch.BADLION_UUID.getLeastSignificantBits() % 2L != 0L;
   private final WJ cGD;
   private int x;
   private int y;
   private int width;
   private int height;
   private final String cGE = LC.b("Start typing to search...");
   private final String cGF = LC.b("Search...");
   private String text = "";
   private boolean focused = false;

   public bf(int var1, int var2, int var3, int var4) {
      this.cGD = db.jd.dY("textures/gui/container/creative_inventory/tab_item_search.png");
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }

   public void render(int var1, int var2) {
      db.iY.f(this.x - 1, this.y - 1, this.x + this.width + 1, this.y + this.height + 1, -16777216);
      Wf var3 = db.ja;
      boolean var4 = this.cb(var1, var2);
      if (var4) {
         db.getInstance().fE().b(gG.a.EDIT_TEXT);
      }

      float var5 = var4 ? 1.0F : 0.65F;
      db.iW.color(var5, var5, var5, 1.0F);
      db.minecraft.UM().q(this.cGD);
      var3.a(7, Wf.a.POSITION_TEX);
      var3.A(this.x + 1, this.y, 0.0).b(0.31640625, 0.015625).endVertex();
      var3.A(this.x - 1 + this.width, this.y, 0.0).b(0.66015625, 0.015625).endVertex();
      var3.A(this.x - 1 + this.width, this.y + this.height, 0.0).b(0.66015625, 0.0625).endVertex();
      var3.A(this.x + 1, this.y + this.height, 0.0).b(0.31640625, 0.0625).endVertex();
      var3.A(this.x, this.y, 0.0).b(0.3125, 0.015625).endVertex();
      var3.A(this.x + 1, this.y, 0.0).b(0.3125, 0.015625).endVertex();
      var3.A(this.x + 1, this.y + this.height, 0.0).b(0.3125, 0.0625).endVertex();
      var3.A(this.x, this.y + this.height, 0.0).b(0.3125, 0.0625).endVertex();
      var3.A(this.x + this.width - 1, this.y, 0.0).b(0.66015625, 0.015625).endVertex();
      var3.A(this.x + this.width, this.y, 0.0).b(0.6640625, 0.015625).endVertex();
      var3.A(this.x + this.width, this.y + this.height, 0.0).b(0.6640625, 0.0625).endVertex();
      var3.A(this.x + this.width - 1, this.y + this.height, 0.0).b(0.66015625, 0.0625).endVertex();
      var3.RH();

      try {
         float var6 = (float)db.minecraft.UH() / db.minecraft.UJ();
         float var7 = (float)db.minecraft.UI() / db.minecraft.UK();
         cc.V((int)(this.x * var6), (int)(this.y * var7), (int)((this.width - 2) * var6), (int)(this.height * var7));
         if (this.text.isEmpty()) {
            db.minecraft.UO().c(this.focused ? this.cGE : this.cGF, this.x + 3, this.y + 6, var4 ? -120 : -2236963, false);
         } else {
            db.minecraft.UO().c(this.text, this.x + 3, this.y + 6, -1, true);
         }

         if (this.focused) {
            boolean var8 = System.currentTimeMillis() % 400L < 200L;
            if (var8) {
               boolean var9 = this.text.isEmpty();
               int var10 = var9 ? -1 : db.minecraft.UO().cq(this.text);
               db.minecraft.UO().c("_", this.x + var10 + 4, this.y + 6 + (var9 ? 0.6F : 0.0F), -1, !var9);
            }
         }
      } finally {
         cc.bCY();
      }
   }

   public void f(char var1, int var2) {
      if (var2 == 14) {
         if (!this.text.isEmpty()) {
            if (db.jG.k(Xv.a.KEY_LCONTROL)) {
               this.text = "";
            } else {
               this.text = this.text.substring(0, this.text.length() - 1);
            }

            this.qH();
         }
      } else if (var2 == 45) {
         this.text = "";
         this.qH();
      } else {
         if (this.i(var1)) {
            String var3 = this.text + var1;
            float var4 = db.minecraft.UO().cq(var3);
            if (var4 < this.width - 10) {
               this.text = var3;
               this.qH();
            }
         }
      }
   }

   public boolean ar(int var1, int var2, int var3) {
      if (var3 == 0) {
         boolean var4 = this.cb(var1, var2);
         Ec var5 = this.pa();
         if (var5 == null) {
            return false;
         } else {
            if (!this.focused && var4) {
               int var6 = this.width;
               float var7 = (float)db.minecraft.UH() / db.minecraft.UJ();
               this.width = (int)(var5.width / var7);
               this.x = this.x - (this.width - var6);
               this.focused = true;
               if (var5.isHidden()) {
                  JsonObject var8 = new JsonObject();
                  var8.addProperty("type", "escape_menu");
                  db.getInstance().fn().a(No.CLIENT_GLOBAL_SEARCH_OPENED, var8);
               }

               var5.bj(false);
               var5.AY();
            }

            return var4;
         }
      } else {
         return false;
      }
   }

   private boolean cb(int var1, int var2) {
      return var1 >= this.x && var1 <= this.x + this.width && var2 >= this.y && var2 <= this.y + this.height;
   }

   private boolean i(char var1) {
      return var1 != 167 && var1 >= ' ' && var1 != 127;
   }

   public boolean isFocused() {
      return this.focused;
   }

   private void qH() {
      Ec var1 = this.pa();
      if (var1 != null) {
         var1.aK(this.text);
      }
   }

   public Ec<?> pa() {
      hL var1 = db.getInstance().fI().r(hL.class);
      return var1 != null ? var1.pa() : null;
   }
}

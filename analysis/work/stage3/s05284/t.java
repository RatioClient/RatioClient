package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import com.google.common.collect.ImmutableList;
import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.aF;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class t extends ait {
   private static final Vg bRZ = db.minecraft.UW().b(Vl.DIAMOND_PICKAXE);
   private final transient MutableInt bIW = new MutableInt(-1);
   private transient ais bGf;
   private transient int adj = 0;
   private transient int durability = -1;

   public t() {
      super("PickonimbusDurabilityDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.375F, 150.0F, 30.0F, 1920, 1080));
      bRZ.k("protection", 1);
   }

   @Override
   public boolean isEnabled() {
      if (this.bGf == null) {
         this.bGf = this.getActiveModProfile().getSkyblockAddons();
      }

      return this.bGf.isEnabled() && asw.isOnSkyblock() && this.bGf.showPickonimbusDurability.isTrue() && this.bGf.showPickonimbusDurabilityDisplay.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showPickonimbusDurabilityDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Pickonimbus Durability - Show Display");
   }

   @Override
   public void init() {
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT && this.bGf.showPickonimbusDurabilityDisplay.isTrue()) {
            if (this.adj == 0) {
               this.durability = this.aYm();
            }

            this.adj = (this.adj + 1) % 10;
         } else if (var1 instanceof fC) {
            boolean var2 = db.getInstance().fD().isOpen();
            if (this.bGf.showPickonimbusDurabilityDisplay.isTrue()) {
               if (this.bGf.showPickonimbusDurabilityDisplayWhenHeld.isTrue()) {
                  UP var3 = db.minecraft.UP();
                  if (var3 == null) {
                     return;
                  }

                  Vg var4 = var3.YF().abm();
                  if (this.Z(var4) == -1) {
                     return;
                  }
               }

               int var5 = var2 ? this.aYn() : this.durability;
               if (!var2 && var5 == -1) {
                  return;
               }

               this.aDY();
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               aF.glPushMatrix();
               aF.glScaled(2.0, 2.0, 1.0);
               this.a(bRZ, 0, -1);
               aF.glPopMatrix();
               String var6 = var5 + "/" + this.aYn();
               this.b(
                  20,
                  0,
                  this.bGf.fancyFont.booleanValue(),
                  new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bIW, var6, this.eU(var5))}
               );
               this.aDZ();
            }
         }
      }
   }

   private aCN eU(int var1) {
      if (var1 < 50) {
         return WY.DARK_RED.getModColor();
      } else if (var1 < 100) {
         return WY.RED.getModColor();
      } else if (var1 < 500) {
         return WY.YELLOW.getModColor();
      } else {
         return var1 < 1000 ? WY.GREEN.getModColor() : WY.DARK_GREEN.getModColor();
      }
   }

   private int aYm() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return -1;
      } else {
         for (Vg var4 : var1.YF() == null ? ImmutableList.of() : var1.YF().getContents()) {
            int var5 = this.Z(var4);
            if (var5 != -1) {
               return var5;
            }
         }

         return -1;
      }
   }

   public int Z(@NotNull Vg var1) {
      if (var1.isEmpty()) {
         return -1;
      } else if (!var1.kC().aah()) {
         return -1;
      } else {
         String var2 = asp.ad(var1);
         if (var2 == null) {
            return -1;
         } else {
            Optional var3 = var1.aaO();
            if ("PICKONIMBUS".equalsIgnoreCase(var2)) {
               if (!var3.isPresent()) {
                  return -1;
               } else {
                  VN var4 = (VN)var3.get();
                  return var4.ej("pickonimbus_durability") ? var4.ek("pickonimbus_durability") : this.aYn();
               }
            } else {
               return -1;
            }
         }
      }
   }

   public boolean aa(@NotNull Vg var1) {
      if (var1.isEmpty()) {
         return false;
      } else {
         if (this.bGf == null) {
            this.bGf = this.getActiveModProfile().getSkyblockAddons();
         }

         if (this.bGf != null
            && this.bGf.isEnabled()
            && asw.isOnSkyblock()
            && this.bGf.showPickonimbusDurability.isTrue()
            && this.bGf.showPickonimbusDurabilityBar.isTrue()) {
            String var2 = asp.ad(var1);
            return var2 == null ? false : var2.equals("PICKONIMBUS") && this.Z(var1) < this.aYn() && this.bGf.showPickonimbusDurabilityBar.isTrue();
         } else {
            return false;
         }
      }
   }

   public int aYn() {
      return 2000;
   }
}

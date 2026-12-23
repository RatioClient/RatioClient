package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class auV extends net.badlion.clientcommon.mods.render.bF implements aHf {
   @aBP
   private final MutableBoolean overrideGraphicsSettings = new MutableBoolean(false);
   @aBP
   private final MutableBoolean hideWhenNoItems = new MutableBoolean(false);
   @aBP
   private String itemName;
   @aBP
   private boolean block;
   @aBP
   private String itemDisplayName;
   @aBP
   private int meta = 0;
   @aBP
   private int id;
   @aBP
   private String nbt;
   private transient boolean subMenuOpen = false;
   private transient boolean confirmingDeletion = false;
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private final transient auh aUF = new auh(this);
   private final transient f cfw = new net.badlion.a.b(l.BOTTOM_CENTER, 0.5F, 0.5F, 18.0F, 28.0F, 1920, 1080);
   private transient Vg item;

   public auV() {
      super(LC.cW("ShowItem"), LC.cW("Display number of items in your inventory"), true);
      this.setShowInModslist(false);
      this.cdb = true;
   }

   auV(Vg var1) {
      super(LC.cW("ShowItem"), LC.cW("Display number of items in your inventory"), true);
      this.setShowInModslist(false);
      this.cdb = true;
      this.itemName = var1.aaF().replace("minecraft:", "");
      this.block = net.badlion.clientcommon.util.aW.mv(this.itemName);
      this.itemDisplayName = var1.getDisplayName();
      this.meta = var1.aaI();
      this.nbt = var1.aaP().toString();
      auG var10001 = (auG)this.getParentMod();
      int var2 = var10001.childCounter;
      var10001.childCounter += 1;
      this.id = var2;
   }

   @Override
   protected void eF(boolean var1) {
      this.graphicModeSettings.ji().awq();
      this.graphicModeSettings.jg().awq();
      dO var2 = this.overrideGraphicsSettings.booleanValue() ? this.graphicModeSettings : ((auG)this.getParentMod()).getGraphicModeSettings();
      int var3 = db.getInstance().fD().isOpen() ? 64 : this.getRemaining();
      if (this.mz() != null && (this.hideWhenNoItems.isFalse() || var3 > 0)) {
         this.aDY();
         this.aUF.c(0.0F, 0.0F, this.bfx(), this.bfy(), var2.jg());
         this.a(
            0,
            8,
            var2.iG().booleanValue(),
            var2.jp().booleanValue(),
            new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, String.valueOf(var3), 0.5F, var2.ji())}
         );
         this.e(this.BB(), 1, 1);
         this.aDZ();
      }
   }

   private int getRemaining() {
      List var1 = db.minecraft.UP().YF().getContents();
      int var2 = 0;

      for (Vg var4 : var1) {
         if (!var4.isEmpty() && this.BB().l(var4)) {
            var2 += var4.getStackSize();
         }
      }

      Vg var5 = db.minecraft.UP().YF().abl();
      if (!var5.isEmpty() && this.BB().l(var5)) {
         var2 += var5.getStackSize();
      }

      return var2;
   }

   @NotNull
   public Vg BB() {
      if (this.item != null) {
         return this.item;
      } else {
         Vg var1;
         if (this.nbt != null) {
            String var2 = this.kR(this.nbt);
            var1 = db.minecraft.UW().dQ(var2);
         } else {
            var1 = net.badlion.clientcommon.util.aW.H(this.itemName, this.meta);
         }

         if (var1.isEmpty() || var1.kC() == null || var1.kC().getItem() == null) {
            var1 = this.block ? db.minecraft.UW().b(UX.STONE) : db.minecraft.UW().b(Vl.STICK);
         }

         if (db.getInstance().fr().is1_12AndUp() && this.itemName.equals("potion")) {
            var1.cP(0);
         }

         this.item = var1;
         return var1;
      }
   }

   public void x(@NotNull Vg var1) {
      this.itemName = var1.aaF().replace("minecraft:", "").toLowerCase(Locale.ROOT);
      this.nbt = var1.aaP().toString();
      this.item = null;
      this.bfD();
   }

   private String kR(String var1) {
      aBS var2 = db.getInstance().fr();
      if (!var2.is1_14AndUp()) {
         if (var1.contains("wool") && !var1.contains("minecraft:wool")) {
            String[] var3 = var1.split("\"");
            String var4 = var3[1].replace("minecraft:", "");
            net.badlion.clientcommon.util.cC var5 = net.badlion.clientcommon.util.cC.getColorByPost114Name(var4);
            if (var5 != null) {
               int var6 = var5.getPre114Damage();
               var1 = var1.replace(var4, "wool");
               var1 = var1.replace("}", ",Damage:" + var6 + "s}");
            }
         }
      } else if (var1.contains("minecraft:wool")) {
         String[] var8 = var1.split(",");
         if (var8.length == 3) {
            String var9 = var8[2].replace("Damage:", "").replace("s}", "");
            int var10 = Integer.parseInt(var9);
            net.badlion.clientcommon.util.cC var11 = net.badlion.clientcommon.util.cC.getColorByDamageInt(var10);
            if (var11 != null) {
               var1 = var1.replace("wool", var11.getPost114Name());
            }
         }
      }

      return var1;
   }

   public String aaF() {
      return this.itemName;
   }

   public int biK() {
      return this.meta;
   }

   public void hl(int var1) {
      this.meta = var1;
   }

   public boolean isBlock() {
      return this.block;
   }

   public void gG(boolean var1) {
      this.block = var1;
   }

   public MutableBoolean biL() {
      return this.overrideGraphicsSettings;
   }

   public MutableBoolean biM() {
      return this.hideWhenNoItems;
   }

   public int getID() {
      return this.id;
   }

   public void kS(String var1) {
      this.name = var1;
   }

   @Override
   public f aDS() {
      return this.cfw;
   }

   @Override
   public String getName() {
      return "ShowItem-" + this.itemName + "-" + this.id;
   }

   @Override
   public boolean apH() {
      return !(this.box instanceof i);
   }

   @Override
   public String getDisplayName() {
      return this.itemDisplayName;
   }

   @Override
   public void setName(String var1) {
      this.itemDisplayName = var1;
   }

   @Override
   public boolean aqJ() {
      return this.subMenuOpen;
   }

   @Override
   public void eH(boolean var1) {
      this.subMenuOpen = var1;
   }

   @Override
   public boolean aqK() {
      return this.confirmingDeletion;
   }

   @Override
   public void eI(boolean var1) {
      this.confirmingDeletion = var1;
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.getParentMod().isEnabled();
   }

   @Override
   public String apv() {
      return this.itemDisplayName;
   }

   @Override
   public String aqI() {
      return this.itemDisplayName;
   }

   @Override
   public boolean isForceEnabled() {
      return false;
   }

   public boolean biN() {
      return this.getRemaining() > 0;
   }

   @Override
   public aCN bfA() {
      return ((auG)this.getParentMod()).getGraphicModeSettings().jh();
   }

   @Override
   public int jt() {
      return ((auG)this.getParentMod()).getGraphicModeSettings().jt();
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getItemCounter();
   }
}

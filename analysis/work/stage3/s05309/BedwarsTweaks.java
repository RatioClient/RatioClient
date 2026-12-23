package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.alo;
import net.badlion.a.axF;
import net.badlion.a.axG;
import net.badlion.a.ayT;
import net.badlion.a.eO;
import net.badlion.a.fC;
import net.badlion.a.fR;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBX(
   bpW = "4.3.2"
)
@aBP
public class BedwarsTweaks extends aO<axG> {
   private final transient net.badlion.clientcommon.util.cx<MutableBoolean> refreshSettings = var1 -> this.refreshSettingsPage();
   @aBP
   private final MutableBoolean customizedTrapAlert = new MutableBoolean(false);
   @aBP
   private final MutableBoolean toggleSoundForTrap = new MutableBoolean(false);
   @aBP
   private final MutableBoolean movableTrapTitle = new MutableBoolean(false);
   @aBP
   private final aCN trapTextColor = new aCN(-43691);
   @aBP
   private final aCN trapSubTextColor = new aCN(-1);
   private transient boolean trapActivated;

   public BedwarsTweaks() {
      super(LC.cW("Tweaks"), LC.cW("Bedwars Tweaks & Upgrades"), false, Yv.HYPIXEL);
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cos);
   }

   @Override
   public void init() {
      this.addTitleBoxes();
      this.registerEvent(net.badlion.clientcommon.event.a.SOUND_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
   }

   @Override
   public void reset() {
      this.customizedTrapAlert.setFalse();
      this.toggleSoundForTrap.setFalse();
      this.movableTrapTitle.setFalse();
      this.trapTextColor.setColor(-43691);
      this.trapTextColor.d(aCN.a.STATIC);
      this.trapSubTextColor.setColor(-1);
      this.trapSubTextColor.d(aCN.a.STATIC);
      this.clearChildren();
      this.addTitleBoxes();
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.trapTextColor.awq();
         this.trapSubTextColor.awq();
      }

      if (var1 instanceof fR) {
         fR var2 = (fR)var1;
         if (var2.lM().equals("mob.endermen.portal") && this.toggleSoundForTrap.isTrue() && this.trapActivated) {
            var2.setCancelled(true);
            this.trapActivated = false;
         }
      }

      if (var1 instanceof eO) {
         eO var5 = (eO)var1;
         String var3 = var5.kE().ajq();
         String var4 = net.badlion.a.db.getInstance().fr().is1_12AndUp() ? "" : "§r";
         if (var3.endsWith(" was set off!§r") || var3.toLowerCase(Locale.ROOT).startsWith(var4 + "§c§alarm trap set off by ")) {
            this.trapActivated = true;
         }
      }
   }

   @Override
   public net.badlion.a.h createDefaultBox() {
      return null;
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      alo var4 = new alo(new Zh(LC.b("Customized Trap Alert"), this.customizedTrapAlert, var1x -> {
            if (var1x.isFalse()) {
               this.childMods.forEach(var0 -> var0.setEnabled(false));
            } else if (var1x.isTrue() && this.movableTrapTitle.isTrue()) {
               this.childMods.forEach(var0 -> var0.setEnabled(true));
            }

            this.refreshSettings.update(var1x);
         }), "bedwars_customized_trap_alert", this::refreshSettingsPage)
         .b(
            this.customizedTrapAlert.isTrue(),
            new Zh(LC.b("Mute Alert Sound"), LC.b("Does not affect Alarm Sound trap"), this.toggleSoundForTrap),
            new Zh(
               LC.b("Movable Trap Title"),
               LC.b("This overwrites moveable titles in Animations Mod when traps are triggered"),
               this.movableTrapTitle,
               var1x -> this.childMods.forEach(var1xx -> var1xx.setEnabled(var1x.booleanValue()))
            ),
            new Zj(LC.b("Alert Primary Color"), this.trapTextColor),
            new Zj(LC.b("Alert Sub Color"), this.trapSubTextColor)
         );
      var3.a(YJ.GENERAL).a(var4);
      return var3.r(this);
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.childMods.forEach(var2 -> var2.setEnabled(var1 && this.customizedTrapAlert.isTrue() && this.movableTrapTitle.isTrue()));
   }

   public boolean isMovableTitles() {
      if (this.isEnabled() && !this.customizedTrapAlert.isFalse() && !this.movableTrapTitle.isFalse()) {
         aKv var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
         aKv.b var2 = var1.bEb();
         return var2 != null && var2.beL() != null && var2.bEk() != null && var2.bEk().equalsIgnoreCase("bedwars");
      } else {
         return false;
      }
   }

   private void addTitleBoxes() {
      if (this.childMods.isEmpty()) {
         this.addChild(new axG(axF.TITLE_TRAP));
         this.addChild(new axG(axF.SUBTITLE_TRAP));
         if (this.customizedTrapAlert.isTrue() && this.movableTrapTitle.isTrue()) {
            this.childMods.forEach(var0 -> var0.setEnabled(true));
         }

         this.unlock();
      }

      this.childMods.forEach(this::setPieceColor);
   }

   private void setPieceColor(axG var1) {
      if (var1.type == axF.TITLE_TRAP) {
         var1.G(this.trapTextColor);
      } else if (var1.type == axF.SUBTITLE_TRAP) {
         var1.G(this.trapSubTextColor);
      }
   }

   public void setTitle(axF var1, String var2, int var3) {
      if (var2 != null && var2.trim().isEmpty()) {
         var2 = null;
      }

      for (axG var5 : this.childMods) {
         if (var5.type == var1) {
            var5.setTitle(WY.stripColorCodesIncludingInvalid(var2));
            var5.setAlpha(var3);
            this.setPieceColor(var5);
            break;
         }
      }
   }

   public void clearTitle(axF var1) {
      this.setTitle(var1, null, 0);
   }
}

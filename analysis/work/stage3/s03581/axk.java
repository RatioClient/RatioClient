package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class axk extends net.badlion.a.axh {
   @aBP
   private final Map<String, MutableBoolean> milestoneToggles = new HashMap<>();
   private final transient net.badlion.clientcommon.util.bU clE = new net.badlion.clientcommon.util.bU(8);
   private final transient Set<net.badlion.a.axp> clF = new LinkedHashSet<>();

   public axk() {
      super("Milestones", l.MIDDLE_LEFT, 10, 720, 350, 200);
   }

   @Override
   protected void a(alo<?> var1) {
      for (net.badlion.a.axp var3 : this.clF) {
         var1.b(new Zh(var3.getName(), this.milestoneToggles.get(var3.getName())));
      }

      var1.b(new Zj(LC.b("Text Color"), this.getGraphicModeSettings().ji()).eA(false));
   }

   private void bli() {
      this.clF.add(new axo(this.blf(), "Water Bucket", "water_bucket", 1));
      this.clF.add(new axo(this.blf(), "10 Obsidian", "obsidian", 10));
      this.clF.add(new net.badlion.a.axn(this.blf(), "Enter Nether", XT.NETHER));
      if (db.getInstance().fr().is1_16AndUp()) {
         this.clF.add(new axm(this.blf(), "Piglin Trade", "nether/distract_piglin"));
      }

      this.clF.add(new axo(this.blf(), "Ender Pearls", "ender_pearl", 1));
      this.clF.add(new axo(this.blf(), "Blaze Rods", "blaze_rod", 1));
      if (db.getInstance().fr().is1_8()) {
         this.clF.add(new axq(this.blf()));
      } else {
         this.clF.add(new axm(this.blf(), "Find Stronghold", "story/follow_ender_eye"));
      }

      this.clF.add(new net.badlion.a.axn(this.blf(), "Enter End", XT.END));
      this.clF.forEach(var1 -> {
         MutableBoolean var10000 = this.milestoneToggles.computeIfAbsent(var1.getName(), var0 -> new MutableBoolean(true));
      });
   }

   @Override
   public void init() {
      super.init();
      this.bli();
      this.clF.forEach(var1 -> var1.blo().forEach(this::registerEvent));
   }

   @Override
   public void reset() {
      super.reset();
      this.bli();
      this.blj();
      this.clF.forEach(var1 -> this.milestoneToggles.get(var1.getName()).setTrue());
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
      if (this.blf().isRunning() && db.minecraft.UP() != null) {
         this.clF.stream().filter(var1x -> var1x.blo().contains(var1.getEventType())).forEach(var1x -> var1x.onEvent(var1));
      }
   }

   @Override
   protected void eF(boolean var1) {
      int var2 = 0;
      String var3 = "Speedrun Milestones";
      this.a(
         this.clE.iC(var2++),
         this.clC / 4.0F - db.minecraft.UO().cq(var3) / 2.0F,
         1.0F,
         net.badlion.clientcommon.util.ab.mp(var3),
         this.getGraphicModeSettings().ji()
      );
      byte var4 = 22;

      for (net.badlion.a.axp var6 : this.clF) {
         if (this.milestoneToggles.get(var6.getName()).isTrue()) {
            this.a(var6.getName(), var6.bln(), var2++);
            var4 += 22;
         }
      }

      this.clD = var4;
   }

   public void blj() {
      this.clF.forEach(net.badlion.a.axp::reset);
   }

   private void a(String var1, long var2, int var4) {
      String var5 = var1 + ": " + (var2 == -1L ? WY.GRAY : WY.GREEN) + this.blf().bld().formatTime(var2);
      this.a(this.clE.iC(var4), 2.0F, 1 + 11 * var4, var5, this.getGraphicModeSettings().ji());
   }
}

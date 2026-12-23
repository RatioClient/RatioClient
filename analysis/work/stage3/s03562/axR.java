package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class axR {
   @aBP
   private String name = "Waypoint";
   @aBP
   private double x;
   @aBP
   private double y;
   @aBP
   private double z;
   @aBP
   private final MutableBoolean enabled = new MutableBoolean(true);
   @aBP
   private axP renderConditions = null;
   @aBP
   private axQ visualOptions = null;
   @aBP
   private long expiryTimeMS = -1L;
   public transient long boF;
   public transient float boE;

   public axR() {
   }

   public axR(axR var1) {
      this.setName(var1.getName());
      this.B(var1.getX());
      this.C(var1.getY());
      this.D(var1.lg());
      this.setEnabled(var1.isEnabled());
      this.a(var1.bmp());
      this.a(var1.bmm());
   }

   public void a(net.badlion.a.ayo var1) {
      net.badlion.a.ays.push("Waypoint");
      net.badlion.a.ays.comment("name");
      var1.writeString(this.name);
      boolean var2 = this.x * 4.0 < 32767.0
         && this.y * 4.0 < 32767.0
         && this.z * 4.0 < 32767.0
         && this.x * 4.0 > -32768.0
         && this.y * 4.0 > -32768.0
         && this.z * 4.0 > -32768.0;
      net.badlion.a.ays.comment("whether xyz stored as short");
      var1.gL(var2);
      if (var2) {
         net.badlion.a.ays.comment("x");
         var1.dE((float)this.x);
         net.badlion.a.ays.comment("y");
         var1.dE((float)this.y);
         net.badlion.a.ays.comment("z");
         var1.dE((float)this.z);
      } else {
         net.badlion.a.ays.comment("x");
         var1.writeFloat((float)this.x);
         net.badlion.a.ays.comment("y");
         var1.writeFloat((float)this.y);
         net.badlion.a.ays.comment("z");
         var1.writeFloat((float)this.z);
      }

      net.badlion.a.ays.comment("enabled");
      var1.gL(this.enabled.isTrue());
      net.badlion.a.ays.push("RenderConditions");
      net.badlion.a.ays.comment("render conditions overriding");
      var1.gL(this.renderConditions != null);
      if (this.renderConditions != null) {
         this.renderConditions.a(var1);
      }

      net.badlion.a.ays.pop();
      net.badlion.a.ays.push("VisualOptions");
      net.badlion.a.ays.comment("visual options overriding");
      var1.gL(this.visualOptions != null);
      if (this.visualOptions != null) {
         this.visualOptions.a(var1, false);
      }

      net.badlion.a.ays.pop();
      net.badlion.a.ays.pop();
   }

   public static axR b(axU var0, int var1) {
      axR var2 = new axR();
      var2.setName(var0.readString());
      if (var0.bmB()) {
         var2.B(var0.bmD());
         var2.C(var0.bmD());
         var2.D(var0.bmD());
      } else {
         var2.B(var0.readFloat());
         var2.C(var0.readFloat());
         var2.D(var0.readFloat());
      }

      var2.setEnabled(var0.bmB());
      if (var0.bmB()) {
         var2.a(axP.a(var0, var1));
      }

      if (var0.bmB()) {
         var2.a(axQ.a(var0, false, var1));
      }

      return var2;
   }

   public axR(axJ.d var1) {
      this.name = var1.getName();
      this.x = var1.getX() - 0.5;
      this.y = var1.getY() - 2.0;
      this.z = var1.lg() - 0.5;
      this.enabled.setValue(var1.getEnabled().getValue());
      this.visualOptions = new axQ(var1);
      this.renderConditions = new axP();
      this.renderConditions.b(net.badlion.a.ayv.TYPE).setValue(var1.blN().getValue());
      if (var1.VK() != null) {
         this.renderConditions.a(net.badlion.a.ayv.TYPE, "Singleplayer");
         this.renderConditions.b(net.badlion.a.ayv.WORLD).setValue(true);
         this.renderConditions.a(net.badlion.a.ayv.WORLD, var1.VK());
         if (var1.blO().isTrue()) {
            this.renderConditions.b(net.badlion.a.ayv.WORLD_DIMENSION).setValue(true);
            this.renderConditions.a(net.badlion.a.ayv.WORLD_DIMENSION, XT.fromMinecraftId(var1.getDimension()));
         } else {
            this.renderConditions.b(net.badlion.a.ayv.WORLD_DIMENSION).setValue(false);
         }
      }

      if (var1.getServer() != null) {
         this.renderConditions.a(net.badlion.a.ayv.TYPE, "Multiplayer");
         this.renderConditions.b(net.badlion.a.ayv.SERVER).setValue(true);
         this.renderConditions.a(net.badlion.a.ayv.SERVER, var1.getServer());
         if (var1.blO().isTrue()) {
            this.renderConditions.b(net.badlion.a.ayv.SERVER_DIMENSION).setValue(true);
            this.renderConditions.a(net.badlion.a.ayv.SERVER_DIMENSION, XT.fromMinecraftId(var1.getDimension()));
         } else {
            this.renderConditions.b(net.badlion.a.ayv.SERVER_DIMENSION).setValue(false);
         }

         this.renderConditions.b(net.badlion.a.ayv.HYPIXEL_MINIGAME).setValue(false);
      }
   }

   public String getName() {
      if (this.name == null) {
         this.name = "Waypoint";
      }

      return this.name;
   }

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean var1) {
      this.enabled.setValue(var1);
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public double getX() {
      return this.x;
   }

   public void B(double var1) {
      this.x = var1;
   }

   public double getY() {
      return this.y;
   }

   public void C(double var1) {
      this.y = var1;
   }

   public double lg() {
      return this.z;
   }

   public void D(double var1) {
      this.z = var1;
   }

   public axQ bmm() {
      return this.visualOptions;
   }

   public axQ g(axS var1) {
      return this.visualOptions == null ? var1.bmv() : this.visualOptions;
   }

   public void a(axQ var1) {
      this.visualOptions = var1;
   }

   public void bmn() {
      this.visualOptions = new axQ();
   }

   public void bmo() {
      this.renderConditions = new axP();

      for (net.badlion.a.ayv var4 : net.badlion.a.ayv.values()) {
         var4.shouldShowSetting(this.renderConditions);
      }
   }

   public boolean isEnabled() {
      return this.enabled.isTrue();
   }

   public boolean h(axS var1) {
      return this.enabled.isTrue() && this.i(var1).shouldRender();
   }

   public axP bmp() {
      return this.renderConditions;
   }

   public axP i(axS var1) {
      return this.renderConditions == null ? var1.bmx() : this.renderConditions;
   }

   public void a(axP var1) {
      this.renderConditions = var1;
   }

   public long bmq() {
      return this.expiryTimeMS;
   }

   public void aq(long var1) {
      this.expiryTimeMS = var1;
   }

   public void bmr() {
   }
}

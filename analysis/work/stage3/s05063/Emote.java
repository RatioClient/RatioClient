package net.badlion.clientcommon.emotes.emotes;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import org.joml.Vector4f;

@aBP
public class Emote {
   @aBP
   private String classImpl;
   @aBP
   public String id;
   @aBP
   public String title;
   @aBP
   public int looping = 1;
   @aBP
   public boolean supportsRunning = false;
   @aBP
   public String nextId;
   public static Random rand = new Random();
   public transient a icon;
   public transient List<String> armatures;

   public Emote() {
      if (db.getInstance() != null) {
         this.icon = a.qr;
      }

      this.armatures = new ArrayList<>();
   }

   public Emote(String var1, String var2) {
      this.title = var1;
      this.id = var2;
   }

   public String getId() {
      return this.id;
   }

   public String getNextId() {
      return this.nextId;
   }

   public void setClassImpl(String var1) {
      this.classImpl = var1;
   }

   public Emote looping(int var1) {
      this.looping = var1;
      return this;
   }

   public Emote armatures(String... var1) {
      this.armatures.addAll(Arrays.asList(var1));
      return this;
   }

   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
   }

   public void startAnimation(eH var1) {
      for (String var3 : this.armatures) {
         var1.cE().qb.get(var3).enabled = true;
      }
   }

   public void stopAnimation(eH var1) {
      for (String var3 : this.armatures) {
         var1.cE().qb.get(var3).enabled = false;
      }
   }

   public Emote getDynamicEmote() {
      return this;
   }

   public Emote getDynamicEmote(String var1) {
      return this;
   }

   public Emote set(String var1) {
      return this;
   }

   public String getKey() {
      return this.id;
   }

   public String getActionName() {
      return "emote_" + this.id;
   }

   public void spawnParticle(eH var1, aOk var2, double var3, double var5, double var7, float var9) {
      double var10 = rand.nextDouble() * var9 * 2.0 - var9;
      double var12 = rand.nextDouble() * var9 * 2.0 - var9;
      double var14 = rand.nextDouble() * var9 * 2.0 - var9;
      var1.a(var2, var3, var5, var7, var10, var12, var14);
   }

   public Vector4f direction(eH var1, eB var2, float var3) {
      return this.direction(var1, var2, 0.0F, 0.1F, 0.0F, var3);
   }

   public Vector4f direction(eH var1, eB var2, float var3, float var4, float var5, float var6) {
      Vector4f var7 = var1.a(var2, 0.0F, 0.0F, 0.0F, var6);
      float var8 = var7.x;
      float var9 = var7.y;
      float var10 = var7.z;
      var7 = var1.a(var2, var3, var4, var5, var6);
      var7.set(var7.x - var8, var7.y - var9, var7.z - var10, var7.w);
      return var7;
   }

   public Vector4f position(eH var1, eA var2, String var3, float var4, float var5, float var6, float var7) {
      return var1.a(var2.pF.get(var3), var4, var5, var6, var7);
   }

   public float rand(float var1) {
      return rand.nextFloat() * var1 - var1 / 2.0F;
   }

   protected aBS version() {
      return db.getInstance().fr();
   }

   protected int tick(int var1) {
      return (int)(var1 / 30.0F * 20.0F);
   }

   public void setInfinite() {
      this.looping = Integer.MAX_VALUE;
   }

   public boolean isInfinite() {
      return this.looping == Integer.MAX_VALUE || this.looping == -1;
   }

   public void resetLoops() {
      this.looping = db.getInstance().fk().b(this);
   }

   public String getTitle() {
      return this.title;
   }

   public int getRepetitions() {
      return this.looping != -1 ? this.looping : Integer.MAX_VALUE;
   }
}

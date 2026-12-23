package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.IntBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class awg {
   public static final int cjK = 16;
   public static final int cjL = 16;
   public static final int cjM = 48;
   private final Map<awj, awn> cjN = new LinkedHashMap<>();
   private final Set<awj> cjO = new HashSet<>();
   private final net.badlion.a.awh cjP;

   public awg(awd var1) {
      this.cjP = new net.badlion.a.awh(this, var1);
   }

   @Nullable
   public awn a(awj var1) {
      return this.cjN.get(var1);
   }

   public void update() {
      this.cjP.update();
   }

   public void a(int var1, int var2, int var3, int var4, XT var5) {
      this.cjP.d(var5);
      Iterator var6 = this.cjN.entrySet().iterator();

      while (var6.hasNext()) {
         Entry var7 = (Entry)var6.next();
         awj var8 = (awj)var7.getKey();
         awn var9 = (awn)var7.getValue();
         if (!var8.J(var1, var2, var3, var4)) {
            var6.remove();
            var9.recycle();
         }
      }

      int var16 = var1 + (var3 - var1) / 2;
      int var17 = var2 + (var4 - var2) / 2;
      int var18 = Math.max((var3 - var1) / 2, (var4 - var2) / 2);
      awj var10 = new awj();

      for (int var11 = 0; var11 <= var18; var11++) {
         for (int var12 = -var11; var12 <= var11; var12++) {
            for (int var13 = -var11; var13 <= var11; var13++) {
               if (Math.abs(var12) == var11 || Math.abs(var13) == var11) {
                  int var14 = var12 + var16;
                  int var15 = var13 + var17;
                  if (var14 >= var1 && var14 <= var3 && var15 >= var2 && var15 <= var4) {
                     var10.bG(var14, var15);
                     if (this.cjO.contains(var10) || !this.cjN.containsKey(var10)) {
                        this.cjP.c(new awj(var14, var15));
                     }
                  }
               }
            }
         }
      }

      this.cjO.clear();
   }

   public void bF(int var1, int var2) {
      this.cjO.add(awj.bH(var1, var2));
   }

   public void a(awj var1, awn var2) {
      this.cjN.put(var1, var2);
   }

   public void clear() {
      for (awn var2 : this.cjN.values()) {
         var2.recycle();
      }

      this.cjN.clear();
      this.cjP.clear();
   }

   public void cleanUp() {
      IntBuffer var1 = IntBuffer.allocate(this.cjN.size());

      for (awn var3 : this.cjN.values()) {
         if (var3.Da() != awm.ckh.Da()) {
            var1.put(var3.Da());
         }
      }

      ((Buffer)var1).flip();
      this.cjN.clear();
      this.cjP.clear();
      GL11.glDeleteTextures(var1);
   }
}

package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class MX {
   private final Map<MutableInt, MU> aqs = new HashMap<>();
   private final List<MutableInt> aqt = new ArrayList<>();
   private final List<MutableInt> aqu = new ArrayList<>();
   private final boolean aqx;
   private boolean aqv = false;
   private int aqy;
   private final int aqp;
   private final net.badlion.clientcommon.util.aK aqq;
   private int aqr;
   private boolean azY = false;

   public MX(boolean var1) {
      this.aqx = var1;
      this.aqq = new net.badlion.clientcommon.util.aK();
      if (this.aqx) {
         this.aqy = GL30.glGenVertexArrays();
         GL30.glBindVertexArray(this.aqy);
      }

      this.aqp = GL15.glGenBuffers();
      GL15.glBindBuffer(34962, this.aqp);
      GL15.glBufferData(34962, this.aqq.bBz(), 35048);
      if (this.aqx) {
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 3, 5126, false, 36, 0L);
         GL20.glEnableVertexAttribArray(1);
         GL20.glVertexAttribPointer(1, 2, 5126, false, 36, 12L);
         GL20.glEnableVertexAttribArray(2);
         GL20.glVertexAttribPointer(2, 4, 5126, false, 36, 20L);
         GL30.glBindVertexArray(db.iW.aeI());
      }

      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public float a(
      KN var1,
      MP var2,
      MutableInt var3,
      MT var4,
      float var5,
      float var6,
      float var7,
      Xl var8,
      MO var9,
      MO var10,
      int var11,
      int var12,
      int var13,
      int var14,
      boolean var15
   ) {
      MU var16 = this.aqs.get(var3);
      if (var3.intValue() != -1 && var16 != null) {
         this.aqt.add(var3);
         boolean var17 = var16.a(var2, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16.PI());
         if (var17) {
            this.aqv = true;
         }

         boolean var18 = this.aqu.remove(var3);
         if (!var18) {
            this.aqv = true;
         }

         return var16.getWidth();
      } else {
         if (var3.intValue() == -1) {
            var3.setValue(db.jn.bCa());
         }

         var16 = new MU(var1);
         this.aqt.add(var3);
         this.aqs.put(var3, var16);
         var16.a(var2, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, true);
         this.aqv = true;
         return var16.getWidth();
      }
   }

   public boolean shouldRender() {
      this.validate();
      if (this.aqv || !this.aqu.isEmpty()) {
         this.Lt();
         this.aqv = false;
         this.aqu.clear();
      }

      return !this.aqt.isEmpty();
   }

   private void Lt() {
      this.validate();
      this.aqq.clear();
      this.aqr = 0;

      for (MutableInt var2 : this.aqt) {
         MU var3 = this.aqs.get(var2);
         if (var3 != null) {
            float[] var4 = var3.PH();
            if (this.aqx) {
               this.aqr = this.aqr + var3.PE() * 6;
               this.aqq.a(var3.PF(), 0, var3.PE() * 54);
               if (var4 != null) {
                  this.aqr = this.aqr + var3.PG() * 6;
                  this.aqq.a(var4, 0, var3.PG() * 54);
               }
            } else {
               this.aqr = this.aqr + var3.PE() * 4;
               this.aqq.a(var3.PF(), 0, var3.PE() * 36);
               if (var4 != null) {
                  this.aqr = this.aqr + var3.PG() * 4;
                  this.aqq.a(var4, 0, var3.PG() * 36);
               }
            }
         }
      }

      this.aqq.flip();
      GL15.glBindBuffer(34962, this.aqp);
      GL15.glBufferData(34962, this.aqq.bBz(), 35048);
      GL15.glBindBuffer(34962, db.iW.aeJ());
   }

   public void PK() {
      this.validate();

      for (MutableInt var2 : this.aqt) {
         MU var3 = this.aqs.get(var2);
         if (var3 != null) {
            var3.PJ();
         }
      }
   }

   public void finish() {
      this.validate();
      this.aqu.addAll(this.aqt);
      this.aqt.clear();
   }

   public void destroy() {
      this.azY = true;
      this.aqq.clear();
      db.jp.m(new MY(this));
   }

   public void ar(int var1, int var2) {
      for (MU var4 : this.aqs.values()) {
         var4.aq(var1, var2);
      }

      this.aqv = true;
   }

   private void validate() {
      if (this.azY) {
         throw new IllegalStateException("Destroyed menu font buffer is still being used!");
      }
   }

   public net.badlion.clientcommon.util.aK PL() {
      return this.aqq;
   }

   public int PM() {
      return this.aqy;
   }

   public int PN() {
      return this.aqp;
   }

   public int PO() {
      return this.aqr;
   }

   public List<MutableInt> PP() {
      return this.aqu;
   }

   public List<MutableInt> PQ() {
      return this.aqt;
   }

   public Map<MutableInt, MU> PR() {
      return this.aqs;
   }
}

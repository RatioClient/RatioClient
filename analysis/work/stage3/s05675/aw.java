package net.badlion.clientcommon.util;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableInt;

public class aw {
   private final MutableInt cFc = new MutableInt(-1);
   private final MutableInt cFd = new MutableInt(-1);
   private final MutableInt cFe = new MutableInt(-1);
   private long cFf = -1L;
   private List<Integer> cFg = new ArrayList<>();

   public void tick() {
      if (System.currentTimeMillis() >= this.cFf + 1000L) {
         if (!db.minecraft.Vi()) {
            return;
         }

         this.cFf = System.currentTimeMillis();
         if (db.minecraft.UY() != null && db.minecraft.UP() != null && db.minecraft.kA() != null) {
            this.cFg.add(db.minecraft.UL());
            this.bBq();
         } else {
            this.cFg.clear();
            this.cFc.setValue(-1);
            this.cFd.setValue(-1);
            this.cFe.setValue(-1);
         }
      }
   }

   private void bBq() {
      if (this.cFg.size() < 60) {
         this.cFc.setValue(-1);
         this.cFd.setValue(-1);
         this.cFe.setValue(-1);
      } else {
         int var1 = 0;

         for (int var2 = this.cFg.size() - 60; var2 < this.cFg.size(); var2++) {
            var1 += this.cFg.get(var2);
         }

         this.cFc.setValue((int)(var1 / 60.0F));
         if (this.cFg.size() < 300) {
            this.cFd.setValue(-1);
            this.cFe.setValue(-1);
         } else {
            var1 = 0;

            for (int var5 = this.cFg.size() - 300; var5 < this.cFg.size(); var5++) {
               var1 += this.cFg.get(var5);
            }

            this.cFd.setValue((int)(var1 / 300.0F));
            if (this.cFg.size() < 900) {
               this.cFe.setValue(-1);
            } else {
               var1 = 0;

               for (int var6 = this.cFg.size() - 900; var6 < this.cFg.size(); var6++) {
                  var1 += this.cFg.get(var6);
               }

               this.cFe.setValue((int)(var1 / 900.0F));
               this.cFg.subList(0, this.cFg.size() - 900).clear();
            }
         }
      }
   }

   public Integer bBr() {
      return e(this.cFc);
   }

   public Integer bBs() {
      return e(this.cFd);
   }

   public Integer bBt() {
      return e(this.cFe);
   }

   private static Integer e(MutableInt var0) {
      int var1 = var0.intValue();
      return var1 == -1 ? null : var1;
   }
}

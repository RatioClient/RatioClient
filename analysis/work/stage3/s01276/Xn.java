package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

class Xn implements Xl.b {
   Xn(Xl var1, MutableBoolean var2, MutableInt var3, MutableInt var4) {
      this.aNK = var1;
      this.aNL = var2;
      this.aNM = var3;
      this.aNN = var4;
   }

   @Override
   public List<Xl.a> apply(Xl.a var1) {
      if (this.aNL.isTrue()) {
         return null;
      } else {
         int var2 = var1.text.length();
         if (var2 - 1 >= this.aNM.getValue()) {
            if (var2 > this.aNN.getValue()) {
               var1.text = var1.text.substring(Math.max(this.aNM.getValue(), 0), this.aNN.getValue());
               this.aNL.setValue(true);
            } else if (this.aNM.getValue() > 0) {
               var1.text = var1.text.substring(this.aNM.getValue());
            }
         } else {
            var1.text = null;
         }

         this.aNM.subtract(var2);
         this.aNN.subtract(var2);
         return Collections.singletonList(var1);
      }
   }
}

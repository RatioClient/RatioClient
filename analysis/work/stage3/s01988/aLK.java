package net.badlion.a;
import mc.*;

import java.util.Map;

class aLK implements aMo<Map<K, V>> {
   aLK(aLJ var1, aMo var2, aMo var3) {
      this.cOE = var1;
      this.cOC = var2;
      this.cOD = var3;
   }

   public Map<K, V> g(String var1, aMb.a var2) {
      if (var1 == null) {
         return null;
      } else {
         switch (var1) {
            case "map.snow":
               var1 = "map.white";
               break;
            case "map.adobe":
               var1 = "map.orange";
               break;
            case "map.silver":
               var1 = "map.light_gray";
               break;
            case "map.lightBlue":
               var1 = "map.light_blue";
               break;
            case "sheep.silver":
               var1 = "sheep.light_gray";
               break;
            case "sheep.lightBlue":
               var1 = "sheep.light_blue";
               break;
            case "collar.silver":
               var1 = "collar.light_gray";
               break;
            case "collar.lightBlue":
               var1 = "collar.light_blue";
               break;
            case "dye.silver":
               var1 = "dye.light_gray";
               break;
            case "dye.lightBlue":
               var1 = "dye.light_blue";
         }

         return (Map<K, V>)aMp.b(this.cOC, this.cOD).parse(var1, var2);
      }
   }
}

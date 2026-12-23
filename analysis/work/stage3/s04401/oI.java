package net.badlion.a;
import mc.*;

import java.util.HashMap;
import net.badlion.clientcommon.util.Pair;

class oI extends HashMap<zu<?>, Pair<Integer, aIR.l>> {
   oI(oG var1, zu var2, zu var3, zu var4, zu var5) {
      this.IX = var1;
      this.IS = var2;
      this.IT = var3;
      this.IU = var4;
      this.IW = var5;
      this.put(this.IS, Pair.of(6, oG.a(this.IX).inventoryStats.weapons));
      this.put(this.IT, Pair.of(3, oG.a(this.IX).inventoryStats.rods));
      this.put(this.IU, Pair.of(4, oG.a(this.IX).inventoryStats.armor));
      this.put(this.IW, Pair.of(4, oG.a(this.IX).inventoryStats.equipment));
   }
}

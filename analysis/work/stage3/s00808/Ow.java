package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.joml.Vector3fc;

public class Ow extends NK {
   private static final List<PM> aDs = new ArrayList<>();
   private static final int aDt = 16;

   public Ow() {
      super(1);
      this.aCF.addAll(aDs);
      this.aCl = 16;
   }

   @Override
   public void a(Vector3fc var1) {
      this.b(var1);
      this.size *= 1.5F;
   }

   static {
      for (int var0 = 0; var0 < 16; var0++) {
         PM var1 = NJ.dk("sonic_boom_" + var0);
         aDs.add(var1);
      }
   }
}

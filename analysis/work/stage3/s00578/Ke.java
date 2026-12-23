package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class Ke {
   private final List<zu<?>> Jw;
   private final float aog;
   private final float aoh;
   private final float xPosition;

   public Ke(List<zu<?>> var1, float var2, float var3, float var4) {
      this.Jw = new ArrayList<>(var1);
      this.aog = var2;
      this.aoh = var3;
      this.xPosition = var4;
   }

   public List<zu<?>> getItems() {
      return this.Jw;
   }

   public float Ks() {
      return this.aog;
   }

   public float Kt() {
      return this.aoh;
   }

   public float Ku() {
      return this.xPosition;
   }
}

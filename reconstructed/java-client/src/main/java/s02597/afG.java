package net.badlion.a;
import mc.*;

import java.lang.reflect.InvocationTargetException;


public enum afG {
   ARROW(LC.cW("Arrow Accuracy"), afE.class),
   ROD(LC.cW("Rod Accuracy"), afE.class, aBS.v1_8),
   WTAP(LC.cW("W-Tap Accuracy"), afE.class, aBS.v1_8),
   POTION(LC.cW("Pot Accuracy"), afE.class, aBS.v1_8),
   HEALTH_REGEN(LC.cW("Health Regenerated"), afF.class);

   private final String niceName;
   private final Class<? extends afD> classType;
   private final aBS minVersion;
   private final aBS maxVersion;

   private afG(String var3, Class<? extends afD> var4) {
      this(var3, var4, null, null);
   }

   private afG(String var3, Class<? extends afD> var4, aBS var5) {
      this(var3, var4, var5, var5);
   }

   private afG(String var3, Class<? extends afD> var4, aBS var5, aBS var6) {
      this.niceName = var3;
      this.classType = var4;
      this.minVersion = var5;
      this.maxVersion = var6;
   }

   @Override
   public String toString() {
      return LC.translate(this.niceName);
   }

   public boolean shouldShow(aBS var1) {
      boolean var2 = true;
      if (this.minVersion != null) {
         int var3 = var1.ordinal();
         var2 = this.minVersion.ordinal() >= var3;
         if (this.maxVersion != null) {
            var2 = var2 && this.maxVersion.ordinal() <= var3;
         }
      }

      return var2;
   }

   public afD createNew() throws NoSuchMethodException, InstantiationException, IllegalAccessException, InvocationTargetException {
      return this.classType.getConstructor(afG.class).newInstance(this);
   }

   public Class<? extends afD> getClassType() {
      return this.classType;
   }
}

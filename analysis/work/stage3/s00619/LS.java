package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import org.joml.Vector3i;

public class LS implements LX {
   private final Me atx = new Me();
   private final Md aty = new Md();
   private final Mh atz = new Mh();
   private final Consumer<Boolean> atA;

   public LS(Consumer<Boolean> var1) {
      this.atA = var1;
   }

   @Override
   public void a(Vector3i var1, LZ var2, ByteBuffer var3, ByteBuffer var4, int var5, int[] var6) {
      if (var3 != null) {
         this.atx.a(var1, var2, var3, var6);
      }

      if (var4 != null) {
         this.atx.a(var1, var4, var5);
      }
   }

   @Override
   public void a(Vector3i var1, LZ var2) {
      this.atx.a(var1, var2);
   }

   @Override
   public void MP() {
      this.atx.Nk();
   }

   @Override
   public void MQ() {
      this.atx.MQ();
   }

   @Override
   public void a(Mo[] var1) {
      int var2 = 0;

      for (int var3 = LZ.VALUES.length; var2 < var3; var2++) {
         LZ var4 = LZ.VALUES[var2];
         Mo var5 = var1[var2];
         LT var6 = this.aty.b(var4);
         if (var5.size() == 0) {
            var6.clear();
         } else {
            this.atz.a(var5, var6, this.atx);
         }
      }
   }

   @Override
   public void a(LZ var1, int var2, double var3, double var5, double var7, boolean var9) {
      if (this.atx.isDirty()) {
         this.atA.accept(false);
         this.atx.Nl();
      }

      this.aty.b(var1).a(var9 ? -1 : var2, var3, var5, var7, var9);
   }

   @Override
   public List<String> MR() {
      return Collections.emptyList();
   }
}

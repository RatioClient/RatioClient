package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.lwjgl.opengl.GL11;

public class aFC {
   private final Map<Integer, aFB> cyF = new HashMap<>();
   private final aFD cyG;

   public aFC() {
      if (Nf.isSupported()) {
         this.cyG = new aFF();
      } else {
         this.cyG = new aFE();
      }
   }

   public aFB b(int var1, int var2, int var3, float var4) {
      aFB var5 = this.cyF.computeIfAbsent(var1, var3x -> this.bT(var2, var3));
      if (!var5.ei() && var5.Cv() != var4) {
         var5.av(var4);
         this.cyG.a(var1, var5);
      }

      return var5;
   }

   private aFB bT(int var1, int var2) {
      int var3 = GL11.glGenTextures();
      db.iW.cw(var3);
      GL11.glTexImage2D(3553, 0, 32856, var1, var2, 0, 6408, 5121, (ByteBuffer)null);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      db.iW.cw(db.iW.aeP());
      return new aFB(var3, var1, var2);
   }

   private void a(aFB var1) {
      GL11.glDeleteTextures(var1.Da());
   }

   public void cleanUp() {
      this.cyF.values().forEach(this::a);
      this.cyF.clear();
      this.cyG.cleanUp();
   }
}

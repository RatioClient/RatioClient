package net.badlion.a;
import mc.*;
import mc.adf;
import mc.ave;
import mc.avh;


import java.util.BitSet;
import net.optifine.shaders.Shaders;

public class aRv implements Ut {
   aRw a = new aRw();

   public WE Wg() {
      return this.a;
   }

   public void VZ() {
      ave.A().t.a(avh.a.FAST_RENDER, 0);
   }

   public boolean Wa() {
      return Shaders.isShadowPass;
   }

   public void Wb() {
      if (Config.isShaders()) {
         Shaders.disableTexture2D();
      }
   }

   public void Wc() {
      if (Config.isShaders()) {
         Shaders.enableTexture2D();
      }
   }

   public void Wd() {
   }

   public void We() {
   }

   public void Wf() {
   }

   public void a(Thread var1) {
      throw new UnsupportedOperationException("Method needs implementation");
   }

   public String Wh() {
      return Shaders.getShaderPackName();
   }

   public BitSet a(Object var1, Object var2) {
      bht var3 = (bht)var1;
      adf var4 = (adf)var2;
      return var3.b.getAnimatedSprites(var4);
   }

   public void Wi() {
      ave.A().t.ofRenderRegions = false;
      ave.A().g.a();
   }

   public Object Wj() {
      return Config.getTextureMap();
   }

   public aRw a() {
      return this.a;
   }
}

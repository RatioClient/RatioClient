package net.optifine.player;
import mc.*;


import java.util.Map;
import java.util.Set;

// blb<pr>: the obfuscator stripped the interface Signature from the class
// file (javap shows raw 'implements blb'), but the original parameterized it —
// bjl.a(<V,U extends blb<V>>) inference cannot accept a raw implementor, and
// the truth register bytecode calls bln.a:(Lblb;)Z successfully.
public class PlayerItemsLayer implements blb<pr> {
   private bln renderPlayer = null;

   public PlayerItemsLayer(bln var1) {
      this.renderPlayer = var1;
   }

   public void a(pr var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.renderEquippedItems(var1, var8, var4);
   }

   protected void renderEquippedItems(pr var1, float var2, float var3) {
      if (Config.isShowCapes() && !var1.ax() && var1 instanceof bet) {
         bet var4 = (bet)var1;
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.C();
         bfl.o();
         bbr var5 = this.renderPlayer.g();
         PlayerConfigurations.renderPlayerItems(var5, var4, var2, var3);
         bfl.p();
      }
   }

   public boolean b() {
      return false;
   }

   public static void register(Map var0) {
      Set var1 = var0.keySet();
      boolean var2 = false;

      for (Object var4 : var1) {
         Object var5 = var0.get(var4);
         if (var5 instanceof bln) {
            bln var6 = (bln)var5;
            var6.a(new PlayerItemsLayer(var6));
            var2 = true;
         }
      }

      if (!var2) {
         Config.warn("PlayerItemsLayer not registered");
      }
   }
}

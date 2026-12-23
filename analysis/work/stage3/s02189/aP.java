package net.badlion.a;
import mc.*;

import com.mojang.authlib.GameProfile;
import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.buffer.Unpooled;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;

public class aP extends afR {
   public aP() {
      this.bcs = new aO(this);
      this.Nh = new aR(this);
   }

   @Override
   public boolean dH() {
      return ave.A().h != null;
   }

   @Override
   public void dI() {
      ave.A().a(new ct());
   }

   @Override
   public void dJ() {
      if (ave.A().m instanceof ct) {
         ave.A().a(new aPT(yQ.Aj()));
      }
   }

   @Override
   public afZ a(ain var1, afW var2) {
      ByteBuf var3 = null;

      try {
         var3 = Unpooled.wrappedBuffer(var1.getPacketData());
         em var4 = new em(var3);
         int var5 = var4.e();
         ff var6;
         if (var2 == afW.LOGIN) {
            var6 = el.d.a(fg.b, var5);
         } else {
            var6 = el.b.a(fg.b, var5);
         }

         var6.a(var4);
         return new aN(var6);
      } catch (Exception var11) {
         var11.printStackTrace();
      } finally {
         if (var3 != null) {
            var3.release();
         }
      }

      return null;
   }

   @Override
   public void a(afZ var1, byte[] var2) {
      aN var3 = (aN)var1;
      super.a(var1, var2);
      if (this.isRecording() && var3.dD() instanceof he) {
         ff var4 = ((aO)this.bcs).y(ave.A().h);
         this.d(new aN(var4));
      }
   }

   @Override
   protected void a(ConcurrentLinkedQueue<aih> var1) {
      var1.add(new aih(0L, new aN(new jg(new GameProfile(UUID.nameUUIDFromBytes(new byte[16]), "Player")))));
   }

   @Override
   public void a(afZ var1) {
      aN var2 = (aN)var1;
      if (var2.dD() instanceof ip) {
         bew var3 = ave.A().h;
         int var4 = ns.c(var3.s * 32.0);
         int var5 = ns.c(var3.t * 32.0);
         int var6 = ns.c(var3.u * 32.0);
         int var7 = ns.d(var3.y * 256.0F / 360.0F);
         int var8 = ns.d(var3.z * 256.0F / 360.0F);
         hz var9 = new hz(var3.F(), var4, var5, var6, (byte)var7, (byte)var8, var3.C);
         hf var10 = new hf(var3, (byte)var7);
         this.a(new aN(var9), new aN(var10));
      }

      if (var2.dD() instanceof iy) {
         bew var11 = ave.A().h;
         fq var12 = new fq(var11, 0);
         this.e(new aN(var12));
      }

      super.a(var1);
   }
}

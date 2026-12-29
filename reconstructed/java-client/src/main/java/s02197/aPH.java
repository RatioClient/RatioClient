package net.badlion.a;

import java.util.List;
import mc.*;
import mc.bgr.b;
import mc.adp;
import mc.adr;
import mc.avc;
import mc.wn;
import mc.zx;


import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.badlion.client.Wrapper;
import org.jetbrains.annotations.NotNull;

public class aPH implements Wd {
   public static boolean cVK = false;
   private static final wn cVL = new aPI(new bdb(null, new adp(0L, adp.a.b, false, false, adr.b), 0, null, null), new GameProfile(new UUID(0L, 0L), ""));
   private final bjh cVM;
   private final bln cVN;

   public aPH(bjh var1) {
      this.cVM = var1;
      this.cVN = new bln(null);
   }

   @Override
   public void a(@NotNull Vg var1, int var2, int var3) {
      this.a(var1, var2, var3, true, true);
   }

   @Override
   public void a(@NotNull Vg var1, int var2, int var3, boolean var4, boolean var5) {
      bfl.j();
      bfl.E();
      this.cVM.e.a(bmh.g);
      this.cVM.e.b(bmh.g).b(false, false);
      bfl.B();
      bfl.d();
      bfl.a(516, 0.1F);
      bfl.l();
      bfl.b(770, 771);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      avc.c();
      zx var6 = ((aOO)var1).bJi();
      boq var7 = this.cVM.a().a(var6);
      bfl.b((float)var2, (float)var3, 0.0F);
      bfl.b(8.0F, 8.0F, 0.0F);
      bfl.a(1.0F, 1.0F, -1.0F);
      bfl.a(0.5F, 0.5F, 0.5F);
      if (var7.c()) {
         bfl.a(40.0F, 40.0F, 40.0F);
         bfl.b(210.0F, 1.0F, 0.0F, 0.0F);
         bfl.b(-135.0F, 0.0F, 1.0F, 0.0F);
         bfl.e();
      } else {
         bfl.a(64.0F, 64.0F, 64.0F);
         bfl.b(180.0F, 1.0F, 0.0F, 0.0F);
         bfl.f();
      }

      var7.f().a(b.e);
      aEq.setTransform(var5 ? net.badlion.clientcommon.util.aV.GUI : null);
      net.badlion.clientcommon.mods.render.cq var8 = Wrapper.getInstance().getActiveModProfile().getShinypots();
      var8.cdL = var4;
      this.cVM.a(var6, var7);
      var8.cdL = false;
      bfl.c();
      bfl.C();
      bfl.f();
      bfl.F();
      this.cVM.e.a(bmh.g);
      this.cVM.e.b(bmh.g).a();
      avc.a();
      bfl.i();
   }

   @Override
   public void a(Vt var1, Vg var2, int var3, int var4, String var5) {
      this.cVM.a(((aOW)var1).bJk(), ((aOO)var2).bJi(), var3, var4, var5);
   }

   @Override
   public void a(@NotNull Vg var1, Wb var2) {
      zx var3 = ((aOO)var1).bJi();
      cVL.c(3, var3);
      new bks(((aPG)var2).bJt()).a(cVL, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      cVL.c(3, null);
   }

   public aQl a(@NotNull Vg var1, int var2, String var3) {
      for (blb var5 : (List<blb>)this.cVN.getLayerRenderers()) {
         if (var5 instanceof bkn) {
            zx var6 = ((aOO)var1).bJi();
            return new aQl(((bkn)var5).getArmorResource(null, var6, var2, var3));
         }
      }

      return null;
   }
}

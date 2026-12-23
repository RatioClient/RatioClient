package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.stream.Collectors;
import net.badlion.client.mods.misc.Perspective;
import net.badlion.clientcommon.util.Pair;

public class aPb implements Vw {
   private final biu ef;

   public aPb(biu var1) {
      this.ef = var1;
   }

   @Override
   public double acs() {
      return this.ef.o - amV.aOD().x();
   }

   @Override
   public double act() {
      return this.ef.p - amV.aOD().y();
   }

   @Override
   public double acu() {
      return this.ef.q - amV.aOD().z();
   }

   @Override
   public float getPlayerViewY() {
      return db.minecraft.getGameSettings().ahf() == 2 ? 180.0F + Perspective.getYaw() : Perspective.getYaw();
   }

   @Override
   public float getPlayerViewX() {
      return db.minecraft.getGameSettings().ahf() == 2 ? -Perspective.getPitch() : Perspective.getPitch();
   }

   @Override
   public float acv() {
      return this.getPlayerViewX();
   }

   @Override
   public float acw() {
      return this.getPlayerViewY();
   }

   @Override
   public float acx() {
      return this.getPlayerViewX();
   }

   @Override
   public float acy() {
      return this.getPlayerViewY();
   }

   @Override
   public void dG(boolean var1) {
      this.ef.t = var1;
   }

   @Override
   public Wa acz() {
      biv var1 = this.ef.a(ave.A().h);
      return var1 instanceof bln ? new aPE(((bln)var1).g()) : null;
   }

   @Override
   public double g(UI var1) {
      return var1.f(this.ef.c.getBadlionEntity());
   }

   @Override
   public boolean h(UI var1) {
      return this.a(var1.XC());
   }

   @Override
   public boolean a(Xi var1) {
      return ave.A().o.capturedFrustum == null ? true : ave.A().o.capturedFrustum.a((aug)var1.ajk());
   }

   @Override
   public boolean c(float var1, float var2, float var3, float var4, float var5, float var6) {
      return false;
   }

   @Override
   public boolean d(float var1, float var2, float var3, float var4, float var5, float var6) {
      return false;
   }

   @Override
   public int i(UI var1) {
      float var2 = db.minecraft.UR().ake();
      return ((aOq)var1).bJe().b(var2);
   }

   @Override
   public List<Pair<Xk, Integer>> acA() {
      return ave.A().g.x.values().stream().map(var0 -> Pair.of(new aQt(var0.b()), var0.c())).collect(Collectors.toList());
   }

   @Override
   public double acB() {
      return 0.0;
   }
}

package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class arv extends aiP {
   private static final aCN bTv = new aCN(-16711936);
   private static final aCN bTw = new aCN(-1442775296);
   private static final Vector3ic bTx = new Vector3i(-101, 70, 14);
   private static final Vector3ic bTy = new Vector3i(-98, 70, 24);
   private static final Vector3ic bTz = new Vector3i(-98, 73, 32);
   private static final double bTA = bTx.distanceSquared(bTy);
   private static final double bTB = bTx.distanceSquared(bTz);
   private static final List<Vector3ic> bTC = Lists.newArrayList(
      new Vector3ic[]{
         new Vector3i(-96, 76, 31),
         new Vector3i(-99, 77, 32),
         new Vector3i(-102, 75, 32),
         new Vector3i(-106, 77, 31),
         new Vector3i(-109, 75, 30),
         new Vector3i(-112, 76, 28),
         new Vector3i(-115, 77, 25),
         new Vector3i(-117, 76, 22),
         new Vector3i(-118, 76, 19),
         new Vector3i(-119, 75, 15),
         new Vector3i(-119, 77, 12),
         new Vector3i(-118, 76, 9)
      }
   );
   private final transient List<arv.a> bTD = new ArrayList<>();
   private final transient Set<UUID> bTE = new HashSet<>();
   private transient boolean bTd = false;
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean accountPing = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean makeZombiesInvis = new MutableBoolean(false);
   @aiG
   private final transient ajZ.a bTj = new ajZ.a().aHW().hq("[NPC] Carnival Cowboy: Good luck, pal!").a((var1, var2) -> this.bTd = true);
   @aiG
   private final transient ajZ.a bTk = new ajZ.a().aHW().hq("                             Zombie Shootout").a((var1, var2) -> this.e(null));

   public arv() {
      super(aiO.EVENTS);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Carnival Zombie Shootout Helpers"), this.enabled), this.aDV(), var1)
         .b(this.enabled.isTrue(), new Zh(LC.b("Account Ping"), this.accountPing), new Zh(LC.b("Make Zombies Invisible"), this.makeZombiesInvis));
   }

   @aiG
   private void e(fX var1) {
      if (this.bTd) {
         this.bTd = false;
         this.bTD.clear();
      }
   }

   @aiG
   private void d(eV var1) {
      if (this.bTd) {
         UI var2 = var1.kw();
         if (var2.Xf() && var2 instanceof UO) {
            double var3 = var2.a(bTx);
            if (!(var3 > bTB) && !(var3 < bTA)) {
               this.bTE.add(var2.WI());
               this.bTD.add(new arv.a((UO)var2));
            }
         }
      }
   }

   @aiG
   private void f(fT var1) {
      if (this.bTd) {
         this.bTD.forEach(var1x -> var1x.ge(this.accountPing.isTrue()));
      }
   }

   @aiG
   private void d(fY var1) {
      if (this.bTd) {
         for (Vector3ic var3 : bTC) {
            XX var4 = db.minecraft.kA().k(db.minecraft.Vr().T(var3.x(), var3.y(), var3.z()));
            if (var4.alW().alU().orElse(null) == UX.LIT_REDSTONE_LAMP) {
               net.badlion.clientcommon.util.ci.a(var3, bTw, true, true, var1.lY());
               net.badlion.clientcommon.util.ci.a(var3, bTv, 3.0F, false, false, var1.lY());
            }
         }

         Iterator var15 = this.bTD.iterator();

         while (var15.hasNext()) {
            arv.a var16 = (arv.a)var15.next();
            if (var16.isDead()) {
               var15.remove();
               this.bTE.remove(var16.aLx());
            } else {
               aCN var17 = var16.getColor();
               if (var17 != null) {
                  double var5 = var16.getX();
                  double var7 = var16.getY();
                  double var9 = var16.lg();
                  double var11 = var16.XD() ? 0.3 : 0.6;
                  double var13 = var16.XD() ? 0.975 : 1.95;
                  net.badlion.clientcommon.util.ci.a(
                     var5 - var11 / 2.0, var7, var9 - var11 / 2.0, var11, var13, var11, var17.brk().dL(0.4F), true, true, var1.lY()
                  );
                  net.badlion.clientcommon.util.ci.a(var5 - var11 / 2.0, var7, var9 - var11 / 2.0, var11, var13, var11, var17, false, 2.0F, true, var1.lY());
               }
            }
         }
      }
   }

   public boolean x(UI var1) {
      return this.bTd && this.isEnabled() && !this.makeZombiesInvis.isFalse() ? this.bTE.contains(var1.WI()) : false;
   }

   @Override
   public boolean isEnabled() {
      return this.enabled.isTrue() && super.isEnabled();
   }

   private static class a {
      private final UO bTF;
      private final Vector3d pos;
      private final Vector3d bTG;
      private final Deque<Vector3dc> bTH = new ArrayDeque<>(10);
      private long bTI = System.currentTimeMillis();

      public a(UO var1) {
         this.bTF = var1;
         this.pos = new Vector3d(var1.Xu(), var1.Xv(), var1.Xw());
         this.bTG = new Vector3d(var1.lO(), var1.lP(), var1.lQ());
      }

      public void ge(boolean var1) {
         double var2 = net.badlion.clientcommon.mods.render.cJ.bgo() + 200;
         if (!var1) {
            var2 = 0.0;
         }

         this.pos.set(this.getX(), this.getY(), this.lg());
         Vector3d var4 = new Vector3d(this.bTF.lO() - this.bTF.Xu(), this.bTF.lP() - this.bTF.Xv(), this.bTF.lQ() - this.bTF.Xw());
         this.bTH.addLast(var4);
         if (this.bTH.size() > 10) {
            this.bTH.removeFirst();
         }

         Vector3d var5 = new Vector3d();
         this.bTH.forEach(var5::add);
         var5.div(this.bTH.size());
         this.bTG.set(this.bTF.lO() + var5.x() * var2 / 50.0, this.bTF.lP() + var5.y() * var2 / 50.0, this.bTF.lQ() + var5.z() * var2 / 50.0);
         this.bTI = System.currentTimeMillis();
      }

      public double getX() {
         long var1 = System.currentTimeMillis();
         float var3 = XG.v((float)(var1 - this.bTI) / 50.0F, 0.0F, 1.0F);
         return this.pos.x() * (1.0F - var3) + this.bTG.x() * var3;
      }

      public double getY() {
         long var1 = System.currentTimeMillis();
         float var3 = XG.v((float)(var1 - this.bTI) / 50.0F, 0.0F, 1.0F);
         return this.pos.y() * (1.0F - var3) + this.bTG.y() * var3;
      }

      public double lg() {
         long var1 = System.currentTimeMillis();
         float var3 = XG.v((float)(var1 - this.bTI) / 50.0F, 0.0F, 1.0F);
         return this.pos.z() * (1.0F - var3) + this.bTG.z() * var3;
      }

      public boolean isDead() {
         return this.bTF.isDead();
      }

      public aCN getColor() {
         Vg var1 = this.bTF.cI(4);
         if (!var1.isEmpty() && var1.kC() != null) {
            Vl var2 = var1.kC().aaB().orElse(null);
            if (var2 == null) {
               return null;
            } else {
               switch (var2) {
                  case DIAMOND_HELMET:
                     return akr.a.DIAMOND.getColor();
                  case GOLDEN_HELMET:
                     return akr.a.GOLD.getColor();
                  case IRON_HELMET:
                     return akr.a.IRON.getColor();
                  case LEATHER_HELMET:
                     return akr.a.WOOD.getColor();
                  default:
                     return null;
               }
            }
         } else {
            return null;
         }
      }

      public boolean XD() {
         return this.bTF.XD();
      }

      public UUID aLx() {
         return this.bTF.WI();
      }
   }
}

package net.badlion.a;
import mc.*;

import java.util.Optional;

public class aly {
   private final alw btG;

   public aly(alw var1) {
      this.btG = var1;
   }

   public void a(aCE var1) {
      if (!var1.aQL().equals(db.minecraft.UP().WI())) {
         db.jp
            .m(
               () -> {
                  if (this.btG.B(var1.aQL()).isPresent()) {
                     String var2 = var1.getType();
                     switch (var2) {
                        case "PLAYER_LOCATION":
                           alX var13 = (alX)db.iR.fromJson(var1.bqI(), alX.class);
                           Optional var17 = this.btG.B(var13.getUuid());
                           if (!var17.isPresent()) {
                              return;
                           }

                           alB var20 = (alB)var17.get();
                           if (var20.aLy().isPresent()) {
                              return;
                           }

                           var20.h(var13.getX(), var13.getY(), var13.lg(), var13.aLX());
                           break;
                        case "ROOM_SECRETS":
                           alZ var12 = (alZ)db.iR.fromJson(var1.bqI(), alZ.class);
                           alH var16 = this.btG.br(var12.getX(), var12.getY());
                           if (var16 == null) {
                              return;
                           }

                           var16.fz(var12.aLZ());
                           var16.fA(var12.getMax());
                           break;
                        case "ROOMID_ROT":
                           alY var11 = (alY)db.iR.fromJson(var1.bqI(), alY.class);
                           alH var15 = this.btG.br(var11.getX(), var11.getY());
                           if (var15 == null || var15.aLS()) {
                              return;
                           }

                           var15.hF(var11.getId());
                           var15.a(var15.aLP());
                           if (this.btG.bvi == null) {
                              var15.a(var11.aLA());
                              if (var15.aLH() == alK.ONE_BY_ONE && !var15.aLE().isEmpty()) {
                                 var15.aLE().get(0).a(var11.aLA());
                              }
                           }
                           break;
                        case "EARLYIN_ROOM":
                           if (this.btG.bvi != null) {
                              return;
                           }

                           alV var10 = (alV)db.iR.fromJson(var1.bqI(), alV.class);
                           alH var14 = new alH(this.btG, var10.aLA());

                           for (int[] var7 : var10.getComponents()) {
                              alH var8 = this.btG.br(var7[0], var7[1]);
                              if (var8 != null) {
                                 var14 = var8;
                                 var8.aLN();
                                 var8.a(var10.aLA());
                                 break;
                              }
                           }

                           var14.b(alE.ADJACENT);

                           for (int[] var21 : var10.getComponents()) {
                              var14.c(net.badlion.a.ama.a(var21[0], var21[1], this.btG));
                           }
                           break;
                        case "EARLYIN_UNKNOWN":
                           if (this.btG.bvi != null) {
                              return;
                           }

                           alW var9 = (alW)db.iR.fromJson(var1.bqI(), alW.class);
                           alH var5 = this.btG.br(var9.getX(), var9.getY());
                           if (var5 != null) {
                              return;
                           }

                           alH var6 = new alH(this.btG, alL.UNKNOWN);
                           var6.b(alE.ADJACENT);
                           var6.c(net.badlion.a.ama.a(var9.getX(), var9.getY(), this.btG));
                           break;
                        case "EARLYIN_DOOR":
                           if (this.btG.bvi != null) {
                              return;
                           }

                           alU var4 = (alU)db.iR.fromJson(var1.bqI(), alU.class);
                           this.btG
                              .c(
                                 new alG(
                                    this.btG,
                                    alL.NORMAL,
                                    net.badlion.a.ama.a(var4.aLT(), var4.aLU(), this.btG),
                                    net.badlion.a.ama.a(var4.aLV(), var4.aLW(), this.btG)
                                 )
                              );
                     }
                  }
               }
            );
      }
   }

   public void i(String var1, Object var2) {
      aCF var3 = new aCF(var1, db.iR.toJsonTree(var2).getAsJsonObject());
      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("BETTERMAP_BROADCAST_DATA_SERVERBOUND", var3);
   }
}

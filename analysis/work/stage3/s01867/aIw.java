package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.util.Pair;

class aIw implements Runnable {
   aIw(aIv var1) {
      this.cBB = var1;
   }

   @Override
   public void run() {
      while (true) {
         try {
            net.badlion.clientcommon.util.cx var1 = (net.badlion.clientcommon.util.cx)aIv.a(this.cBB).getAndSet(null);
            if (var1 != null) {
               aID var2 = new aID();
               var2.requestType = aIC.GET_CATEGORIES;
               String var3 = db.getInstance().getWrapper().contactOnlineResourcePacks(db.iR.toJson(var2));
               aIE var4 = (aIE)db.iR.fromJson(var3, aIE.class);
               if (var4.success) {
                  var1.update(var4.categories);
               } else {
                  aIv.eR().error("Failed to load RP24 categories : " + var4.reason);
               }
            }

            Pair var14 = (Pair)aIv.b(this.cBB).getAndSet(null);
            if (var14 != null) {
               aID var15 = (aID)var14.getA();
               String var16 = db.getInstance().getWrapper().contactOnlineResourcePacks(db.iR.toJson(var15));
               if (var15.requestType != aIC.GET_RESOURCE_PACKS_BY_CATEGORY) {
                  aII var5 = (aII)db.iR.fromJson(var16, aII.class);
                  if (var5.success) {
                     aIv.a(this.cBB, var5.resourcePacks);
                     ((net.badlion.clientcommon.util.cx)var14.getB()).update(var5.resourcePacks);
                     this.cBB.cBy.clear();

                     for (aIM var7 : var5.resourcePacks) {
                        var7.thumbnailKey = "rp_24_" + var7.rp_id;
                        this.cBB.cBy.add(var7);

                        for (aIM.a var9 : var7.screenshots) {
                           StringBuilder var10001 = new StringBuilder().append("rp_24_ss_");
                           Integer var10 = aIv.cBv;
                           aIv.cBv = aIv.cBv + 1;
                           var9.screenshotKey = var10001.append(var10).toString();
                        }
                     }
                  } else {
                     aIv.eR().error("Failed to load RP24 packs for " + var15 + " : " + var5.reason);
                     ((net.badlion.clientcommon.util.cx)var14.getB()).update(null);
                  }
               } else {
                  aIF var17 = (aIF)db.iR.fromJson(var16, aIF.class);
                  if (var17.success) {
                     aIv.a(this.cBB, var17.category.data);
                     ((net.badlion.clientcommon.util.cx)var14.getB()).update(var17.category.data);
                     this.cBB.cBy.clear();

                     for (aIM var19 : var17.category.data) {
                        var19.thumbnailKey = "rp_24_" + var19.rp_id;
                        this.cBB.cBy.add(var19);

                        for (aIM.a var21 : var19.screenshots) {
                           StringBuilder var23 = new StringBuilder().append("rp_24_ss_");
                           Integer var22 = aIv.cBv;
                           aIv.cBv = aIv.cBv + 1;
                           var21.screenshotKey = var23.append(var22).toString();
                        }
                     }
                  } else {
                     aIv.eR().error("Failed to load RP24 packs by category for " + var15 + " : " + var17.reason);
                     ((net.badlion.clientcommon.util.cx)var14.getB()).update(null);
                  }
               }
            }
         } catch (Throwable var13) {
            aIv.eR().error("Failed to execute RP24 native : " + var13.getMessage(), var13);
         }

         try {
            Thread.sleep(1L);
         } catch (InterruptedException var12) {
            return;
         }
      }
   }
}

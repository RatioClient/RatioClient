package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aFX {
   public static final List<String> czp = new ArrayList<>(Arrays.asList("1.16", "1.17", "1.18", "1.19", "1.20"));
   public static final File czq = new File(db.minecraft.UE(), "BLClient-Datapacks");
   public static final File czr = new File(db.minecraft.UE(), "resourcepacks/DataPacks");
   private static final Logger LOGGER = LogManager.getLogger(aFX.class);
   private final transient Executor aqO = aBu.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("DataPack Thread #%d").build());
   private final Set<Long> czs = new HashSet<>();
   private final Set<Long> czt = new HashSet<>();

   public void b(aFS var1) {
      if (!this.czs.contains(var1.getId())) {
         try {
            aFU var2 = new aFU(var1.getId(), aFU.a.VIEW);
            db.getInstance().getWrapper().incrementPackStat(db.iR.toJson(var2));
            this.czs.add(var1.getId());
         } catch (Exception var3) {
            LOGGER.error("Failed to update like status of datapack: " + var3.getMessage());
         }
      }
   }

   public void a(aFS var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      boolean var3 = !var1.bxi();

      try {
         aFU var4 = new aFU(var1.getId(), var3 ? aFU.a.LIKE : aFU.a.UNLIKE);
         String var5 = db.getInstance().getWrapper().incrementPackStat(db.iR.toJson(var4));
         net.badlion.clientcommon.type.cosmetics.response.f var6 = (net.badlion.clientcommon.type.cosmetics.response.f)db.iR
            .fromJson(var5, net.badlion.clientcommon.type.cosmetics.response.f.class);
         if (var6 != null && var6.isSuccess()) {
            var1.hu(var3);
            var2.update(var3);
         } else {
            var2.update(null);
         }
      } catch (Exception var7) {
         LOGGER.error("Failed to update like status of datapack: " + var7.getMessage());
      }
   }

   public void c(aFS var1) {
      try {
         aFU var2 = new aFU(var1.getId(), aFU.a.DOWNLOAD);
         db.getInstance().getWrapper().incrementPackStat(db.iR.toJson(var2));
         this.czt.add(var1.getId());
      } catch (Exception var3) {
         LOGGER.error("Failed to update download status of datapack: " + var3.getMessage());
      }
   }

   public void a(String var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<Boolean> var3, boolean var4) {
      File var5 = var4 ? czq : czr;
      this.a(var1, var2, var3, var5);
   }

   private void a(String var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<Boolean> var3, File var4) {
      this.aqO.execute(new aFY(this, var4, var1, var3, var2));
   }

   public boolean d(aFS var1) {
      return this.czs.contains(var1.getId());
   }

   public boolean e(aFS var1) {
      return this.czt.contains(var1.getId());
   }

   public void resetCache() {
      this.czt.clear();
      this.czs.clear();
   }
}

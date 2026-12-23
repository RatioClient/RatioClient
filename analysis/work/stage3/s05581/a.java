package net.badlion.clientcommon.type.cosmetics.response;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.aBN;
import net.badlion.a.aCU;
import net.badlion.a.aDo;
import net.badlion.a.aNH;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

@aBN
public class a {
   private static final Logger LOGGER = LogManager.getLogger(a.class);
   private final List<aCU> cosmetics = new ArrayList<>();
   private final transient AtomicBoolean needsUpdate = new AtomicBoolean(true);
   private transient aDo userCosmetics;
   private transient Map<aNH, List<aCU>> ownedCosmeticCache;

   public void gt() {
      LOGGER.info("Updating active cosmetics list...");
      this.ownedCosmeticCache = new EnumMap<>(aNH.class);
      ArrayList var1 = new ArrayList();

      for (aCU var3 : this.cosmetics) {
         List var4 = this.ownedCosmeticCache.computeIfAbsent(var3.brv(), var0 -> new ArrayList<>());
         var4.add(var3);
         if (var3.isActive()) {
            var1.add(var3);
         }
      }

      this.userCosmetics = new aDo(var1);
      this.needsUpdate.set(false);
   }

   public List<aCU> buK() {
      return this.cosmetics;
   }

   public void ht(boolean var1) {
      this.needsUpdate.set(var1);
   }

   public aDo bwP() {
      if (this.needsUpdate.get()) {
         this.gt();
      }

      return this.userCosmetics;
   }

   @NotNull
   public List<aCU> i(aNH var1) {
      if (this.needsUpdate.get()) {
         this.gt();
      }

      List var2 = this.ownedCosmeticCache.get(var1);
      return var2 != null ? var2 : Collections.emptyList();
   }
}

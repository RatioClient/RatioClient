package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aEJ {
   private static final Logger LOGGER = LogManager.getLogger(aEJ.class);
   private static final Set<aCW> cxV = new HashSet<>();
   private static final Map<String, aEJ.a<?>> cxW = new HashMap<>();

   public static void a(aCX var0) {
      LOGGER.info("Loading particles");
      cxW.put("money_particle", new aEK(Oh.class));
      cxW.put("warden_particle", new aEV(Ow.class));
      cxW.put("sun_particle", new aEZ(NN.class));
      cxW.put("moon_particle", new aFa(NN.class));
      cxW.put("dragon_fire_particle", new aFb(NP.class));
      cxW.put("fire_boots_particle", new aFc(NV.class));
      cxW.put("lightning_boots_particle", new aFd(NN.class));
      cxW.put("bubble_boots_particle", new aFe(NN.class));
      cxW.put("lightning_projectile_particle", new aFf(NH.class));
      cxW.put("fire_projectile_particle", new aEL(NH.class));
      cxW.put("bubble_projectile_particle", new aEM(NH.class));
      cxW.put("flower_particle", new aEN(Oa.class));
      cxW.put("heart_particle", new aEO(NN.class));
      cxW.put("heart_particle_alt", new aEP(NN.class));
      cxW.put("skull_particle", new aEQ(NN.class));
      cxW.put("snow_particle", new aER(Or.class));
      cxW.put("water_particle", new aES(Oy.class));
      cxW.put("sun_fire_particle", new aET(NS.class));
      Map var1 = var0.bsD();

      for (Entry var3 : var1.entrySet()) {
         aCW var4 = (aCW)var3.getKey();
         aNM var5 = (aNM)var3.getValue();
         aOh var6 = var5.bHK();
         if (var6 != null) {
            if (var6.bIT()) {
               cxW.put(g(var4), new aEU(NQ.class, var6));
            } else {
               cxW.put(g(var4), new aEW(NL.class, var6));
            }
         }
      }

      cxW.put("power_up", new aEX(NT.class));
      cxW.put("money", new aEY(aFh.class));
      LOGGER.info("Loaded {} particles", cxW.size());
   }

   public aEJ.a<? extends NH> ar(aCU var1) {
      return (aEJ.a<? extends NH>)cxW.get(g(var1.brK()));
   }

   public boolean as(aCU var1) {
      return cxW.containsKey(g(var1.brK()));
   }

   public boolean b(int var1, aNH var2) {
      return cxW.containsKey(g(new aCW(var1, var2)));
   }

   private static String g(aCW var0) {
      if (cxV.contains(var0)) {
         return null;
      } else {
         aNM var1 = db.getInstance().eY().a(var0);
         if (var1 == null) {
            cxV.add(var0);
            LOGGER.debug("No particle provider for cosmetic {}", var0);
            return null;
         } else {
            String var2 = var1.bHS();
            if (var2 != null) {
               return var2;
            } else if (var1.bHK() != null) {
               return var0.brv() + "_" + var0.bru();
            } else {
               LOGGER.debug("No particle provider for cosmetic {}", var0);
               cxV.add(var0);
               return null;
            }
         }
      }
   }

   public abstract static class a<P extends NH> {
      public final Class<? extends NH> cxY;

      public a(Class<P> var1) {
         this.cxY = var1;
      }

      public abstract P b(aFj var1);
   }
}

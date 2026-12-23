package net.badlion.a;
import mc.*;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Pj {
   private static final Logger LOGGER = LogManager.getLogger(Pj.class);
   private final int dimension;
   private final Set<Integer> aFx = new HashSet<>();
   private final List<Pi> aFy = new ArrayList<>();

   public Pj(int var1) {
      this.dimension = var1;
   }

   public void c(WK var1) {
      String[] var2 = new String[]{"optifine/sky/world", "mcpatcher/sky/world"};

      for (String var6 : var2) {
         int var7 = -1;

         while (true) {
            if (!this.aFx.contains(var7)) {
               String var8 = var6 + this.dimension;
               String var9 = "sky" + (var7 < 0 ? "" : var7);
               Properties var10 = this.a(var1, var8 + "/" + var9 + ".properties");
               if (var10 != null) {
                  this.a(var1, var8, var9, var10);
                  this.aFx.add(var7);
               } else if (var7 > 0) {
                  break;
               }
            }

            var7++;
         }
      }
   }

   private void a(WK var1, String var2, String var3, Properties var4) {
      try {
         Pi var5 = new Pi(var2, var3, var4);

         try (InputStream var6 = var1.s(db.jd.dY(var5.getSource()))) {
            var5.h(ImageIO.read(var6));
         } catch (FileNotFoundException var21) {
            LOGGER.error("Could not find sky texture: " + var5.getSource());
         } catch (Exception var22) {
            LOGGER.error("Could not load sky texture!", var22);
         }

         this.aFy.add(var5);
      } catch (Exception var23) {
         LOGGER.error("Could not load in custom sky map!", var23);
      }
   }

   private Properties a(WK var1, String var2) {
      Properties var3 = new Properties();

      try (InputStream var4 = var1.s(db.jd.dY(var2))) {
         if (var4 != null) {
            var3.load(var4);
            return var3;
         }
      } catch (FileNotFoundException var20) {
      } catch (Exception var21) {
         LOGGER.error("Could not load sky properties file!", var21);
      }

      return null;
   }

   public List<Pi> SG() {
      return this.aFy;
   }

   public int getDimension() {
      return this.dimension;
   }
}

package net.badlion.a;
import mc.*;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Stream;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class anD implements anB<anC> {
   private static final Logger LOGGER = LogManager.getLogger(anD.class);
   private final List<anC> points = new ArrayList<>();

   @Override
   public Stream<anC> aPZ() {
      return this.points.stream();
   }

   public void b(anC var1) {
      this.points.add(var1);
   }

   public Stream<anC> a(int var1, int var2, int var3, double var4) {
      return this.aPZ().filter(var5 -> var5.ag(var1, var2, var3) < var4);
   }

   public String aQa() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      DataOutputStream var2 = new DataOutputStream(var1);
      var2.writeInt(1);
      var2.writeInt(this.points.size());

      for (anC var4 : this.points) {
         var4.a(var2);
      }

      HashSet var6 = new HashSet();

      for (anC var5 : this.points) {
         var5.aPY().forEach(var2x -> {
            Pair var3 = Pair.of(var5, var2x);
            Pair var4x = Pair.of(var2x, var5);
            if (!var6.contains(var3) && !var6.contains(var4x)) {
               var6.add(var3);
            }
         });
      }

      var2.writeInt(var6.size());

      for (Pair var9 : var6) {
         ((anC)var9.getA()).a(var2);
         ((anC)var9.getB()).a(var2);
      }

      return Base64.getEncoder().encodeToString(var1.toByteArray());
   }

   public static anD ib(String var0) {
      anD var1 = new anD();
      DataInputStream var2 = new DataInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(var0)));
      int var3 = var2.readInt();
      if (var3 != 1) {
         throw new IOException("Invalid data version!");
      } else {
         int var4 = var2.readInt();

         for (int var5 = 0; var5 < var4; var5++) {
            var1.b(anC.f(var2));
         }

         HashMap var10 = new HashMap();

         for (anC var7 : var1.points) {
            var10.put(var7, var7);
         }

         int var11 = var2.readInt();

         for (int var12 = 0; var12 < var11; var12++) {
            anC var8 = (anC)var10.get(anC.f(var2));
            anC var9 = (anC)var10.get(anC.f(var2));
            if (var8 != null && var9 != null) {
               var8.a(var9);
               var9.a(var8);
            }
         }

         return var1;
      }
   }

   public static anD ic(String var0) {
      try {
         InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/pathfinding/" + var0 + ".blcpf");
         return ib(IOUtils.toString(var1));
      } catch (NullPointerException | IllegalArgumentException | IOException var2) {
         LOGGER.error("Failed to load pathfinding graph " + var0, var2);
         return new anD();
      }
   }
}

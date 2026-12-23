package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class aiW implements Vq.a {
   private static final Cache<String, Runnable> biW = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();

   public static String F(Runnable var0) {
      String var1 = UUID.randomUUID().toString();
      biW.put(var1, var0);
      return "/blccommandaction " + var1;
   }

   @Override
   public String getCommandName() {
      return "blccommandaction";
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return "/blccommandaction <id>";
   }

   @Override
   public List<String> abM() {
      return new ArrayList<>();
   }

   @Override
   public void i(String[] var1) {
      if (var1.length != 0) {
         String var2 = var1[0];
         Runnable var3 = (Runnable)biW.getIfPresent(var2);
         if (var3 != null) {
            var3.run();
         }
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return new ArrayList<>();
   }

   @Override
   public boolean isEnabled() {
      return true;
   }
}

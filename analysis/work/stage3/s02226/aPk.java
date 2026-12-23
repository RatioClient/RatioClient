package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aPk implements VB {
   private static final Logger logger = LogManager.getLogger();
   private final bmj cVa;
   private final Executor Qz = aBu.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("Texture Manager Thread %d").build());
   private final Map<WJ, aPk.a> cVb = new ConcurrentHashMap<>();

   public aPk(bmj var1) {
      this.cVa = var1;
   }

   @Override
   public void q(WJ var1) {
      try {
         this.cVa.a(((aQl)var1).getResourceLocation());
      } catch (Exception var3) {
         LogManager.getLogger().warn("Something went wrong binding a texture: " + var1.ais(), var3);
      }
   }

   @Override
   public WJ c(String var1, BufferedImage var2) {
      try {
         return new aQl(this.bJm().a(var1, new blz(var2)));
      } catch (Exception var4) {
         LogManager.getLogger().warn("Error loading texture : " + var4.getMessage(), var4);
         var4.printStackTrace();
         return null;
      }
   }

   @Override
   public WG aS(int var1, int var2) {
      try {
         return new aQj(new blz(var1, var2));
      } catch (Exception var4) {
         LogManager.getLogger().warn("Something went wrong creating a dynamic texture!", var4);
         return null;
      }
   }

   @Override
   public WJ a(String var1, WG var2) {
      return new aQl(this.cVa.a(var1, ((aQj)var2).bJC()));
   }

   @Override
   public void r(WJ var1) {
      this.cVa.c(((aQl)var1).getResourceLocation());
   }

   public bmj bJm() {
      return this.cVa;
   }

   @Override
   public int b(WJ var1, boolean var2) {
      jy var3 = ((aQl)var1).getResourceLocation();
      Object var4 = this.cVa.b(var3);
      if (var4 == null && var2) {
         var4 = new bme(var3);
         this.cVa.a(var3, (bmk)var4);
      }

      return var4 == null ? -1 : var4.b();
   }

   @Override
   public Color acN() {
      return null;
   }

   private static class a {
      private final BufferedImage bufferedImage;
      private final boolean hH;
      private final boolean hI;

      private a(BufferedImage var1, boolean var2, boolean var3) {
         this.bufferedImage = var1;
         this.hH = var2;
         this.hI = var3;
      }
   }
}

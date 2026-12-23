package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import javax.imageio.ImageIO;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.lwjgl.opengl.GL11;

public class atV extends net.badlion.clientcommon.mods.render.bF {
   private static final ExecutorService cgl = aBu.newFixedThreadPool(4, new ThreadFactoryBuilder().setNameFormat("Map Choose Thread #%d").build());
   private static final ConcurrentLinkedQueue<Pair<atV.b, BufferedImage>> cgm = new ConcurrentLinkedQueue<>();
   private transient Class<? extends atT> cgn;
   private transient atT cgo;
   private transient WJ cgp = db.jd.dY("blc/textures/slideout/mods/choosemap/default_border.png");
   private transient WJ cgq = db.jd.dY("blc/textures/slideout/mods/choosemap/red_border.png");
   private transient Map<String, Integer> cgr = new HashMap<>();
   public static final int cgs = 60;
   public static final int padding = 2;
   public static final int width = 618;
   public static final int height = 60;
   private final transient List<atV.b> cgt = new ArrayList<>();

   public atV(Class<? extends atT> var1) {
      super("ChooseMap", "", false);

      try {
         this.cgn = var1;
         this.cgo = (atT)var1.newInstance();
         this.h(new net.badlion.a.b(l.MIDDLE_CENTER, 0.5F, 0.5F, 618.0F, 60.0F, 1920, 1080));
         this.setShowInModslist(false);
      } catch (IllegalAccessException | InstantiationException var3) {
         var3.printStackTrace();
      }
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      this.registerEvent(net.badlion.clientcommon.event.a.MOTION_UPDATE);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.SINGLEPLAYER_JOIN);
      this.registerEvent(net.badlion.clientcommon.event.a.SERVER_JOIN);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
         if (var1 instanceof net.badlion.a.fa && ((net.badlion.a.fa)var1).kM() == 0 && !db.getInstance().fD().isOpen()) {
            int var2 = yQ.aD(db.minecraft.kY());
            int var3 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
            if (var2 >= this.getX() && var2 <= this.getX() + this.getWidth() && var3 >= this.getY() && var3 <= this.getY() + this.getHeight()) {
               synchronized (this.cgt) {
                  int var5 = (618 - (this.cgt.size() * 62 - 2)) / 2;

                  for (atV.b var7 : this.cgt) {
                     if (var2 <= this.getX() + (var5 + 60) * this.getScaleX() && var2 >= this.getX() + var5 * this.getScaleX()) {
                        if (this.cgo == null) {
                           break;
                        }

                        int var8 = 0;

                        for (atV.b var10 : this.cgt) {
                           if (var10.selected) {
                              var8++;
                           }
                        }

                        if ((var7.selected || var8 < 3) && this.cgt.size() != 1) {
                           this.cgo.c(var7.cgv, var7.selected);
                           var7.selected = !var7.selected;
                        }
                        break;
                     }

                     var5 += 62;
                  }
               }
            }
         }

         if (var1 instanceof fC && this.isEnabled()) {
            if (this.cgt.size() > 1 && (db.minecraft.US() == null || db.minecraft.US().afJ() != Wk.BADLION_OVERLAY)) {
               db.minecraft.k(db.jd.abP().acM());
            }

            while (!cgm.isEmpty()) {
               Pair var15 = cgm.poll();
               int var17 = GL11.glGenTextures();
               net.badlion.clientcommon.util.j.b(var17, (BufferedImage)var15.getB(), false, false);
               db.getInstance().getWrapper().getActiveModProfile().getChooseMap().cgr.put(((atV.b)var15.getA()).cgv, var17);
            }

            this.aDY();
            db.iW.r(1.0F, 1.0F, 999999.0F);
            synchronized (this.cgt) {
               int var18 = (618 - (this.cgt.size() * 62 - 2)) / 2;

               for (atV.b var21 : this.cgt) {
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  db.iW.aem();
                  db.iW.adZ();
                  if (this.cgr.containsKey(var21.cgv)) {
                     db.iW.cw(this.cgr.get(var21.cgv));
                     db.iY.b(var18, 0, 60.0F, 60.0F, 60, 60, 60.0F, 60.0F);
                  }

                  db.jl.a(var21.selected ? this.cgq : this.cgp);
                  db.iY.b(var18, 0, 0.0F, 0.0F, 60, 60, 60.0F, 60.0F);
                  byte var24 = 12;
                  int var27 = db.badlionFontRenderer.a(var21.cgu, var24, net.badlion.clientcommon.util.h.a.TEXT);
                  int var28 = (60 - var27) / 2;
                  db.badlionFontRenderer.a(var18 + var28, 60 - var24 - 2, var21.cgu, var24, net.badlion.clientcommon.util.h.a.TEXT);
                  var18 += 62;
               }

               int var20 = 0;

               for (atV.b var25 : this.cgt) {
                  if (var25.selected) {
                     var20++;
                  }
               }

               String var23 = "§fSperre noch §e" + (3 - var20) + "§f weitere Map" + (3 - var20 == 1 ? "" : "s") + "..";
               if (var20 >= 3) {
                  var23 = "Warten..";
               }

               if (this.cgt.size() > 1) {
                  this.a(var23, 309.0, -30.0);
               } else if (this.cgt.size() == 1) {
                  this.a("Ausgewählte Karte: " + this.cgt.get(0).cgu, 309.0, -30.0);
               }

               int var26 = 15 - (int)(System.currentTimeMillis() - db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhx().bhd()) / 1000;
               if (var26 > 0 && this.cgt.size() > 1) {
                  this.a("§fNoch §c" + var26 + "§f Sekunde" + (var26 == 1 ? "" : "n"), 309.0, 90.0);
               }

               if (this.cgt.size() == 1) {
               }

               this.aDZ();
            }
         }

         if (var1 instanceof fJ || var1 instanceof fM) {
            this.disable();
         }

         super.onEvent(var1);
      }
   }

   public static BufferedImage kK(String var0) {
      try {
         URLConnection var1 = new URL(var0).openConnection();
         var1.addRequestProperty("User-Agent", "Mozilla/4.76");
         var1.connect();
         InputStream var2 = var1.getInputStream();
         return ImageIO.read(var2);
      } catch (Exception var3) {
         return null;
      }
   }

   public Map<String, Integer> getTextures() {
      return this.cgr;
   }

   public void bhw() {
      synchronized (this.cgt) {
         this.cgt.clear();
      }
   }

   public void a(atV.b var1) {
      synchronized (this.cgt) {
         this.cgt.add(var1);
      }
   }

   public atV.b kL(String var1) {
      synchronized (this.cgt) {
         for (atV.b var4 : this.cgt) {
            if (var4.cgv.equals(var1)) {
               return var4;
            }
         }

         return null;
      }
   }

   public atT bhx() {
      return this.cgo;
   }

   public void bhy() {
      try {
         this.cgo = this.cgn.newInstance();
      } catch (IllegalAccessException | InstantiationException var2) {
         var2.printStackTrace();
      }
   }

   public void disable() {
      db.getInstance().getWrapper().getActiveModProfile().getShowTimeIcon().bhC();
      db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhy();
      db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhw();
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().bhE().clear();
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().kJ("");
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().kO("");
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().bhE().clear();
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().kJ("");
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().kO("");
      db.getInstance().getWrapper().getActiveModProfile().getShowTimeIcon().setEnabled(false);
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersRight().setEnabled(false);
      db.getInstance().getWrapper().getActiveModProfile().getShowUsersLeft().setEnabled(false);
      db.getInstance().getWrapper().getActiveModProfile().getChooseMap().setEnabled(false);
      if (db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
         db.getInstance().getWrapper().getActiveModProfile().getScoreboard().setForceDisabled(false);
      }
   }

   public void a(String var1, double var2, double var4) {
      db.badlionFontRenderer
         .a(
            (int)(var2 - db.badlionFontRenderer.a(var1, 12.0F, net.badlion.clientcommon.util.h.a.TEXT) / 2),
            (int)var4,
            var1,
            12.0F,
            net.badlion.clientcommon.util.h.a.TEXT
         );
   }

   public static enum a {
      NONE,
      OPEN_URL,
      SUGGEST_COMMAND,
      RUN_COMMAND;
   }

   public static class b {
      private String cgu;
      private String cgv;
      private String cgw;
      private boolean selected;

      public b(String var1, String var2) {
         this.cgv = var1;
         this.cgw = var2;
         atV.cgl.submit(new atW(this, var1));
         this.cgu = this.cgv.substring(0, 1).toUpperCase(Locale.ROOT) + this.cgv.substring(1, this.cgv.length());
      }
   }
}

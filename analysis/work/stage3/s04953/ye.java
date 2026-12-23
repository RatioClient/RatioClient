package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.Locale;

@aBN
public class ye {
   private static int imagePanelId = 0;
   private final transient int id = imagePanelId++;
   private String title = "";
   private int color;
   private String colorString = "0xFFFFFFFF";
   private int hoverColor;
   private String hoverColorString = "0xFFFFFFFF";
   private boolean fade = false;
   private String imageUrl;
   private boolean darkenImage = true;
   private transient gN textureKey;
   private String urlRedirect = "https://badlion.net";
   private transient boolean initTextures = false;
   private boolean panorama = false;
   private Xe facing = Xe.DOWN;
   private float blurriness;

   public void init() {
      Color var1 = net.badlion.clientcommon.util.W.mo(this.colorString.substring(2));
      this.color = (int)Long.parseLong(String.format(Locale.ROOT, "%02x%02x%02x%02x", var1.getAlpha(), var1.getRed(), var1.getGreen(), var1.getBlue()), 16);
      var1 = net.badlion.clientcommon.util.W.mo(this.hoverColorString.substring(2, this.colorString.length()));
      this.hoverColor = (int)Long.parseLong(String.format(Locale.ROOT, "%02x%02x%02x%02x", var1.getAlpha(), var1.getRed(), var1.getGreen(), var1.getBlue()), 16);
      this.textureKey = gO.b("main_menu_panel_" + this.id, this.imageUrl).U(true).oN();
   }

   public void yN() {
      if (this.textureKey != null) {
         db.jl.mg(this.textureKey.nz());
         this.textureKey = null;
      }
   }

   public void aB(boolean var1) {
      if (this.textureKey == null) {
         gO var2 = gO.b("main_menu_panel_" + this.id, this.imageUrl).U(true);
         if (var1) {
            this.textureKey = var2.oN();
         } else {
            this.textureKey = var2.oM();
         }
      }
   }

   public boolean yO() {
      return this.initTextures;
   }

   public void aC(boolean var1) {
      this.initTextures = var1;
   }

   public gN getTextureKey() {
      return this.textureKey;
   }

   public String getTitle() {
      return this.title;
   }

   public String yP() {
      return this.urlRedirect;
   }

   public String bC(String var1) {
      return XR.a(this.urlRedirect, "announcements", "minecraft", var1);
   }

   public String yQ() {
      return this.imageUrl;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof ye && this.id == ((ye)var1).id;
   }

   public boolean yR() {
      return this.panorama;
   }

   public Xe kJ() {
      return this.facing;
   }

   public float yS() {
      return this.blurriness;
   }
}

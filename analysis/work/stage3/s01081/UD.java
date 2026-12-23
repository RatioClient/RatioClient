package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class UD {
   private final List<UD> children;
   private String name;
   private UD.a aLf;
   private UD aLg;
   private String path;
   private String aLh = null;
   private String aLi = null;
   private boolean isNew = false;
   private boolean toggled = false;

   public UD(String var1, UD.a var2) {
      this.name = var1;
      this.aLf = var2;
      this.children = new ArrayList<>();
   }

   public String getName() {
      return this.name;
   }

   public void setName(String var1) {
      this.name = var1;
      this.setPath(this.path.substring(0, this.path.lastIndexOf(47) + 1));
      if (this.aLf != UD.a.DIRECTORY) {
         this.aLf = db.minecraft.VM().a(false, this.name);
      }
   }

   public void h(UD var1) {
      this.aLg = var1;
   }

   public UD Wo() {
      return this.aLg;
   }

   public UD.a Wp() {
      return this.aLf;
   }

   public List<UD> getChildren() {
      return this.children;
   }

   public void setPath(String var1) {
      this.path = var1 + this.name;

      for (UD var3 : this.children) {
         var3.setPath(this.path + "/");
         var3.h(this);
      }
   }

   public String getPath() {
      return this.path;
   }

   public void dM(String var1) {
      this.aLh = var1;
   }

   public boolean Wq() {
      return this.isNew || this.aLi != null && !this.aLi.equals(this.aLh);
   }

   public void dN(String var1) {
      this.aLi = var1;
   }

   public String Wr() {
      return this.aLi;
   }

   public void dy(boolean var1) {
      this.isNew = var1;
      if (!var1 && this.aLg != null) {
         this.aLg.dy(false);
      }
   }

   public boolean Ws() {
      return this.isNew;
   }

   public boolean BY() {
      return this.toggled;
   }

   public void bC(boolean var1) {
      this.toggled = var1;
   }

   public static enum a {
      DIRECTORY(false),
      MC_FUNCTION(true),
      JSON(true),
      PNG(false),
      MCMETA(true),
      UNKNOWN(false);

      private final boolean allowEdit;

      private a(boolean var3) {
         this.allowEdit = var3;
      }

      public boolean isAllowEdit() {
         return this.allowEdit;
      }
   }
}

package net.badlion.a;
import mc.*;

import java.util.List;

@aNJ
public class aNW {
   public String classImpl;
   public String id;
   public String title;
   public int looping = 1;
   public List<String> props;
   public String nextId;
   public boolean supportsRunning;

   public String bIp() {
      return this.classImpl;
   }

   public String getId() {
      return this.id;
   }

   public String getTitle() {
      return this.title;
   }

   public int bIq() {
      return this.looping;
   }

   public List<String> bIr() {
      return this.props;
   }

   public String getNextId() {
      return this.nextId;
   }

   public boolean bIs() {
      return this.supportsRunning;
   }

   public void setClassImpl(String var1) {
      this.classImpl = var1;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void ju(int var1) {
      this.looping = var1;
   }

   public void aS(List<String> var1) {
      this.props = var1;
   }

   public void no(String var1) {
      this.nextId = var1;
   }

   public void hW(boolean var1) {
      this.supportsRunning = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNW)) {
         return false;
      } else {
         aNW var2 = (aNW)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.bIq() != var2.bIq()) {
            return false;
         } else if (this.bIs() != var2.bIs()) {
            return false;
         } else {
            String var3 = this.bIp();
            String var4 = var2.bIp();
            if (var3 == null ? var4 == null : var3.equals(var4)) {
               String var5 = this.getId();
               String var6 = var2.getId();
               if (var5 == null ? var6 == null : var5.equals(var6)) {
                  String var7 = this.getTitle();
                  String var8 = var2.getTitle();
                  if (var7 == null ? var8 == null : var7.equals(var8)) {
                     List var9 = this.bIr();
                     List var10 = var2.bIr();
                     if (var9 == null ? var10 == null : var9.equals(var10)) {
                        String var11 = this.getNextId();
                        String var12 = var2.getNextId();
                        return var11 == null ? var12 == null : var11.equals(var12);
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNW;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + this.bIq();
      var2 = var2 * 59 + (this.bIs() ? 79 : 97);
      String var3 = this.bIp();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      String var4 = this.getId();
      var2 = var2 * 59 + (var4 == null ? 43 : var4.hashCode());
      String var5 = this.getTitle();
      var2 = var2 * 59 + (var5 == null ? 43 : var5.hashCode());
      List var6 = this.bIr();
      var2 = var2 * 59 + (var6 == null ? 43 : var6.hashCode());
      String var7 = this.getNextId();
      return var2 * 59 + (var7 == null ? 43 : var7.hashCode());
   }

   @Override
   public String toString() {
      return "Emote(classImpl="
         + this.bIp()
         + ", id="
         + this.getId()
         + ", title="
         + this.getTitle()
         + ", looping="
         + this.bIq()
         + ", props="
         + this.bIr()
         + ", nextId="
         + this.getNextId()
         + ", supportsRunning="
         + this.bIs()
         + ")";
   }
}

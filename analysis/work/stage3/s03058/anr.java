package net.badlion.a;
import mc.*;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.commons.codec.binary.Base64;

public class anr implements aQR {
   @Override
   public Object ia(String var1) {
      try {
         return db.minecraft.Vp().f(new ByteArrayInputStream(Base64.decodeBase64(var1)));
      } catch (IOException var3) {
         return null;
      }
   }

   @Override
   public Object e(byte[] var1) {
      try {
         return db.minecraft.Vp().f(new ByteArrayInputStream(var1));
      } catch (IOException var3) {
         return null;
      }
   }

   @Override
   public Set<String> J(Object var1) {
      VN var2 = (VN)var1;
      return var2.ady();
   }

   @Override
   public Object a(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 10) ? null : var3.en(var2);
   }

   @Override
   public List<Object> b(Object var1, String var2) {
      VN var3 = (VN)var1;
      if (!var3.m(var2, 9)) {
         return null;
      } else {
         VO var4 = var3.em(var2);
         if (var4 == null) {
            return null;
         } else {
            ArrayList var5 = new ArrayList();

            for (int var6 = 0; var6 < var4.adA(); var6++) {
               Object var7 = var4.da(var6);
               if (var7 == null) {
                  var7 = var4.cZ(var6);
               }

               var5.add(var7);
            }

            return var5;
         }
      }
   }

   @Override
   public String c(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 8) ? null : var3.getString(var2);
   }

   @Override
   public Integer d(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 3) ? null : var3.ek(var2);
   }

   @Override
   public Long e(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 4) ? null : var3.getLong(var2);
   }

   @Override
   public Double f(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 6) ? null : var3.getDouble(var2);
   }

   @Override
   public Boolean g(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 1) ? null : var3.getByte(var2) == 1;
   }

   @Override
   public byte[] h(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 7) ? null : var3.getByteArray(var2);
   }

   @Override
   public boolean i(Object var1, String var2) {
      VN var3 = (VN)var1;
      return var3.ej(var2);
   }

   @Override
   public Byte j(Object var1, String var2) {
      VN var3 = (VN)var1;
      return !var3.m(var2, 1) ? null : var3.getByte(var2);
   }
}

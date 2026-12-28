package mc;

import com.google.gson.JsonParseException;
import mc.et.a;
import java.util.List;
import net.badlion.clientcommon.util.bQ;
import net.minecraft.server.MinecraftServer;
import org.apache.commons.lang3.mutable.MutableInt;

public class aln extends akw {
   public final eu[] a = new eu[]{new fa(""), new fa(""), new fa(""), new fa("")};
   public int f = -1;
   private boolean g = true;
   private wn h;
   private final n i = new n();
   public final List<MutableInt> renderIdList = bQ.iB(4);
   public final String[] formattedText = new String[4];
   public final String[] unformattedText = new String[4];

   static n a(aln var0) {
      return var0.i;
   }

   @Override
   public void b(dn var1) {
      super.b(var1);

      for (int var2 = 0; var2 < 4; var2++) {
         String var3 = eu.a.a(this.a[var2]);
         var1.a("Text" + (var2 + 1), var3);
      }

      this.i.b(var1);
   }

   @Override
   public void a(dn var1) {
      this.g = false;
      super.a(var1);
      aln$1 var2 = new aln$1(this);

      for (int var3 = 0; var3 < 4; var3++) {
         String var4 = var1.j("Text" + (var3 + 1));

         try {
            eu var5 = eu.a.a(var4);

            try {
               this.a[var3] = ev.a(var2, var5, (pk)null);
            } catch (bz var7) {
               this.a[var3] = var5;
            }
         } catch (JsonParseException var8) {
            this.a[var3] = new fa(var4);
         }
      }

      this.i.a(var1);

      for (int var9 = 0; var9 < 4; var9++) {
         this.formattedText[var9] = null;
         this.unformattedText[var9] = null;
      }
   }

   @Override
   public ff y_() {
      eu[] var1 = new eu[4];
      System.arraycopy(this.a, 0, var1, 0, 4);
      return new hw(this.b, this.c, var1);
   }

   @Override
   public boolean F() {
      return true;
   }

   public boolean b() {
      return this.g;
   }

   public void a(boolean var1) {
      this.g = var1;
      if (!var1) {
         this.h = null;
      }
   }

   public void a(wn var1) {
      this.h = var1;
   }

   public wn c() {
      return this.h;
   }

   public boolean b(wn var1) {
      aln$2 var2 = new aln$2(this, var1);

      for (int var3 = 0; var3 < this.a.length; var3++) {
         ez var4 = this.a[var3] == null ? null : this.a[var3].b();
         if (var4 != null && var4.h() != null) {
            et var5 = var4.h();
            if (var5.a() == et.a.c) {
               MinecraftServer.N().P().a(var2, var5.b());
            }
         }
      }

      return true;
   }

   public n d() {
      return this.i;
   }
}

package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class aPY implements Wy {
   private static final Function<aum, Ww> ik = new aPZ();
   private static final auu.a[] cWm = auu.a.values();
   private final auo cWn;

   public aPY(auo var1) {
      this.cWn = var1;
   }

   @Override
   public Wx dr(int var1) {
      auk var2 = this.cWn.a(var1);
      return var2 == null ? null : new aPX(var2);
   }

   @Override
   public Wz eq(String var1) {
      aul var2 = this.cWn.h(var1);
      return var2 == null ? null : new aQa(var2);
   }

   @Override
   public List<Ww> a(Wx var1) {
      List var2 = (List)this.cWn.i(((aPX)var1).bJA());
      return var2.isEmpty() ? Collections.emptyList() : Lists.transform(var2, ik);
   }

   @Override
   public List<String> agj() {
      ArrayList var1 = new ArrayList();
      auk var2 = this.cWn.a(1);
      if (var2 != null) {
         for (aum var5 : new ArrayList<>(this.cWn.e())) {
            Wz var6 = this.eq(var5.e());
            String var7 = var5.e();
            if (var5.d() != null && var5.d().b().equals(var2.b())) {
               String var8 = "";
               String var9 = WY.getTextWithoutFormattingCodes(var6 == null ? var7 : var6.bd(var7));
               String var10 = ais.bgP.matcher(var9).replaceAll("");
               var8 = var8 + var10;
               var1.add(var8);
            }
         }
      }

      return var1;
   }

   @Override
   public Wz er(String var1) {
      return new aQa(this.cWn.e(var1));
   }

   @Override
   public Ww a(Xl var1, Wx var2) {
      return new aPW(this.cWn.c(var1.ajq(), ((aPX)var2).bJA()));
   }

   @Override
   public Ww a(String var1, Wx var2) {
      return new aPW(this.cWn.c(var1, ((aPX)var2).bJA()));
   }

   @Override
   public Wx a(Xl var1, Wu var2, Xl var3, WA var4) {
      auk var5 = this.cWn.a(var1.ajq(), ((aPU)var2).bJz());
      var5.a(var3.ajq());
      var5.a(var4.toMinecraftEnum(cWm));
      return new aPX(var5);
   }

   @Override
   public void a(int var1, Wx var2) {
      this.cWn.a(var1, ((aPX)var2).bJA());
   }

   @Override
   public boolean a(Xl var1, Wz var2) {
      return this.cWn.a(var1.ajq(), var2.getName());
   }

   @Override
   public Ww b(Xl var1, Wx var2) {
      return new aPW(this.cWn.c(var1.ajq(), ((aPX)var2).bJA()));
   }

   @Override
   public Object agk() {
      return this.cWn;
   }

   @Override
   public Wx es(String var1) {
      auk var2 = this.cWn.b(var1);
      return var2 == null ? null : new aPX(var2);
   }
}

package net.badlion.a;
import mc.*;

public class YS implements YR {
   private static final net.badlion.clientcommon.util.cx<Boolean> aSg = new YT();

   @Override
   public FH a(Zp var1, Yq var2, float var3) {
      return new FH(
         var3,
         var1.getName(),
         var1.getDescription(),
         var1.aoC(),
         var2,
         var1.getFieldName(),
         new Fe(var1.aoU(), "[YOU SHOULD NOT SEE THIS STRING - REPORT TO DEVELOPER]")
      );
   }

   @Override
   public FH a(Zt var1, Yq var2, float var3) {
      return new FH(var3, var1.getName(), var1.getDescription(), var2, var1.getFieldName(), new Fh(var1.aoX()));
   }

   @Override
   public <T> FH a(Ze<T> var1, Yq var2, float var3) {
      if (!var1.aoE() && var1.getValues().length <= 5) {
         return new FH(
            var3, var1.getName(), var1.getDescription(), var1.aoC(), var2, var1.getFieldName(), new IB<>(var1.TK(), var1.getValues(), var1.Dw(), var1.aoB())
         );
      } else {
         Dg var4 = new Dg<>(var1.TK(), var1.getValues(), var1.Dw(), var1.aoB());
         if (var1.aoF() != null) {
            var4.K(var1.aoF());
         }

         return new FH(var3, var1.getName(), var1.getDescription(), var1.aoC(), var2, var1.getFieldName(), var4);
      }
   }

   @Override
   public FH a(Zl var1, Yq var2, float var3) {
      Object var4 = var1.aoQ() != null ? new It(var1.aoR()).n(var1.aoQ()) : new Ir(var1.aoR());
      return new FH(
         var3,
         var1.getName(),
         var1.getDescription(),
         var1.aoC(),
         new YU(this, var1),
         var2,
         var1.getFieldName(),
         ((Iq)var4).D(var1.getMinimum(), var1.getMaximum()).aM(var1.aoS()).aN(var1.getValue())
      );
   }

   @Override
   public FH a(Zn var1, Yq var2, float var3) {
      Object var4 = var1.aoQ() != null ? new It(var1.aoR()).n(var1.aoQ()) : new Ir(var1.aoR());
      FH var5 = new FH(
         var3,
         var1.getName(),
         var1.getDescription(),
         var2,
         var1.getFieldName(),
         new IB<>(var1.aoT(), net.badlion.clientcommon.mods.render.crosshair.b.values(), var1.aoI())
      );
      var5.y(((Iq)((Iq)var4).bT("mod-option-lite-slider")).D(var1.getMinimum(), var1.getMaximum()).aM(var1.aoS()).aN(var1.getValue()));
      return var5;
   }

   @Override
   public FH a(Zk var1, Yq var2, float var3) {
      Object var4 = var1.aoQ() != null ? new It(var1.aoR()).n(var1.aoQ()) : new Ir(var1.aoR());
      FH var5 = new FH(
         var3,
         var1.getName(),
         var1.getDescription(),
         var1.aoC(),
         new YV(this, var1),
         var2,
         var1.getFieldName(),
         new AY(var1.getColor(), var1.aoP()).h(var1.aoI())
      );
      if (var1.aoC() == null || var1.aoC().isTrue()) {
         var5.y(((Iq)((Iq)var4).bT("mod-option-lite-slider")).D(var1.getMinimum(), var1.getMaximum()).aM(var1.aoS()).aN(var1.getValue()));
      }

      return var5;
   }

   @Override
   public FH a(Zo var1, Yq var2, float var3) {
      Object var4 = var1.aoQ() != null ? new It(var1.aoR()).n(var1.aoQ()) : new Ir(var1.aoR());
      FH var5 = new FH(var3, var1.getName(), var2, var1.getFieldName(), new Aw(var1.aoC(), new YW(this, var1)));
      if (var1.aoC() == null || var1.aoC().isTrue()) {
         var5.y(((Iq)((Iq)var4).bT("mod-option-lite-slider")).D(var1.getMinimum(), var1.getMaximum()).aM(var1.aoS()).aN(var1.getValue()));
      }

      return var5;
   }

   @Override
   public FH a(Zj var1, Yq var2, float var3) {
      return new FH(
         var3,
         var1.getName(),
         var1.getDescription(),
         var1.aoC(),
         var1.aoO(),
         null,
         "",
         new AY(var1.getColor(), var1.aoJ(), var1.aoM(), var1.aoN()).h(var1.aoI())
      );
   }

   @Override
   public FH a(Zi var1, Yq var2, float var3) {
      return new FH(var3, var1.getName(), var1.getDescription(), new AY(var1.aoH(), var1.aoI()));
   }

   @Override
   public FH a(Zh var1, Yq var2, float var3) {
      return new FH(var3, var1.getName(), var1.getDescription(), new Aw(var1.aoG(), var1.Dw()));
   }

   @Override
   public FH a(Zr var1, Yq var2, float var3) {
      EI var4 = new EI().ck(var1.getText()).z(var1.Dw());
      var4.Eg().r(var1.aoV());
      var4.Eg().t(var1.aoV());
      var1.u(new YX(this, var4));
      return new FH(var3, var1.getName(), var1.getDescription(), var1.aoC(), var1.aoO(), null, "", var4);
   }
}

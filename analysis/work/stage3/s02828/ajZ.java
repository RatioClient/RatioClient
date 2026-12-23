package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.Nullable;

public class ajZ {
   private final String string;
   private final ake bqq;
   private final Pattern pattern;
   private final List<Supplier<Boolean>> bqr;
   private final boolean bqs;
   private final boolean bqt;
   private final BiFunction<aka, Matcher, Xl> bqu;
   private final BiConsumer<aka, Matcher> bqv;
   private final int type;
   private final List<String> bqw;
   private final boolean bqx;
   private final boolean trim;
   private Matcher matcher;
   private String bqy;

   public ajZ(
      String var1,
      List<String> var2,
      ake var3,
      Pattern var4,
      List<Supplier<Boolean>> var5,
      boolean var6,
      boolean var7,
      BiFunction<aka, Matcher, Xl> var8,
      BiConsumer<aka, Matcher> var9,
      int var10,
      boolean var11,
      boolean var12
   ) {
      this.string = var1;
      this.bqw = var2;
      this.bqq = var3;
      this.pattern = var4;
      this.bqr = var5;
      this.bqs = var6;
      this.bqt = var7;
      this.bqu = var8;
      this.bqv = var9;
      this.type = var10;
      this.bqx = var11;
      this.trim = var12;
   }

   protected String getString() {
      return this.string;
   }

   protected List<String> aHJ() {
      return this.bqw;
   }

   protected ake aHK() {
      return this.bqq;
   }

   protected Pattern getPattern() {
      return this.pattern;
   }

   protected List<Supplier<Boolean>> aHL() {
      return this.bqr;
   }

   protected boolean aHM() {
      return this.bqs;
   }

   protected BiFunction<aka, Matcher, Xl> aHN() {
      return this.bqu;
   }

   protected BiConsumer<aka, Matcher> aHO() {
      return this.bqv;
   }

   protected void a(Matcher var1) {
      this.matcher = var1;
   }

   @Nullable
   protected Matcher aHP() {
      return this.matcher;
   }

   protected int getType() {
      return this.type;
   }

   protected boolean aHQ() {
      return this.bqt;
   }

   protected String aHR() {
      return this.bqy;
   }

   protected void hp(String var1) {
      this.bqy = var1;
   }

   protected boolean aHS() {
      return this.bqx;
   }

   protected boolean aHT() {
      return this.trim;
   }

   public static class a {
      private String string;
      private ake bqq = ake.EQUALS;
      private Pattern pattern;
      private final List<Supplier<Boolean>> bqr = new ArrayList<>();
      private boolean bqs = false;
      private BiFunction<aka, Matcher, Xl> bqu;
      private BiConsumer<aka, Matcher> bqv;
      private int type = 0;
      private List<String> bqw;
      private boolean bqt = false;
      private boolean bqx;
      private boolean trim;

      public ajZ.a a(ake var1, String var2) {
         this.bqq = var1;
         this.string = var2;
         return this;
      }

      public ajZ.a hq(String var1) {
         this.string = var1;
         return this;
      }

      public ajZ.a b(Pattern var1) {
         this.pattern = var1;
         return this;
      }

      @SafeVarargs
      public final ajZ.a a(Supplier<Boolean>... var1) {
         this.bqr.addAll(Arrays.asList(var1));
         return this;
      }

      public ajZ.a aHU() {
         this.bqr.addAll(Arrays.asList(akb.bqA, akb.bqB));
         return this;
      }

      public ajZ.a aHV() {
         this.bqs = true;
         return this;
      }

      public ajZ.a a(BiFunction<aka, Matcher, Xl> var1) {
         this.bqu = var1;
         return this;
      }

      public ajZ.a a(BiConsumer<aka, Matcher> var1) {
         this.bqv = var1;
         return this;
      }

      public ajZ.a fr(int var1) {
         this.type = var1;
         return this;
      }

      public ajZ.a ab(List<String> var1) {
         this.bqw = var1;
         return this;
      }

      public ajZ.a a(ake var1) {
         this.bqq = var1;
         return this;
      }

      public ajZ.a aHW() {
         this.bqt = true;
         return this;
      }

      public ajZ.a aHX() {
         this.type = 2;
         return this;
      }

      public ajZ.a aHY() {
         this.bqx = true;
         return this;
      }

      public ajZ.a aHZ() {
         this.trim = true;
         return this;
      }

      public ajZ aIa() {
         return new ajZ(this.string, this.bqw, this.bqq, this.pattern, this.bqr, this.bqs, this.bqt, this.bqu, this.bqv, this.type, this.bqx, this.trim);
      }
   }
}

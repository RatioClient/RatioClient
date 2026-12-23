package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Optional;
import java.util.Queue;
import java.util.regex.Pattern;

public class asm {
   private static final Pattern bWB = Pattern.compile("[ _,]");
   private static final Pattern bWC = Pattern.compile("[0-9.]");
   private static final Pattern bWD = Pattern.compile("[\\(\\)]");
   private static final Pattern bWE = Pattern.compile("[\\(\\)0-9 _.,kmbtKMBT+\\-*/x^%]");
   private static final HashMap<String, Double> bWF = new HashMap<>();
   private static final DecimalFormat bWG = (DecimalFormat)DecimalFormat.getInstance(Locale.ROOT).clone();

   public static String aq(double var0) {
      if (XG.F(var0, 0.0, 1.0E-8) || Math.abs(var0) >= 1.0E12) {
         return bWG.format(var0);
      } else if (XG.F(var0 % 1.0, 0.0, 1.0E-8)) {
         char var2 = DecimalFormatSymbols.getInstance().getDecimalSeparator();
         return String.format("%,f", var0).split("\\" + var2)[0];
      } else {
         return String.format("%,f", var0).replaceAll("0+$", "");
      }
   }

   public static double jX(String var0) {
      try {
         LinkedList var1 = new LinkedList();

         for (String var5 : var0.toLowerCase(Locale.ROOT).split("")) {
            if (!bWB.matcher(var5).matches()) {
               var1.add(var5);
            }
         }

         Queue var7 = a(var1);
         asm.a var8 = b(var7);
         return var8.baE();
      } catch (Exception var6) {
         return Double.NaN;
      }
   }

   public static Optional<Double> jY(String var0) {
      String var1 = bWE.matcher(var0).replaceAll("");
      if (!var1.isEmpty()) {
         return Optional.empty();
      } else {
         double var2 = jX(var0);
         return Double.isNaN(var2) ? Optional.empty() : Optional.of(var2);
      }
   }

   public static String jZ(String var0) {
      var0 = var0.replaceAll(" ", "");
      boolean var1 = var0.endsWith("=");
      if (var1) {
         var0 = var0.substring(0, var0.length() - 1);
      }

      Double var2 = jY(var0).orElse(null);
      if (var2 == null) {
         return "";
      } else {
         String var3 = aq(var2);
         return (var1 ? " " : WY.GRAY + " = ") + WY.GREEN + var3;
      }
   }

   private static Queue<asm.d> a(Queue<String> var0) {
      LinkedList var1 = new LinkedList();
      asm.d var2 = null;

      while (!var0.isEmpty()) {
         String var3 = (String)var0.remove();
         char var4 = var3.charAt(0);
         if (bWF.containsKey(var3)) {
            asm.d var9 = (asm.d)var1.removeLast();
            ArrayList var10 = new ArrayList();
            var10.add(var9);
            if (var9.baF() == asm.e.GROUP && var9.getValue().equals(")")) {
               int var7 = 1;

               while (var7 > 0 && !var1.isEmpty()) {
                  asm.d var8 = (asm.d)var1.removeLast();
                  var10.add(var8);
                  if (var8.baF() == asm.e.GROUP && var8.getValue().equals(")")) {
                     var7++;
                  }

                  if (var8.baF() == asm.e.GROUP && var8.getValue().equals("(")) {
                     var7--;
                  }
               }
            }

            Collections.reverse(var10);
            if (var1.peekLast() != null && ((asm.d)var1.peekLast()).baF() == asm.e.GROUP && ((asm.d)var1.peekLast()).getValue().equals(")")) {
               var1.add(new asm.d("*", asm.e.OPERATION));
            }

            var1.add(new asm.d("(", asm.e.GROUP));
            var1.addAll(var10);
            var1.add(new asm.d("*", asm.e.OPERATION));
            var1.add(new asm.d(bWF.get(var3)));
            var2 = new asm.d(")", asm.e.GROUP);
            var1.add(var2);
         } else if (!bWC.matcher(var3).matches()) {
            if (bWD.matcher(var3).matches()) {
               if (var2 != null && var2.getValue().equals(")") && var3.equals("(")) {
                  var1.add(new asm.d("*", asm.e.OPERATION));
               }

               if (var2 != null && var2.baF() == asm.e.NUMBER && var3.equals("(")) {
                  var1.add(new asm.d("*", asm.e.OPERATION));
               }

               var2 = new asm.d(var3, asm.e.GROUP);
               var1.add(var2);
            } else {
               var2 = new asm.d(var3, asm.e.OPERATION);
               var1.add(var2);
            }
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(var4);

            while (!var0.isEmpty() && bWC.matcher((CharSequence)var0.peek()).matches()) {
               var5.append((String)var0.remove());
            }

            String var6 = var5.toString();
            if (var2 != null && var2.getValue().equals(")")) {
               var1.add(new asm.d("*", asm.e.OPERATION));
            }

            var2 = new asm.d(var6, asm.e.NUMBER);
            var1.add(var2);
         }
      }

      return var1;
   }

   private static asm.a b(Queue<asm.d> var0) {
      return asm.a.c(var0);
   }

   static {
      bWF.put("k", 1000.0);
      bWF.put("m", 1000000.0);
      bWF.put("b", 1.0E9);
      bWF.put("t", 1.0E12);
      bWG.applyPattern("#.#####E0");
   }

   private abstract static class a {
      private a() {
      }

      public static asm.a c(Queue<asm.d> var0) {
         if (var0.size() == 0) {
            return new asm.c(Double.NaN);
         } else {
            ArrayList var1 = new ArrayList();

            while (!var0.isEmpty()) {
               var1.add(d(var0));
            }

            boolean var2 = true;

            while (var1.size() > 1 && var2) {
               int var3 = -1;
               int var4 = -1;

               for (int var5 = 0; var5 < var1.size(); var5++) {
                  asm.a var6 = (asm.a)var1.get(var5);
                  if (var6 instanceof asm.b) {
                     asm.b var7 = (asm.b)var6;
                     int var8 = var7.getPriority();
                     if (var5 == 0 || var1.get(var5 - 1) instanceof asm.b && !((asm.b)var1.get(var5 - 1)).bWL) {
                        var8 = 4;
                     }

                     if (var8 > var4 && !var7.bWL) {
                        var3 = var5;
                        var4 = var8;
                     }
                  }
               }

               var2 = var3 != -1;
               if (var2) {
                  asm.b var9 = (asm.b)var1.get(var3);
                  if (var3 <= var1.size() - 2) {
                     var9.bWJ = (asm.a)var1.get(var3 + 1);
                     var1.remove(var3 + 1);
                  }

                  if (var3 >= 1) {
                     var9.bWI = (asm.a)var1.get(var3 - 1);
                     if (var9.bWI instanceof asm.b && !((asm.b)var9.bWI).bWL) {
                        var9.bWI = null;
                     } else {
                        var1.remove(var3 - 1);
                     }
                  }

                  var9.bWL = true;
               }
            }

            return (asm.a)var1.get(0);
         }
      }

      private static asm.a d(Queue<asm.d> var0) {
         asm.d var1 = (asm.d)var0.remove();
         switch (var1.baF()) {
            case OPERATION:
               asm.b var2 = new asm.b(null);
               var2.bWK = var1;
               return var2;
            case NUMBER:
               return new asm.c(var1);
            case GROUP:
               LinkedList var3 = new LinkedList();
               int var4 = 1;

               while (var4 > 0) {
                  asm.d var5 = (asm.d)var0.remove();
                  if (var5.getValue().equals(")")) {
                     if (--var4 == 0) {
                        continue;
                     }
                  }

                  if (var5.getValue().equals("(")) {
                     var4++;
                  }

                  var3.add(var5);
               }

               return c(var3);
            default:
               return new asm.c(Double.NaN);
         }
      }

      public abstract double baE();
   }

   private static class b extends asm.a {
      public asm.a bWI = null;
      public asm.a bWJ = null;
      public asm.d bWK = null;
      public boolean bWL = false;

      private b() {
      }

      @Override
      public double baE() {
         String var1 = this.bWK.getValue();
         if (this.bWI == null) {
            if (!var1.equals("+") && !var1.equals("-")) {
               return Double.NaN;
            }

            this.bWI = new asm.c(0.0);
         }

         double var2 = this.bWI.baE();
         double var4 = this.bWJ.baE();
         if (var1.equals("+")) {
            return var2 + var4;
         } else if (var1.equals("-")) {
            return var2 - var4;
         } else if (var1.equals("*") || var1.equals("x")) {
            return var2 * var4;
         } else if (var1.equals("/")) {
            return var2 / var4;
         } else if (var1.equals("%")) {
            return var2 % var4;
         } else {
            return var1.equals("^") ? Math.pow(var2, var4) : Double.NaN;
         }
      }

      public int getPriority() {
         String var1 = this.bWK.getValue();
         if (var1.equals("+")) {
            return 1;
         } else if (var1.equals("-")) {
            return 1;
         } else if (var1.equals("*") || var1.equals("x")) {
            return 2;
         } else if (var1.equals("/")) {
            return 2;
         } else if (var1.equals("%")) {
            return 2;
         } else {
            return var1.equals("^") ? 3 : 0;
         }
      }
   }

   private static class c extends asm.a {
      private asm.d bWM;

      public c(double var1) {
         this.bWM = new asm.d(var1);
      }

      public c(asm.d var1) {
         this.bWM = var1;
      }

      @Override
      public double baE() {
         return this.bWM.baG();
      }
   }

   private static class d {
      private String value = "";
      private asm.e bWN;
      private Double bWO = Double.NaN;

      public d(String var1, asm.e var2) {
         this.value = var1;
         this.bWN = var2;
         if (this.bWN == asm.e.NUMBER) {
            this.bWO = Double.parseDouble(var1);
         }
      }

      public d(double var1) {
         this.bWN = asm.e.NUMBER;
         this.bWO = var1;
      }

      public String getValue() {
         return this.value;
      }

      public asm.e baF() {
         return this.bWN;
      }

      public double baG() {
         return this.bWO;
      }
   }

   private static enum e {
      NUMBER,
      GROUP,
      OPERATION;
   }
}

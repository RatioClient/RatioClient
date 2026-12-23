package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.Objects;

public class aMP implements aJV {
   private final aMQ aJG;
   private String cRv = null;

   public aMP(aMQ var1) {
      this.aJG = var1;
   }

   @Override
   public Object mJ(String var1) {
      if (Objects.equals(this.cRv, var1)) {
         throw new aJU(var1 + " references itself");
      } else {
         switch (var1) {
            case "pi":
               return (float) Math.PI;
            case "true":
               return true;
            case "false":
               return false;
            default:
               aNi var2 = this.aJG.bGK();
               if (var2 != null) {
                  Map var11 = var2.cSJ.get();
                  if (var11 != null) {
                     aNm var4 = (aNm)var11.get(var1);
                     if (var4 != null) {
                        try {
                           Object var5;
                           try {
                              this.cRv = var1;
                              var5 = new aJO(this).a(var4.bGW());
                           } finally {
                              this.cRv = null;
                           }

                           return var5;
                        } catch (aKf | aKe var10) {
                           throw new aJU(var10);
                        }
                     }
                  }
               }

               return null;
         }
      }
   }

   @Override
   public Object r(String var1, Object[] var2) {
      switch (var1) {
         case "sin":
            return (float)Math.sin(((Float)var2[0]).floatValue());
         case "cos":
            return (float)Math.cos(((Float)var2[0]).floatValue());
         case "asin":
            return (float)Math.asin(((Float)var2[0]).floatValue());
         case "acos":
            return (float)Math.acos(((Float)var2[0]).floatValue());
         case "tan":
            return (float)Math.tan(((Float)var2[0]).floatValue());
         case "atan":
            return (float)Math.atan(((Float)var2[0]).floatValue());
         case "atan2":
            return (float)Math.atan2(((Float)var2[0]).floatValue(), ((Float)var2[1]).floatValue());
         case "torad":
            return (float)Math.toRadians(((Float)var2[0]).floatValue());
         case "todeg":
            return (float)Math.toDegrees(((Float)var2[0]).floatValue());
         case "min":
            return Math.min((Float)var2[0], (Float)var2[1]);
         case "max":
            return Math.max((Float)var2[0], (Float)var2[1]);
         case "clamp":
            return Math.max(Math.min((Float)var2[0], (Float)var2[3]), (Float)var2[1]);
         case "abs":
            return Math.abs((Float)var2[0]);
         case "floor":
            return (float)Math.floor(((Float)var2[0]).floatValue());
         case "ceil":
            return (float)Math.ceil(((Float)var2[0]).floatValue());
         case "exp":
            return (float)Math.exp(((Float)var2[0]).floatValue());
         case "frac":
            return ((Float)var2[0]).floatValue() - Math.floor(((Float)var2[0]).floatValue());
         case "log":
            return (float)Math.log(((Float)var2[0]).floatValue());
         case "pow":
            return (float)Math.pow(((Float)var2[0]).floatValue(), ((Float)var2[1]).floatValue());
         case "random":
            return (float)Math.random();
         case "round":
            return (float)Math.round((Float)var2[0]);
         case "signum":
            return Math.signum((Float)var2[0]);
         case "sqrt":
            return (float)Math.sqrt(((Float)var2[0]).floatValue());
         case "fmod":
            return ((Float)var2[0]).floatValue() - Math.floor((Float)var2[0] / (Float)var2[1]) * ((Float)var2[1]).floatValue();
         case "lerp":
            return (Float)var2[1] + (Float)var2[0] * ((Float)var2[2] - (Float)var2[1]);
         case "if":
            return var2[0] ? var2[1] : var2[2];
         case "smooth":
            throw new aJU("'smooth' is not implemented");
         case "between":
            return (Float)var2[0] >= (Float)var2[1] && (Float)var2[0] <= (Float)var2[1];
         case "equals":
            return Math.abs((Float)var2[0] - (Float)var2[1]) <= (Float)var2[2];
         case "in":
            for (int var5 = 1; var5 < var2.length; var5++) {
               if (Objects.equals(var2[0], var2[var5])) {
                  return true;
               }
            }

            return false;
         case "vec2":
            return new float[]{(Float)var2[0], (Float)var2[1]};
         case "vec3":
            return new float[]{(Float)var2[0], (Float)var2[1], (Float)var2[2]};
         case "vec4":
            return new float[]{(Float)var2[0], (Float)var2[1], (Float)var2[2], (Float)var2[3]};
         default:
            throw new aJU("Unknown function " + var1);
      }
   }
}

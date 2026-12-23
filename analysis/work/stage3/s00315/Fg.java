package net.badlion.a;
import mc.*;

public class Fg<T extends Fg<?>> extends Ab<T> {
   private final Fe afK;

   public Fg(String var1, gm var2, String var3) {
      this("", var1, var2, var3);
   }

   public Fg(String var1, String var2, gm var3, String var4) {
      this.bT("transparent-text-keybind-element")
         .d(
            new zu[]{
               ((Ah)new Ah(var2).bT("transparent-text-keybind-element-text")).bT(var1 + "-text"),
               this.afK = new Fe(var3, var4).bT("transparent-text-keybind-element-input").bT(var1 + "-input")
            }
         );
   }

   public Fe Ex() {
      return this.afK;
   }
}

package net.badlion.a;
import mc.*;


/**
 * Reconstructed Badlion-owned class.
 * Original had recursive constructor invocation; this is a fixed version.
 */
public class AC<T extends AC<?>> {
   protected final Ae<?> CF;
   protected net.badlion.clientcommon.util.co<Object> YB;

   public AC() {
      this("");
   }

   public AC(String var1) {
      this(var1, "");
   }

   public AC(String var1, String var2) {
      this.CF = new Ae<Ae<?>>(var1);
      this.YB = net.badlion.clientcommon.util.co.co();
   }

   public AC(gN var1) {
      this(var1 != null ? var1.nz() : null);
   }

   public AC(String var1, gN var2) {
      this(var1, var2 != null ? var2.nz() : null);
   }

   public AC(String var1, String var2, String... var3) {
      this.bT("transparent-icon-button-btn");
      this.c(Kc.TICK);
      if (var3 != null && var3.length > 0) {
         for (String var7 : var3) {
            this.bT(var7 + "-btn");
         }
      }

      this.bT(var1 + "-btn").y(this.CF = new Ae<Ae<?>>(var2).bT("trans");
package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

@aBN
public class aAd {
   private long time;
   private final String className;
   private final String methodName;
   private final int lineNumber;
   private final Map<String, aAd> childMapping = new HashMap<>();

   public aAd() {
      this.className = "";
      this.methodName = "root";
      this.lineNumber = 0;
   }

   public aAd(StackTraceElement var1) {
      this.className = var1.getClassName();
      this.methodName = var1.getMethodName();
      this.lineNumber = var1.getLineNumber();
   }

   public void a(StackTraceElement[] var1, long var2) {
      this.a(var1, var1.length - 1, var2);
   }

   private void a(StackTraceElement[] var1, int var2, long var3) {
      this.time += var3;
      if (var2 != 0) {
         StackTraceElement var5 = var1[var2];
         aAd var6 = this.a(var5);
         var6.a(var1, --var2, var3);
      }
   }

   private aAd a(StackTraceElement var1) {
      String var2 = b(var1);
      aAd var3 = this.childMapping.get(var2);
      if (var3 == null) {
         this.childMapping.put(var2, var3 = new aAd(var1));
      }

      return var3;
   }

   public long getTime() {
      return this.time;
   }

   public String getClassName() {
      return this.className;
   }

   public String getMethodName() {
      return this.methodName;
   }

   public int getLineNumber() {
      return this.lineNumber;
   }

   private static String b(StackTraceElement var0) {
      return var0.getClassName() + "#" + var0.getMethodName() + ":" + var0.getLineNumber();
   }
}

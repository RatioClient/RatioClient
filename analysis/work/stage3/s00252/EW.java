package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;
import java.util.regex.Pattern;

public class EW implements ET {
   private final Pattern afm;
   private final Predicate<Character> afn;

   public EW(String var1, Predicate<Character> var2) {
      this.afm = Pattern.compile(var1);
      this.afn = var2;
   }

   @Override
   public boolean a(CharSequence var1) {
      return this.afm.matcher(var1).matches();
   }

   @Override
   public boolean g(char var1) {
      return this.afn.apply(var1);
   }
}

package net.badlion.a;
import mc.*;

public class DJ<T extends DJ<?>> extends zu<T> {
   private final EI<?> acU;

   public DJ(String var1, At.a var2) {
      this.bT("transparent-browse-file-field")
         .d(
            new zu[]{
               this.acU = new EI<EI<?>>(var1).bT("transparent-browse-file-field-input"),
               ((AO)new AO(LC.b("Browse")).f(var2)).bT("transparent-browse-file-field-browse")
            }
         );
   }

   public EI<?> DD() {
      return this.acU;
   }
}

package net.badlion.a;
import mc.*;

import com.google.common.base.Joiner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public class Fo extends Ab<Fo> {
   private final List<String> tags = new ArrayList<>();
   private Collection<Yq> afY;
   @NotNull
   private final ayS section;

   public Fo(ayS var1) {
      this.afY = var1.bnc();
      this.section = var1;

      for (Yv var3 : var1.getFilters()) {
         this.tags.add(var3.getName());
      }

      this.bT("lite-addmod-mod")
         .d(
            new zu[]{
               new Ae(var1.getIconTextureKey()).bT("lite-addmod-mod-icon"),
               new zt()
                  .bT("lite-addmod-mod-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(var1.getName()).bT("lite-addmod-mod-name"),
                        new Ah(var1.getDescription()).bT("lite-addmod-mod-description"),
                        new zt()
                           .bT("lite-addmod-mod-bottom")
                           .d(
                              new zu[]{
                                 new Ah(this.tags.size() > 0 ? LC.b("Tags: {0}", Joiner.on(", ").join(this.tags)) : "").bT("lite-addmod-mod-tags"),
                                 ((AO)new AO(LC.b("Add")).bT("lite-addmod-mod-add")).f(new Fp(this, var1))
                              }
                           )
                     }
                  )
            }
         );
   }

   public boolean co(String var1) {
      for (String var3 : this.tags) {
         if (var3.toLowerCase(Locale.ROOT).contains(var1)) {
            return true;
         }
      }

      for (Yq var5 : this.afY) {
         if (var5.getName().toLowerCase(Locale.ROOT).contains(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String toString() {
      return "AddSectionElement(section=" + this.section + ", classes=" + this.getClasses() + ")";
   }
}

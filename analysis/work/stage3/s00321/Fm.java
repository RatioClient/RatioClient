package net.badlion.a;
import mc.*;

import com.google.common.base.Joiner;
import java.util.ArrayList;

public class Fm extends Ab<Fm> {
   public Fm(Yq var1) {
      ArrayList var2 = new ArrayList();

      for (Yv var4 : var1.getModFilters()) {
         var2.add(var4.getName());
      }

      this.bT("lite-addmod-mod")
         .d(
            new zu[]{
               new Ae(var1.getIconTextureKey()).bT("lite-addmod-mod-icon"),
               new zt()
                  .bT("lite-addmod-mod-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(var1.getDisplayName()).bT("lite-addmod-mod-name"),
                        new Ah(var1.getDescription()).bT("lite-addmod-mod-description"),
                        new zt()
                           .bT("lite-addmod-mod-bottom")
                           .d(
                              new zu[]{
                                 new Ah(var2.size() > 0 ? LC.b("Tags: {0}", Joiner.on(", ").join(var2)) : "").bT("lite-addmod-mod-tags"),
                                 ((AO)new AO(LC.b("Add")).bT("lite-addmod-mod-add")).f(new Fn(this, var1))
                              }
                           )
                     }
                  )
            }
         );
   }
}

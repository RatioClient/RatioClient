package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class rq extends rD {
   private static final Logger LOGGER = LogManager.getLogger(rq.class);
   @aBV
   public static final String Mf = LC.b("Edit Profile");
   private static final ExecutorService Mg = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Badlion-Icon-Browse-Thread-%d").build());
   private final Hc<?> Mh;
   private final YB Mi;
   private Ae<?> Mj;
   private EI<?> Mk;
   private EI<?> Ml;
   private final List<String> tags = new ArrayList<>();

   public rq(Hc<?> var1, YB var2) {
      this.Mh = var1;
      this.Mi = var2;
      this.tags.addAll(this.Mi.anF());
      this.bp(Mf);
   }

   @Override
   public Collection<zu<?>> vR() {
      return Arrays.asList(
         new zt()
            .bT("profile-edit-modal-line")
            .d(
               new zu[]{
                  new Ah(LC.b("Profile Name")).bT("profile-edit-modal-text"), this.Mk = new EI<EI<?>>("", this.Mi.getName()).bT("profile-edit-modal-input")
               }
            ),
         new zt()
            .bT("profile-edit-modal-icon-line")
            .d(
               new zu[]{
                  new Ah(LC.b("Profile Icon")).bT("profile-edit-modal-text"),
                  new zt()
                     .bT("profile-edit-modal-icon-container")
                     .d(
                        new zu[]{
                           this.Mj = new Ae<Ae<?>>(this.Mi.kr()).bT("profile-edit-modal-icon"),
                           ((AO)new AO(LC.b("Select File")).f(new rr(this))).bT("profile-edit-modal-button")
                        }
                     )
               }
            ),
         new zt()
            .bT("profile-edit-modal-line")
            .d(
               new zu[]{
                  new Ah(LC.b("Profile Description")).bT("profile-edit-modal-text"),
                  this.Ml = new EI<EI<?>>("", this.Mi.getDescription()).bT("profile-edit-modal-input")
               }
            ),
         new zt().bT("profile-edit-modal-tag-button-container").l(this.vS()),
         new zt()
            .bT("profile-edit-modal-bottom-button-container")
            .d(
               new zu[]{
                  ((AO)new AO(LC.b("Cancel")).f(new rs(this))).bT("profile-edit-modal-bottom-button"),
                  ((AO)((AO)new AO(LC.b("Update")).f(new rt(this))).bT("profile-edit-modal-bottom-button")).bT("profile-edit-modal-update-button")
               }
            )
      );
   }

   private Collection<zu<?>> vS() {
      ArrayList var1 = new ArrayList();

      for (YK var5 : YK.values()) {
         if (var5 != YK.ALL) {
            var1.add(new IH(var5.getTagName()).s(new rv(this, var5)).f(new ru(this, var5)).bT("profile-edit-modal-tag-button"));
         }
      }

      return var1;
   }

   private void vT() {
      Mg.execute(new rw(this));
   }

   private void vU() {
      if (!this.Mk.Eg().DU().isEmpty()) {
         if (this.Mi.getName().equals(this.Mk.Eg().DU())) {
            db.getInstance().getModProfileManager().c(this.Mi, null);
         } else {
            db.getInstance().getModProfileManager().b(this.Mi, this.Mk.Eg().DU());
         }
      }

      this.Mi.setDescription(this.Ml.Eg().DU());
      this.Mi.I(this.tags);
   }
}

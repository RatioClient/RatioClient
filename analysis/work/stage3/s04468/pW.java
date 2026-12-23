package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class pW extends yM {
   private static final aCN KR = new aCN(-65536);
   private static final aCN KS = new aCN(-16725194);
   private static final aCN DEFAULT_COLOR = new aCN(-2130706433);
   private final int selectionCount;
   private final net.badlion.clientcommon.manager.survey.a.aR selectionType;
   private final Map<String, MutableBoolean> KT;
   private final Ah<?> CG;
   private final zW KU;

   public pW(net.badlion.clientcommon.manager.survey.a var1) {
      this.selectionCount = var1.selectionCount;
      this.selectionType = var1.selectionType;
      this.KT = var1.selectionOptions.stream().collect(Collectors.toMap(var0 -> (String)var0, var0 -> new MutableBoolean(false)));
      this.CG = new Ah(this.vE());
      Ab var2 = (Ab)((Ab)new Ab().bT("poll-menu-container"))
         .d(
            new zu[]{
               new Ah(LC.translate(var1.title)).bT("poll-title"),
               this.KU = new zW(5).nX().K(1.0F).N(30.0F),
               new Ah(LC.translate(var1.description)).bT("poll-description"),
               this.CG.e(() -> {
                  long var2x = this.getCount();
                  if (var1.selectionCount == var2x) {
                     return KS;
                  } else {
                     return var2x > var1.selectionCount ? KR : DEFAULT_COLOR;
                  }
               }).bT("poll-selection-text"),
               new zt().bT("poll-options-container").K(1.0F).N(120.0F).l(this.k(var1.selectionOptions)),
               new zt()
                  .bT("poll-confirm-button")
                  .d(
                     new zu[]{
                        ((AO)((AO)new AO(LC.b("Close")).p(100.0F, 30.0F)).od()).f(this::close),
                        ((AO)((AO)((AO)new AO(LC.b("Confirm")).bT("popup-confirm")).p(100.0F, 30.0F)).od())
                           .f(
                              () -> {
                                 long var2x = this.getCount();
                                 if (var1.selectionCount == var2x && this.KU.BT() >= 1) {
                                    JsonObject var4 = new JsonObject();
                                    var4.addProperty("poll_id", var1.id);
                                    var4.addProperty("poll_rating", this.KU.BT());
                                    var4.add(
                                       "poll_selection",
                                       db.iR.toJsonTree(this.KT.values().stream().filter(MutableBoolean::isTrue).collect(Collectors.toList())).getAsJsonArray()
                                    );
                                    db.getInstance().fn().a(No.CLIENT_POLL, var4);
                                    this.close();
                                    db.getInstance().fI().f(new pX(LC.b("Thank you for giving feedback!")));
                                 } else {
                                    db.getInstance()
                                       .fJ()
                                       .a(
                                          new aHI()
                                             .lM(LC.b("Feedback"))
                                             .lN(LC.b("Please make sure to select the required amount and give a star rating"))
                                             .a(aHH.a.INFO)
                                             .byS()
                                       );
                                 }
                              }
                           )
                     }
                  )
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private List<zt> k(List<String> var1) {
      ArrayList var2 = new ArrayList();

      for (String var4 : var1) {
         var2.add(
            new zt()
               .bT("feedback-options")
               .d(
                  new zu[]{
                     (zu)((Aq)((Aq)((Aq)(this.selectionType == net.badlion.clientcommon.manager.survey.a.aR.RADIO
                                 ? new Au(this.KT.get(var4), var1x -> this.CG.ca(this.vE())).bT("poll-toggle")
                                 : new Ar(this.KT.get(var4)).e(var1x -> this.CG.ca(this.vE()))))
                              .oc())
                           .R(16.0F))
                        .p(18.0F, 18.0F),
                     new Ah(LC.translate(var4)).bT("feedback-option-text")
                  }
               )
         );
      }

      return var2;
   }

   private String vE() {
      return LC.b("{0}/{1} Selected", this.getCount(), this.selectionCount);
   }

   private long getCount() {
      return this.KT.values().stream().filter(MutableBoolean::booleanValue).count();
   }
}

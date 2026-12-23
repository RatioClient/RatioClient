package net.badlion.clientcommon.manager.survey;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import net.badlion.a.LC;
import net.badlion.a.MG;
import net.badlion.a.PC;
import net.badlion.a.PD;
import net.badlion.a.aJa;
import net.badlion.a.aJb;
import net.badlion.a.aJd;
import net.badlion.a.db;
import net.badlion.a.pW;
import net.badlion.a.qk;
import net.badlion.a.yM;
import net.badlion.a.yQ;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class c {
   private static final Logger LOGGER = LogManager.getLogger(c.class);
   private final List<net.badlion.clientcommon.manager.survey.b> surveys = new ArrayList<>();
   private final List<a> polls = new ArrayList<>();
   private final List<Tutorial> tutorials = new ArrayList<>();

   public c() {
      MG.b("survey", this::SO);
   }

   public void SK() {
      PC var1 = new PC();
      JsonObject var2 = db.iR.toJsonTree(var1).getAsJsonObject();
      aJd var3 = new aJd("SURVEY_REQUEST", var2);
      JsonObject var4 = db.iR.toJsonTree(var3).getAsJsonObject();
      aJb var5 = new aJb(db.minecraft.lT().getPlayerUUID(), "survey-service", var4);
      String var6 = db.iR.toJson(var5);
      db.getInstance().getWrapper().sendStreamsMessage(var6);
      LOGGER.info("Sending survey message: {}", var6);
   }

   public void a(aJa var1) {
      aJd var2 = (aJd)db.iR.fromJson(var1.bqI(), aJd.class);
      if (var2.getType().equals("SURVEY_MESSAGE")) {
         PD var3 = (PD)db.iR.fromJson(var2.bqI(), PD.class);
         var3.surveys.forEach(this::a);
         this.polls.addAll(var3.polls);
         List var4 = var3.tutorials;
         var4.forEach(var0 -> var0.steps.forEach(var0x -> var0x.resource_type = var0x.resourceType.ordinal()));
      }

      this.SO();
      String var5 = db.iR.toJson(var2.bqI());
      LOGGER.info("Receiving survey message: {}", var5);
   }

   public void a(net.badlion.clientcommon.manager.survey.b var1) {
      this.surveys.add(var1);
   }

   public List<net.badlion.clientcommon.manager.survey.b> SL() {
      return this.surveys.stream().filter(var0 -> var0.featureFlag == null || MG.dh(var0.featureFlag)).collect(Collectors.toList());
   }

   public List<a> SM() {
      return this.polls.stream().filter(var0 -> var0.featureFlagId == null || MG.dh(var0.featureFlagId)).collect(Collectors.toList());
   }

   public List<Tutorial> SN() {
      return this.tutorials.stream().filter(var0 -> var0.featureFlagId == null || MG.dh(var0.featureFlagId)).collect(Collectors.toList());
   }

   public void SO() {
      db.minecraft.q(this::SP);
   }

   private void SP() {
      yQ var1 = db.getInstance().fI();
      if (var1.p(yQ.Aj())) {
         c var2 = db.getInstance().fm();
         List var3 = var2.SL();
         Set var4 = db.getInstance().fu().ip();
         var3.stream().filter(var1x -> var4.add(var1x.id)).map(var2::b).forEach(var1x -> var1.a(var1x, true));
         LOGGER.info("Tried to open surveys: {}", var3);
         Set var5 = db.getInstance().fu().iq();
         List var6 = this.SM();
         var6.stream().filter(var1x -> var5.add(var1x.id)).map(pW::new).forEach(var1x -> var1.a(var1x, true));
      }
   }

   private yM b(net.badlion.clientcommon.manager.survey.b var1) {
      return new qk(LC.b(var1.title), LC.b(var1.description), LC.b("Enter"), LC.b("No Thanks"), var1x -> {
         if (var1x) {
            db.minecraft.dI(var1.link);
         }
      }).ar(false);
   }
}

package net.badlion.clientcommon.manager.survey;
import mc.*;

import java.util.List;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import org.checkerframework.checker.nullness.qual.Nullable;

@aBN
public class Tutorial {
   public String id;
   public String title;
   public String summary;
   public boolean active;
   public long timeCreated;
   @Nullable
   public String featureFlagId;
   public List<Tutorial.Step> steps;

   @aBP
   public static class Step {
      private String title;
      private String description;
      private String resource;
      public Tutorial.Step.a resourceType;
      public int resource_type;

      public static enum a {
         IMAGE,
         VIDEO;
      }
   }
}

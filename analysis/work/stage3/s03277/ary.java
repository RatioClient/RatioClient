package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.HashMap;
import java.util.List;
import org.joml.Vector3i;
import org.joml.Vector3ic;

final class ary extends HashMap<app, List<Vector3ic>> {
   ary() {
      this.put(
         app.CITRINE,
         Lists.newArrayList(
            new Vector3ic[]{
               new Vector3i(-62, 144, 425),
               new Vector3i(38, 119, 386),
               new Vector3i(-95, 144, 259),
               new Vector3i(-48, 127, 410),
               new Vector3i(58, 151, 399),
               new Vector3i(86, 150, 341)
            }
         )
      );
      this.put(
         app.ONYX,
         Lists.newArrayList(new Vector3ic[]{new Vector3i(88, 120, 421), new Vector3i(-2, 139, 435), new Vector3i(5, 127, 308), new Vector3i(-69, 130, 406)})
      );
      this.put(
         app.PERIDOT,
         Lists.newArrayList(
            new Vector3ic[]{
               new Vector3i(91, 122, 397),
               new Vector3i(-77, 120, 281),
               new Vector3i(-62, 147, 301),
               new Vector3i(-74, 122, 458),
               new Vector3i(66, 144, 283),
               new Vector3i(95, 154, 285)
            }
         )
      );
      this.put(app.AQUAMARINE, Lists.newArrayList(new Vector3ic[]{new Vector3i(52, 117, 302), new Vector3i(-96, 150, 356), new Vector3i(-12, 132, 386)}));
   }
}

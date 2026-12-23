package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

@aBN
public class aFW {
   private boolean success = true;
   private String error = "";
   private List<aFS> dataPacks = new ArrayList<>();
   private int pages;

   public boolean isSuccess() {
      return this.success;
   }

   public String getError() {
      return this.error;
   }

   public List<aFS> bxk() {
      return this.dataPacks;
   }
}

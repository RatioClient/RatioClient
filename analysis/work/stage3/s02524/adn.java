package net.badlion.a;
import mc.*;

@aBN
public enum adn {
   NONE(new ado()),
   ONE_TIP_SENT(new adq()),
   TIPS_SENT(new adr()),
   TIPS_RECEIVED(new ads()),
   XP_SENT(new adt()),
   XP_TIPS_SENT(new adu()),
   XP_RECEIVED(new adv()),
   XP_TIPS_RECEIVED(new adw()),
   COINS_SENT(new adx()),
   COINS_RECEIVED(new adp());

   private final adK<adF, adk> consumer;

   private adn(adK<adF, adk> var3) {
      this.consumer = var3;
   }

   public adK<adF, adk> getConsumer() {
      return this.consumer;
   }
}

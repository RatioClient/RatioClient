package net.minecraftforge.client.model.pipeline;

public interface IVertexConsumer {
   void setVertexFormat(Object format);
   Object getVertexFormat();
   void put(int element, Object... data);
}

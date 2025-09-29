package com.lanit.edp.wordcounter.serializer;

import com.lanit.edp.wordcounter.configeuration.JsonConfig;
import org.apache.kafka.common.header.Headers;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.springframework.lang.Nullable;

public class CustomSerializer<T> extends JsonSerializer<T> {

  public CustomSerializer() {super(JsonConfig.jsonMapper());}

  @Override
  public byte[] serialize(String topic, Headers headers, @Nullable T data) {
    if (headers != null) {
      headers.remove("nativeHeaders");
    }
    if (data == null) {
      return null;
    } else {
      if (this.addTypeInfo && headers != null) {
        this.typeMapper.fromJavaType(this.objectMapper.constructType(data.getClass()), headers);
      }
      return this.serialize(topic, data);
    }
  }

}

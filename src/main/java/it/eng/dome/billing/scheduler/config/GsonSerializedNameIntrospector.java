package it.eng.dome.billing.scheduler.config;

import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.Annotated;
import com.fasterxml.jackson.databind.introspect.JacksonAnnotationIntrospector;
import com.google.gson.annotations.SerializedName;

public class GsonSerializedNameIntrospector extends JacksonAnnotationIntrospector {

	private static final long serialVersionUID = 1L;

	@Override
    public PropertyName findNameForSerialization(Annotated annotated) {

        SerializedName serializedName =
                annotated.getAnnotation(SerializedName.class);

        if (serializedName != null) {
            return PropertyName.construct(serializedName.value());
        }

        return super.findNameForSerialization(annotated);
    }

    @Override
    public PropertyName findNameForDeserialization(Annotated annotated) {

        SerializedName serializedName =
                annotated.getAnnotation(SerializedName.class);

        if (serializedName != null) {
            return PropertyName.construct(serializedName.value());
        }

        return super.findNameForDeserialization(annotated);
    }
}
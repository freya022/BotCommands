package io.github.freya022.botcommands.internal.utils;

import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KParameter;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.reflect.jvm.internal.ReflectKParameter;
import kotlin.reflect.jvm.internal.impl.km.ClassKind;
import org.jspecify.annotations.NullMarked;
import org.slf4j.LoggerFactory;

@SuppressWarnings("KotlinInternalInJava")
@NullMarked
class ReflectionMetadataAccessor {
    private static boolean useMetadata = true;

    static KCallable<?> getParameterCallable(KParameter parameter) {
        return ((ReflectKParameter) parameter).getCallable();
    }

    static boolean isObject(KClass<?> kClass) {
        if (useMetadata) {
            try {
                var kind = ((KClassImpl<?>) kClass).getClassKind$kotlin_reflection();
                return kind == ClassKind.OBJECT || kind == ClassKind.COMPANION_OBJECT;
            } catch (Exception e) {
                useMetadata = false;
                LoggerFactory.getLogger(ReflectionMetadata.class)
                        .warn("Unable to get class kind using the new method, falling back to descriptor, please ensure your kotlin-reflect dependency is up-to-date", e);
            }
        }

        return ((KClassImpl<?>) kClass).getDescriptor().getKind() == kotlin.reflect.jvm.internal.impl.descriptors.ClassKind.OBJECT;
    }
}

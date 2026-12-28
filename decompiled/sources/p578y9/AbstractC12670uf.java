package p578y9;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.InterfaceC6399d;
import kotlin.reflect.KClass;

/* JADX INFO: renamed from: y9.uf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12670uf {
    /* JADX INFO: renamed from: a */
    public static final KClass m22191a(Annotation annotation) {
        AbstractC6405j.m14278f(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        AbstractC6405j.m14277e(clsAnnotationType, "annotationType(...)");
        return m22195e(clsAnnotationType);
    }

    /* JADX INFO: renamed from: b */
    public static final Class m22192b(KClass kClass) {
        AbstractC6405j.m14278f(kClass, "<this>");
        Class clsMo14264f = ((InterfaceC6399d) kClass).mo14264f();
        AbstractC6405j.m14276d(clsMo14264f, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsMo14264f;
    }

    /* JADX INFO: renamed from: c */
    public static final Class m22193c(KClass kClass) {
        AbstractC6405j.m14278f(kClass, "<this>");
        Class clsMo14264f = ((InterfaceC6399d) kClass).mo14264f();
        if (!clsMo14264f.isPrimitive()) {
            return clsMo14264f;
        }
        String name = clsMo14264f.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsMo14264f : Double.class;
            case 104431:
                return !name.equals("int") ? clsMo14264f : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsMo14264f : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsMo14264f : Character.class;
            case 3327612:
                return !name.equals("long") ? clsMo14264f : Long.class;
            case 3625364:
                return !name.equals("void") ? clsMo14264f : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsMo14264f : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsMo14264f : Float.class;
            case 109413500:
                return !name.equals("short") ? clsMo14264f : Short.class;
            default:
                return clsMo14264f;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: d */
    public static final Class m22194d(KClass kClass) {
        AbstractC6405j.m14278f(kClass, "<this>");
        Class clsMo14264f = ((InterfaceC6399d) kClass).mo14264f();
        if (clsMo14264f.isPrimitive()) {
            return clsMo14264f;
        }
        String name = clsMo14264f.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final KClass m22195e(Class cls) {
        AbstractC6405j.m14278f(cls, "<this>");
        return AbstractC6416u.f28156a.mo14287b(cls);
    }
}

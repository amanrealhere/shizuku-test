package p119ed;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import p474u9.AbstractC10195m7;
import p610zc.C13111o;

/* JADX INFO: renamed from: ed.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4227c {

    /* JADX INFO: renamed from: a */
    public static final AbstractC10195m7 f21357a;

    static {
        AbstractC10195m7 c4225a;
        try {
            c4225a = new C4226b();
        } catch (ReflectiveOperationException unused) {
            c4225a = new C4225a();
        }
        f21357a = c4225a;
    }

    /* JADX INFO: renamed from: a */
    public static void m11700a(AccessibleObject accessibleObject, StringBuilder sb2) {
        sb2.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i11 = 0; i11 < parameterTypes.length; i11++) {
            if (i11 > 0) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
            sb2.append(parameterTypes[i11].getSimpleName());
        }
        sb2.append(')');
    }

    /* JADX INFO: renamed from: b */
    public static String m11701b(Constructor constructor) {
        StringBuilder sb2 = new StringBuilder(constructor.getDeclaringClass().getName());
        m11700a(constructor, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m11702c(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* JADX INFO: renamed from: d */
    public static String m11703d(AccessibleObject accessibleObject, boolean z9) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m11702c((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            m11700a(method, sb2);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb2.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + m11701b((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z9 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* JADX INFO: renamed from: e */
    public static String m11704e(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson");
    }

    /* JADX INFO: renamed from: f */
    public static void m11705f(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e2) {
            StringBuilder sbM8501r = AbstractC2834b.m8501r("Failed making ", m11703d(accessibleObject, false), " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
            sbM8501r.append(m11704e(e2));
            throw new C13111o(sbM8501r.toString(), e2);
        }
    }
}

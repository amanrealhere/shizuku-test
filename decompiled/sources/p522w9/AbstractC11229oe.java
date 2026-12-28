package p522w9;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import kotlin.jvm.internal.AbstractC6405j;
import p487uu.AbstractC10422a;
import vu.AbstractC10807a;

/* JADX INFO: renamed from: w9.oe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11229oe {
    /* JADX INFO: renamed from: a */
    public static void m20518a(Throwable th2, Throwable exception) {
        AbstractC6405j.m14278f(th2, "<this>");
        AbstractC6405j.m14278f(exception, "exception");
        if (th2 != exception) {
            Integer num = AbstractC10807a.f43112a;
            if (num == null || num.intValue() >= 19) {
                th2.addSuppressed(exception);
                return;
            }
            Method method = AbstractC10422a.f41682a;
            if (method != null) {
                method.invoke(th2, exception);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m20519b(Throwable th2) {
        AbstractC6405j.m14278f(th2, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}

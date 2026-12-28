package p203hy;

import kotlin.Result;
import p000a.AbstractC0000a;
import p522w9.AbstractC11267qe;
import su.AbstractC9527a;

/* JADX INFO: renamed from: hy.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5533r {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f25397a = 0;

    static {
        Object objM20541a;
        Object objM20541a2;
        Exception exc = new Exception();
        String simpleName = AbstractC0000a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            objM20541a = AbstractC9527a.class.getCanonicalName();
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (Result.m14262a(objM20541a) != null) {
            objM20541a = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        try {
            objM20541a2 = AbstractC5533r.class.getCanonicalName();
        } catch (Throwable th3) {
            objM20541a2 = AbstractC11267qe.m20541a(th3);
        }
        if (Result.m14262a(objM20541a2) != null) {
            objM20541a2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
    }
}

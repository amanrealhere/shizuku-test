package p099dq;

import android.util.Log;
import com.sec.spac.core.data.local.p075db.dao.C3341b0;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p035bp.EnumC1185b;
import p474u9.AbstractC10177l0;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: dq.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4012c {

    /* JADX INFO: renamed from: a */
    public static EnumC1185b f20795a = EnumC1185b.ERROR;

    /* JADX INFO: renamed from: a */
    public static String m11449a(String message) {
        List list = AbstractC4011b.f20786a;
        AbstractC6405j.m14278f(message, "message");
        return AbstractC4011b.f20794i.m21643e(AbstractC4011b.f20793h.m21644f(AbstractC4011b.f20792g.m21644f(AbstractC4011b.f20791f.m21644f(AbstractC4011b.f20790e.m21644f(AbstractC4011b.f20789d.m21644f(AbstractC4011b.f20788c.m21643e(AbstractC4011b.f20787b.m21643e(message, "[REDACTED]"), "[REDACTED]"), new C3341b0(26)), new C3341b0(27)), new C3341b0(28)), new C3341b0(29)), new C4010a(0)), "[REDACTED]");
    }

    /* JADX INFO: renamed from: b */
    public static String m11450b(String str, Throwable th2) {
        String strM11449a = m11449a(str);
        if (th2 != null) {
            String stackTraceString = Log.getStackTraceString(th2);
            AbstractC6405j.m14277e(stackTraceString, "getStackTraceString(...)");
            String strM11449a2 = m11449a(stackTraceString);
            if (!AbstractC12165o.m21648C(strM11449a2)) {
                return AbstractC10177l0.m19442h(strM11449a, "\n", strM11449a2);
            }
        }
        return strM11449a;
    }

    /* JADX INFO: renamed from: c */
    public static final void m11451c(String str, String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        if (m11455g(EnumC1185b.DEBUG)) {
            Log.d("SPAC$".concat(str), m11449a(msg));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m11452d(String tag, String msg, Throwable th2) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(msg, "msg");
        if (m11455g(EnumC1185b.ERROR)) {
            Log.e("SPAC$".concat(tag), m11450b(msg, th2));
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m11453e(String str, String msg) {
        AbstractC6405j.m14278f(msg, "msg");
        if (m11455g(EnumC1185b.INFO)) {
            Log.i("SPAC$".concat(str), m11449a(msg));
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m11454f(String tag, String msg, Throwable th2) {
        AbstractC6405j.m14278f(tag, "tag");
        AbstractC6405j.m14278f(msg, "msg");
        if (m11455g(EnumC1185b.WARN)) {
            Log.w("SPAC$".concat(tag), m11450b(msg, th2));
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m11455g(EnumC1185b enumC1185b) {
        return enumC1185b.ordinal() >= f20795a.ordinal();
    }
}

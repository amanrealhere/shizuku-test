package p271kx;

import com.samsung.android.sdk.scs.base.utils.Log;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p027b4.C0998f;
import p566xx.AbstractC12165o;
import tm.C9809a;

/* JADX INFO: renamed from: kx.l */
/* JADX INFO: loaded from: classes2.dex */
public class C6452l implements InterfaceC6456p {

    /* JADX INFO: renamed from: d */
    public static final String f28236d;

    /* JADX INFO: renamed from: e */
    public static final C6442b f28237e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC6454n f28238a;

    /* JADX INFO: renamed from: b */
    public final C6441a f28239b;

    /* JADX INFO: renamed from: c */
    public final String f28240c;

    static {
        String strSubstring;
        String canonicalName = C6452l.class.getCanonicalName();
        AbstractC6405j.m14278f(canonicalName, "<this>");
        int iM21650E = AbstractC12165o.m21650E(0, 6, canonicalName, ".");
        if (iM21650E == -1) {
            strSubstring = "";
        } else {
            strSubstring = canonicalName.substring(0, iM21650E);
            AbstractC6405j.m14277e(strSubstring, "substring(...)");
        }
        f28236d = strSubstring;
        f28237e = new C6442b("NO_LOCKS", C6441a.f28223a);
    }

    public C6452l(String str) {
        this(str, new C9809a(23, new ReentrantLock()));
    }

    /* JADX INFO: renamed from: e */
    public static void m14336e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i11 = 0;
        while (i11 < length) {
            if (!stackTrace[i11].getClassName().startsWith(f28236d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i11, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i11++;
        }
        i11 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i11, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    /* JADX INFO: renamed from: a */
    public final C6449i m14337a(Function0 function0) {
        return new C6449i(this, function0);
    }

    /* JADX INFO: renamed from: b */
    public final C6445e m14338b(Function1 function1) {
        return new C6445e(this, new ConcurrentHashMap(3, 1.0f, 2), function1, 1);
    }

    /* JADX INFO: renamed from: c */
    public final C6450j m14339c(Function1 function1) {
        return new C6450j(this, new ConcurrentHashMap(3, 1.0f, 2), function1);
    }

    /* JADX INFO: renamed from: d */
    public C0998f mo14325d(Object obj, String str) {
        StringBuilder sb2 = new StringBuilder("Recursion detected ");
        sb2.append(str);
        sb2.append(obj == null ? "" : AbstractC0073a.m158j(obj, "on input: "));
        sb2.append(" under ");
        sb2.append(this);
        AssertionError assertionError = new AssertionError(sb2.toString());
        m14336e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append(Log.TAG_SEPARATOR);
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(" (");
        return AbstractC0073a.m167s(sb2, this.f28240c, ")");
    }

    public C6452l(String str, InterfaceC6454n interfaceC6454n) {
        C6441a c6441a = C6441a.f28224b;
        this.f28238a = interfaceC6454n;
        this.f28239b = c6441a;
        this.f28240c = str;
    }
}

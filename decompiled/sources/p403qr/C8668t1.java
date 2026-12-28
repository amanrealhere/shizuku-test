package p403qr;

import androidx.fragment.app.C0468m0;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12544nf;
import p578y9.AbstractC12580pf;
import p609zb.AbstractC13087n;

/* JADX INFO: renamed from: qr.t1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8668t1 {

    /* JADX INFO: renamed from: d */
    public static final List f36448d;

    /* JADX INFO: renamed from: e */
    public static final C8668t1 f36449e;

    /* JADX INFO: renamed from: f */
    public static final C8668t1 f36450f;

    /* JADX INFO: renamed from: g */
    public static final C8668t1 f36451g;

    /* JADX INFO: renamed from: h */
    public static final C8668t1 f36452h;

    /* JADX INFO: renamed from: i */
    public static final C8668t1 f36453i;

    /* JADX INFO: renamed from: j */
    public static final C8668t1 f36454j;

    /* JADX INFO: renamed from: k */
    public static final C8668t1 f36455k;

    /* JADX INFO: renamed from: l */
    public static final C8668t1 f36456l;

    /* JADX INFO: renamed from: m */
    public static final C8668t1 f36457m;

    /* JADX INFO: renamed from: n */
    public static final C8612b1 f36458n;

    /* JADX INFO: renamed from: o */
    public static final C8612b1 f36459o;

    /* JADX INFO: renamed from: a */
    public final EnumC8665s1 f36460a;

    /* JADX INFO: renamed from: b */
    public final String f36461b;

    /* JADX INFO: renamed from: c */
    public final Throwable f36462c;

    static {
        TreeMap treeMap = new TreeMap();
        for (EnumC8665s1 enumC8665s1 : EnumC8665s1.values()) {
            C8668t1 c8668t1 = (C8668t1) treeMap.put(Integer.valueOf(enumC8665s1.m17832c()), new C8668t1(enumC8665s1, null, null));
            if (c8668t1 != null) {
                throw new IllegalStateException("Code value duplication between " + c8668t1.f36460a.name() + " & " + enumC8665s1.name());
            }
        }
        f36448d = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        f36449e = EnumC8665s1.OK.m17831b();
        f36450f = EnumC8665s1.CANCELLED.m17831b();
        f36451g = EnumC8665s1.UNKNOWN.m17831b();
        EnumC8665s1.INVALID_ARGUMENT.m17831b();
        f36452h = EnumC8665s1.DEADLINE_EXCEEDED.m17831b();
        EnumC8665s1.NOT_FOUND.m17831b();
        EnumC8665s1.ALREADY_EXISTS.m17831b();
        f36453i = EnumC8665s1.PERMISSION_DENIED.m17831b();
        EnumC8665s1.UNAUTHENTICATED.m17831b();
        f36454j = EnumC8665s1.RESOURCE_EXHAUSTED.m17831b();
        f36455k = EnumC8665s1.FAILED_PRECONDITION.m17831b();
        EnumC8665s1.ABORTED.m17831b();
        EnumC8665s1.OUT_OF_RANGE.m17831b();
        EnumC8665s1.UNIMPLEMENTED.m17831b();
        f36456l = EnumC8665s1.INTERNAL.m17831b();
        f36457m = EnumC8665s1.UNAVAILABLE.m17831b();
        EnumC8665s1.DATA_LOSS.m17831b();
        f36458n = new C8612b1("grpc-status", false, new C8633i(12));
        f36459o = new C8612b1("grpc-message", false, new C8633i(1));
    }

    public C8668t1(EnumC8665s1 enumC8665s1, String str, Throwable th2) {
        AbstractC12580pf.m22112i(enumC8665s1, "code");
        this.f36460a = enumC8665s1;
        this.f36461b = str;
        this.f36462c = th2;
    }

    /* JADX INFO: renamed from: c */
    public static String m17834c(C8668t1 c8668t1) {
        String str = c8668t1.f36461b;
        EnumC8665s1 enumC8665s1 = c8668t1.f36460a;
        if (str == null) {
            return enumC8665s1.toString();
        }
        return enumC8665s1 + ": " + c8668t1.f36461b;
    }

    /* JADX INFO: renamed from: d */
    public static C8668t1 m17835d(int i11) {
        if (i11 >= 0) {
            List list = f36448d;
            if (i11 < list.size()) {
                return (C8668t1) list.get(i11);
            }
        }
        return f36451g.m17841h("Unknown code " + i11);
    }

    /* JADX INFO: renamed from: e */
    public static C8668t1 m17836e(Throwable th2) {
        AbstractC12580pf.m22112i(th2, "t");
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            if (cause instanceof C8671u1) {
                return ((C8671u1) cause).f36463a;
            }
            if (cause instanceof C8677w1) {
                return ((C8677w1) cause).f36480a;
            }
        }
        return f36451g.m17840g(th2);
    }

    /* JADX INFO: renamed from: a */
    public final C8677w1 m17837a() {
        return new C8677w1(this, null);
    }

    /* JADX INFO: renamed from: b */
    public final C8668t1 m17838b(String str) {
        if (str == null) {
            return this;
        }
        Throwable th2 = this.f36462c;
        EnumC8665s1 enumC8665s1 = this.f36460a;
        String str2 = this.f36461b;
        return str2 == null ? new C8668t1(enumC8665s1, str, th2) : new C8668t1(enumC8665s1, AbstractC10177l0.m19442h(str2, "\n", str), th2);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m17839f() {
        return EnumC8665s1.OK == this.f36460a;
    }

    /* JADX INFO: renamed from: g */
    public final C8668t1 m17840g(Throwable th2) {
        return Objects.equals(this.f36462c, th2) ? this : new C8668t1(this.f36460a, this.f36461b, th2);
    }

    /* JADX INFO: renamed from: h */
    public final C8668t1 m17841h(String str) {
        return Objects.equals(this.f36461b, str) ? this : new C8668t1(this.f36460a, str, this.f36462c);
    }

    public final String toString() {
        C0468m0 c0468m0M22073b = AbstractC12544nf.m22073b(this);
        c0468m0M22073b.m1372j(this.f36460a.name(), "code");
        c0468m0M22073b.m1372j(this.f36461b, "description");
        Throwable th2 = this.f36462c;
        Object string = th2;
        if (th2 != null) {
            Object obj = AbstractC13087n.f48271a;
            StringWriter stringWriter = new StringWriter();
            th2.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
        }
        c0468m0M22073b.m1372j(string, "cause");
        return c0468m0M22073b.toString();
    }
}

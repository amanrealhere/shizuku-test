package p430rr;

import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;
import p403qr.AbstractC8630h;
import p403qr.C8633i;
import p403qr.C8668t1;
import p403qr.InterfaceC8636j;
import p578y9.AbstractC12580pf;
import r50.C8886s;

/* JADX INFO: renamed from: rr.h3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9025h3 implements Closeable {

    /* JADX INFO: renamed from: H */
    public EnumC9018g3 f37445H;

    /* JADX INFO: renamed from: L */
    public int f37446L;

    /* JADX INFO: renamed from: M */
    public boolean f37447M;

    /* JADX INFO: renamed from: Q */
    public C8994d0 f37448Q;

    /* JADX INFO: renamed from: V1 */
    public int f37449V1;

    /* JADX INFO: renamed from: X */
    public C8994d0 f37450X;

    /* JADX INFO: renamed from: Y */
    public long f37451Y;

    /* JADX INFO: renamed from: Z */
    public boolean f37452Z;

    /* JADX INFO: renamed from: a */
    public AbstractC8979b f37453a;

    /* JADX INFO: renamed from: b */
    public int f37454b;

    /* JADX INFO: renamed from: c */
    public final C9062m5 f37455c;

    /* JADX INFO: renamed from: d */
    public final C9097r5 f37456d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8636j f37457e;

    /* JADX INFO: renamed from: f */
    public byte[] f37458f;

    /* JADX INFO: renamed from: h2 */
    public int f37459h2;

    /* JADX INFO: renamed from: i2 */
    public boolean f37460i2;

    /* JADX INFO: renamed from: j2 */
    public volatile boolean f37461j2;

    /* JADX INFO: renamed from: s */
    public int f37462s;

    public C9025h3(AbstractC8979b abstractC8979b, int i11, C9062m5 c9062m5, C9097r5 c9097r5) {
        C8633i c8633i = C8633i.f36378b;
        this.f37445H = EnumC9018g3.HEADER;
        this.f37446L = 5;
        this.f37450X = new C8994d0();
        this.f37452Z = false;
        this.f37449V1 = -1;
        this.f37460i2 = false;
        this.f37461j2 = false;
        this.f37453a = abstractC8979b;
        this.f37457e = c8633i;
        this.f37454b = i11;
        this.f37455c = c9062m5;
        AbstractC12580pf.m22112i(c9097r5, "transportTracer");
        this.f37456d = c9097r5;
    }

    /* JADX INFO: renamed from: a */
    public final void m18322a() {
        if (this.f37452Z) {
            return;
        }
        boolean z9 = true;
        this.f37452Z = true;
        while (!this.f37461j2 && this.f37451Y > 0 && m18325h()) {
            try {
                int i11 = AbstractC9004e3.f37386a[this.f37445H.ordinal()];
                if (i11 == 1) {
                    m18324e();
                } else {
                    if (i11 != 2) {
                        throw new AssertionError("Invalid state: " + this.f37445H);
                    }
                    m18323d();
                    this.f37451Y--;
                }
            } catch (Throwable th2) {
                this.f37452Z = false;
                throw th2;
            }
        }
        if (this.f37461j2) {
            close();
            this.f37452Z = false;
            return;
        }
        if (this.f37460i2) {
            if (this.f37450X.f37364c != 0) {
                z9 = false;
            }
            if (z9) {
                close();
            }
        }
        this.f37452Z = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (isClosed()) {
            return;
        }
        C8994d0 c8994d0 = this.f37448Q;
        boolean z9 = c8994d0 != null && c8994d0.f37364c > 0;
        try {
            C8994d0 c8994d1 = this.f37450X;
            if (c8994d1 != null) {
                c8994d1.close();
            }
            C8994d0 c8994d2 = this.f37448Q;
            if (c8994d2 != null) {
                c8994d2.close();
            }
            this.f37450X = null;
            this.f37448Q = null;
            this.f37453a.mo18258c(z9);
        } catch (Throwable th2) {
            this.f37450X = null;
            this.f37448Q = null;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m18323d() {
        Object c9011f3;
        int i11 = this.f37449V1;
        long j11 = this.f37459h2;
        long j12 = !this.f37447M ? j11 : -1L;
        C9062m5 c9062m5 = this.f37455c;
        for (AbstractC8630h abstractC8630h : c9062m5.f37596a) {
            abstractC8630h.mo17752e(i11, j11, j12);
        }
        this.f37459h2 = 0;
        if (this.f37447M) {
            InterfaceC8636j interfaceC8636j = this.f37457e;
            if (interfaceC8636j == C8633i.f36378b) {
                throw C8668t1.f36456l.m17841h("Can't decode compressed gRPC message as compression not configured").m17837a();
            }
            try {
                C8994d0 c8994d0 = this.f37448Q;
                C8998d4 c8998d4 = AbstractC9005e4.f37387a;
                C8991c4 c8991c4 = new C8991c4();
                AbstractC12580pf.m22112i(c8994d0, "buffer");
                c8991c4.f37356a = c8994d0;
                c9011f3 = new C9011f3(interfaceC8636j.mo17773h(c8991c4), this.f37454b, c9062m5);
            } catch (IOException e2) {
                throw new RuntimeException(e2);
            }
        } else {
            long j13 = this.f37448Q.f37364c;
            for (AbstractC8630h abstractC8630h2 : c9062m5.f37596a) {
                abstractC8630h2.mo17754g(j13);
            }
            C8994d0 c8994d1 = this.f37448Q;
            C8998d4 c8998d5 = AbstractC9005e4.f37387a;
            C8991c4 c8991c5 = new C8991c4();
            AbstractC12580pf.m22112i(c8994d1, "buffer");
            c8991c5.f37356a = c8994d1;
            c9011f3 = c8991c5;
        }
        this.f37448Q.getClass();
        this.f37448Q = null;
        AbstractC8979b abstractC8979b = this.f37453a;
        C8886s c8886s = new C8886s();
        c8886s.f37036a = c9011f3;
        abstractC8979b.f37326k.mo15552a(c8886s);
        this.f37445H = EnumC9018g3.HEADER;
        this.f37446L = 5;
    }

    /* JADX INFO: renamed from: e */
    public final void m18324e() {
        int iMo18292r = this.f37448Q.mo18292r();
        if ((iMo18292r & 254) != 0) {
            throw C8668t1.f36456l.m17841h("gRPC frame header malformed: reserved bits not zero").m17837a();
        }
        this.f37447M = (iMo18292r & 1) != 0;
        C8994d0 c8994d0 = this.f37448Q;
        c8994d0.m18286a(4);
        int iMo18292r2 = c8994d0.mo18292r() | (c8994d0.mo18292r() << 24) | (c8994d0.mo18292r() << 16) | (c8994d0.mo18292r() << 8);
        this.f37446L = iMo18292r2;
        if (iMo18292r2 < 0 || iMo18292r2 > this.f37454b) {
            C8668t1 c8668t1 = C8668t1.f36454j;
            Locale locale = Locale.US;
            throw c8668t1.m17841h("gRPC message exceeds maximum size " + this.f37454b + ": " + iMo18292r2).m17837a();
        }
        int i11 = this.f37449V1 + 1;
        this.f37449V1 = i11;
        for (AbstractC8630h abstractC8630h : this.f37455c.f37596a) {
            abstractC8630h.mo17751d(i11);
        }
        C9097r5 c9097r5 = this.f37456d;
        c9097r5.f37715b.mo17193i();
        c9097r5.f37714a.mo18358c();
        this.f37445H = EnumC9018g3.BODY;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
    
        if (r7.f37445H == p430rr.EnumC9018g3.BODY) goto L21;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m18325h() throws Throwable {
        C9062m5 c9062m5 = this.f37455c;
        int i11 = 0;
        z = false;
        z = false;
        z = false;
        boolean z9 = false;
        try {
            if (this.f37446L <= 0 || this.f37450X.f37364c != 0) {
                if (this.f37448Q == null) {
                    this.f37448Q = new C8994d0();
                }
                int i12 = 0;
                while (true) {
                    try {
                        int i13 = this.f37446L - this.f37448Q.f37364c;
                        if (i13 <= 0) {
                            z9 = true;
                            if (i12 > 0) {
                                this.f37453a.mo18256a(i12);
                            }
                            return true;
                        }
                        int i14 = this.f37450X.f37364c;
                        if (i14 == 0) {
                            if (i12 <= 0) {
                                break;
                            }
                            this.f37453a.mo18256a(i12);
                            if (this.f37445H != EnumC9018g3.BODY) {
                                break;
                            }
                            break;
                        }
                        int iMin = Math.min(i13, i14);
                        i12 += iMin;
                        this.f37448Q.m18298x(this.f37450X.mo18289h(iMin));
                        c9062m5.m18381a(i12);
                        this.f37459h2 += i12;
                        break;
                    } catch (Throwable th2) {
                        int i15 = i12;
                        th = th2;
                        i11 = i15;
                        if (i11 > 0) {
                            this.f37453a.mo18256a(i11);
                            if (this.f37445H == EnumC9018g3.BODY) {
                                c9062m5.m18381a(i11);
                                this.f37459h2 += i11;
                            }
                        }
                        throw th;
                    }
                }
            }
            return z9;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean isClosed() {
        return this.f37450X == null;
    }
}

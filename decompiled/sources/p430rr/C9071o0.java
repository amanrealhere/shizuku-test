package p430rr;

import io.grpc.Metadata;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.SequencedCollection;
import java.util.concurrent.Executor;
import p20.C8114d;
import p316n5.C7480a;
import p403qr.AbstractC8630h;
import p403qr.AbstractC8652o0;
import p403qr.C8610b;
import p403qr.C8628g0;
import p403qr.C8646m0;
import p403qr.C8657q;
import p403qr.C8668t1;
import p403qr.ExecutorC8686z1;
import p578y9.AbstractC12580pf;
import q00.C8473c;

/* JADX INFO: renamed from: rr.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9071o0 implements InterfaceC8997d3 {

    /* JADX INFO: renamed from: c */
    public final Executor f37632c;

    /* JADX INFO: renamed from: d */
    public final ExecutorC8686z1 f37633d;

    /* JADX INFO: renamed from: e */
    public RunnableC9057m0 f37634e;

    /* JADX INFO: renamed from: f */
    public RunnableC9057m0 f37635f;

    /* JADX INFO: renamed from: g */
    public RunnableC9057m0 f37636g;

    /* JADX INFO: renamed from: h */
    public C8114d f37637h;

    /* JADX INFO: renamed from: j */
    public volatile C8473c f37639j;

    /* JADX INFO: renamed from: a */
    public final C8628g0 f37630a = C8628g0.m17747a(null, C9071o0.class);

    /* JADX INFO: renamed from: b */
    public final Object f37631b = new Object();

    /* JADX INFO: renamed from: i */
    public SequencedCollection f37638i = new LinkedHashSet();

    public C9071o0(Executor executor, ExecutorC8686z1 executorC8686z1) {
        Object obj = null;
        this.f37639j = new C8473c(18, obj, obj);
        this.f37632c = executor;
        this.f37633d = executorC8686z1;
    }

    /* JADX INFO: renamed from: g */
    public static String m18390g(C8646m0 c8646m0) {
        if (c8646m0 == null) {
            return "client channel: waiting for picker";
        }
        C8668t1 c8668t1 = c8646m0.f36406c;
        if (c8646m0.f36404a != null) {
            return "subchannel returned by LB picker has no connected subchannel";
        }
        if (c8668t1.m17839f()) {
            String str = c8646m0.f36409f;
            return str != null ? str : "client channel: waiting for picker";
        }
        return "wait_for_ready RPC failed with status: " + c8668t1;
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: a */
    public final void mo18266a(C8668t1 c8668t1) {
        RunnableC9057m0 runnableC9057m0;
        synchronized (this.f37631b) {
            try {
                if (((C8668t1) this.f37639j.f35951b) != null) {
                    return;
                }
                this.f37639j = new C8473c(18, (AbstractC8652o0) this.f37639j.f35952c, c8668t1);
                this.f37633d.m17846b(new RunnableC9043k0(1, this, c8668t1));
                if (!m18392h() && (runnableC9057m0 = this.f37636g) != null) {
                    this.f37633d.m17846b(runnableC9057m0);
                    this.f37636g = null;
                }
                this.f37633d.m17845a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: b */
    public final void mo18267b(C8668t1 c8668t1) {
        SequencedCollection<C9064n0> sequencedCollection;
        RunnableC9057m0 runnableC9057m0;
        mo18266a(c8668t1);
        synchronized (this.f37631b) {
            try {
                sequencedCollection = this.f37638i;
                runnableC9057m0 = this.f37636g;
                this.f37636g = null;
                if (!sequencedCollection.isEmpty()) {
                    this.f37638i = Collections.EMPTY_LIST;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (runnableC9057m0 != null) {
            for (C9064n0 c9064n0 : sequencedCollection) {
                C9132x0 c9132x0 = new C9132x0(c8668t1, EnumC9131x.REFUSED, c9064n0.f37612m);
                c9064n0.m18386p();
                RunnableC9085q0 runnableC9085q0M18388r = c9064n0.m18388r(c9132x0);
                if (runnableC9085q0M18388r != null) {
                    runnableC9085q0M18388r.run();
                }
            }
            this.f37633d.execute(runnableC9057m0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [rr.o0] */
    /* JADX WARN: Type inference failed for: r1v13, types: [rr.o0] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [rr.o0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [rr.o0] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [qr.z1] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // p430rr.InterfaceC9143z
    /* JADX INFO: renamed from: c */
    public final InterfaceC9125w mo18375c(C7480a c7480a, Metadata metadata, C8610b c8610b, AbstractC8630h[] abstractC8630hArr) throws Throwable {
        ?? r1;
        Throwable th2;
        ?? r5;
        InterfaceC9125w c9132x0;
        C8646m0 c8646m0Mo17808a;
        ?? r11;
        Throwable th3;
        C8473c c8473c;
        Throwable th4;
        String str;
        AbstractC8630h[] abstractC8630hArr2;
        try {
            try {
                C9035j c9035j = new C9035j(15);
                AbstractC12580pf.m22112i(abstractC8630hArr, "tracers");
                C8977a4 c8977a4 = new C8977a4(c7480a, metadata, c8610b, c9035j);
                C8473c c8473c2 = this.f37639j;
                this = this;
                while (true) {
                    C8668t1 c8668t1 = (C8668t1) c8473c2.f35951b;
                    if (c8668t1 != null) {
                        c9132x0 = new C9132x0(c8668t1, EnumC9131x.PROCESSED, abstractC8630hArr);
                        break;
                    }
                    AbstractC8652o0 abstractC8652o0 = (AbstractC8652o0) c8473c2.f35952c;
                    if (abstractC8652o0 != null) {
                        try {
                            c8646m0Mo17808a = abstractC8652o0.mo17808a(c8977a4);
                            C8610b c8610b2 = c8977a4.f37308a;
                            c8610b2.getClass();
                            c8646m0Mo17808a.getClass();
                            InterfaceC9143z interfaceC9143zM18318e = AbstractC9023h1.m18318e(c8646m0Mo17808a, c8610b2.m17685b());
                            if (interfaceC9143zM18318e != null) {
                                c9132x0 = interfaceC9143zM18318e.mo18375c(c8977a4.f37310c, c8977a4.f37309b, c8610b2, abstractC8630hArr);
                                break;
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            r5 = this;
                            r5.f37633d.m17845a();
                            throw th2;
                        }
                    } else {
                        c8646m0Mo17808a = null;
                    }
                    C8646m0 c8646m0 = c8646m0Mo17808a;
                    synchronized (this.f37631b) {
                        try {
                            c8473c = this.f37639j;
                            if (c8473c2 == c8473c) {
                                String str2 = "connecting";
                                if (c8646m0 == null) {
                                    str = str2;
                                } else {
                                    try {
                                        if (c8646m0.f36404a != null) {
                                            str2 = "subchannel_state_mismatch";
                                        } else {
                                            try {
                                                if (c8646m0.f36406c.m17839f()) {
                                                    String str3 = c8646m0.f36408e;
                                                    if (str3 != null) {
                                                        str = str3;
                                                    }
                                                } else {
                                                    str2 = "picker_failing_with_wait_for_ready";
                                                }
                                            } catch (Throwable th6) {
                                                th4 = th6;
                                                th3 = th4;
                                                r1 = this;
                                                throw th3;
                                            }
                                        }
                                        str = str2;
                                    } catch (Throwable th7) {
                                        th4 = th7;
                                    }
                                }
                                ?? r12 = this;
                                C9064n0 c9064n0M18391f = r12.m18391f(c8977a4, abstractC8630hArr, c8646m0, str, m18390g(c8646m0));
                                r12.f37633d.m17845a();
                                return c9064n0M18391f;
                            }
                            r11 = this;
                            abstractC8630hArr2 = abstractC8630hArr;
                            try {
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            r11 = this;
                        }
                        th3 = th;
                        r1 = r11;
                    }
                    try {
                        throw th3;
                    } catch (Throwable th10) {
                        th = th10;
                        th2 = th;
                        r5 = r1;
                        r5.f37633d.m17845a();
                        throw th2;
                    }
                    c8473c2 = c8473c;
                    this = r11;
                    abstractC8630hArr = abstractC8630hArr2;
                }
                this = this.f37633d;
                this.m17845a();
                return c9132x0;
            } catch (Throwable th11) {
                r5 = this;
                th2 = th11;
            }
        } catch (Throwable th12) {
            th = th12;
            r1 = this;
        }
    }

    @Override // p430rr.InterfaceC8997d3
    /* JADX INFO: renamed from: d */
    public final Runnable mo18268d(InterfaceC8990c3 interfaceC8990c3) {
        C8114d c8114d = (C8114d) interfaceC8990c3;
        this.f37637h = c8114d;
        this.f37634e = new RunnableC9057m0(c8114d, 0);
        this.f37635f = new RunnableC9057m0(c8114d, 1);
        this.f37636g = new RunnableC9057m0(c8114d, 2);
        return null;
    }

    @Override // p403qr.InterfaceC8625f0
    /* JADX INFO: renamed from: e */
    public final C8628g0 mo17721e() {
        return this.f37630a;
    }

    /* JADX INFO: renamed from: f */
    public final C9064n0 m18391f(C8977a4 c8977a4, AbstractC8630h[] abstractC8630hArr, C8646m0 c8646m0, String str, String str2) {
        int size;
        C9064n0 c9064n0 = new C9064n0(this, c8977a4, abstractC8630hArr, str, str2);
        if (c8977a4.f37308a.m17685b() && c8646m0 != null && (c8646m0.f36404a != null || !c8646m0.f36406c.m17839f())) {
            c9064n0.f37613n = c8646m0.f36406c;
        }
        this.f37638i.add(c9064n0);
        synchronized (this.f37631b) {
            size = this.f37638i.size();
        }
        if (size == 1) {
            this.f37633d.m17846b(this.f37634e);
        }
        for (AbstractC8630h abstractC8630h : abstractC8630hArr) {
            abstractC8630h.mo17748a();
        }
        return c9064n0;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m18392h() {
        boolean z9;
        synchronized (this.f37631b) {
            z9 = !this.f37638i.isEmpty();
        }
        return z9;
    }

    /* JADX INFO: renamed from: i */
    public final void m18393i(AbstractC8652o0 abstractC8652o0) {
        RunnableC9057m0 runnableC9057m0;
        synchronized (this.f37631b) {
            this.f37639j = new C8473c(18, abstractC8652o0, (C8668t1) this.f37639j.f35951b);
            if (abstractC8652o0 != null && m18392h()) {
                ArrayList<C9064n0> arrayList = new ArrayList((Collection) this.f37638i);
                ArrayList arrayList2 = new ArrayList();
                for (C9064n0 c9064n0 : arrayList) {
                    C8646m0 c8646m0Mo17808a = abstractC8652o0.mo17808a(c9064n0.f37610k);
                    C8610b c8610b = c9064n0.f37610k.f37308a;
                    if (c8610b.m17685b() && (c8646m0Mo17808a.f36404a != null || !c8646m0Mo17808a.f36406c.m17839f())) {
                        c9064n0.f37613n = c8646m0Mo17808a.f36406c;
                    }
                    InterfaceC9143z interfaceC9143zM18318e = AbstractC9023h1.m18318e(c8646m0Mo17808a, c8610b.m17685b());
                    if (interfaceC9143zM18318e != null) {
                        c9064n0.m18386p();
                        Executor executor = this.f37632c;
                        Executor executor2 = c8610b.f36306b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        C8657q c8657q = c9064n0.f37611l;
                        C8657q c8657qM17822a = c8657q.m17822a();
                        try {
                            C8977a4 c8977a4 = c9064n0.f37610k;
                            InterfaceC9125w interfaceC9125wMo18375c = interfaceC9143zM18318e.mo18375c(c8977a4.f37310c, c8977a4.f37309b, c8977a4.f37308a, c9064n0.f37612m);
                            c8657q.m17823c(c8657qM17822a);
                            c9064n0.m18386p();
                            RunnableC9085q0 runnableC9085q0M18388r = c9064n0.m18388r(interfaceC9125wMo18375c);
                            if (runnableC9085q0M18388r != null) {
                                executor.execute(runnableC9085q0M18388r);
                            }
                            arrayList2.add(c9064n0);
                        } catch (Throwable th2) {
                            c8657q.m17823c(c8657qM17822a);
                            throw th2;
                        }
                    } else {
                        String str = "connecting";
                        if (c8646m0Mo17808a.f36404a != null) {
                            str = "subchannel_state_mismatch";
                        } else if (c8646m0Mo17808a.f36406c.m17839f()) {
                            String str2 = c8646m0Mo17808a.f36408e;
                            if (str2 != null) {
                                str = str2;
                            }
                        } else {
                            str = "picker_failing_with_wait_for_ready";
                        }
                        String strM18390g = m18390g(c8646m0Mo17808a);
                        synchronized (c9064n0) {
                            try {
                                if (c9064n0.f37603d == null) {
                                    if (!Objects.equals(c9064n0.f37614o, str)) {
                                        if (c9064n0.f37614o != null) {
                                            for (AbstractC8630h abstractC8630h : c9064n0.f37612m) {
                                                abstractC8630h.mo17761n();
                                            }
                                        }
                                        c9064n0.f37614o = str;
                                        c9064n0.f37615p = null;
                                        for (AbstractC8630h abstractC8630h2 : c9064n0.f37612m) {
                                            abstractC8630h2.mo17763p(str, strM18390g != null ? strM18390g : "");
                                        }
                                    }
                                    if (strM18390g != null && !Objects.equals(c9064n0.f37615p, strM18390g)) {
                                        c9064n0.f37615p = strM18390g;
                                        for (AbstractC8630h abstractC8630h3 : c9064n0.f37612m) {
                                            abstractC8630h3.mo17762o(strM18390g);
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
                synchronized (this.f37631b) {
                    try {
                        if (m18392h()) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                this.f37638i.remove((C9064n0) it.next());
                            }
                            if (this.f37638i.isEmpty()) {
                                this.f37638i = new LinkedHashSet();
                            }
                            if (!m18392h()) {
                                this.f37633d.m17846b(this.f37635f);
                                if (((C8668t1) this.f37639j.f35951b) != null && (runnableC9057m0 = this.f37636g) != null) {
                                    this.f37633d.m17846b(runnableC9057m0);
                                    this.f37636g = null;
                                }
                            }
                            this.f37633d.m17845a();
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            }
        }
    }
}

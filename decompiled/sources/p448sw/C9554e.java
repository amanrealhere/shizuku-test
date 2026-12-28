package p448sw;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;
import p511vw.InterfaceC10847x;

/* JADX INFO: renamed from: sw.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9554e extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public int f39217b;

    /* JADX INFO: renamed from: c */
    public List f39218c;

    /* JADX INFO: renamed from: d */
    public List f39219d;

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C9558i c9558iM18705f = m18705f();
        c9558iM18705f.mo17391b();
        return c9558iM18705f;
    }

    public final Object clone() {
        C9554e c9554e = new C9554e();
        List list = Collections.EMPTY_LIST;
        c9554e.f39218c = list;
        c9554e.f39219d = list;
        c9554e.m18706g(m18705f());
        return c9554e;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C9558i c9558i = null;
        try {
            try {
                C9558i.f39241H.getClass();
                m18706g(new C9558i(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C9558i c9558i2 = (C9558i) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c9558i = c9558i2;
                    if (c9558i != null) {
                        m18706g(c9558i);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c9558i != null) {
                m18706g(c9558i);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m18706g((C9558i) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C9558i m18705f() {
        C9558i c9558i = new C9558i(this);
        if ((this.f39217b & 1) == 1) {
            this.f39218c = Collections.unmodifiableList(this.f39218c);
            this.f39217b &= -2;
        }
        c9558i.f39244b = this.f39218c;
        if ((this.f39217b & 2) == 2) {
            this.f39219d = Collections.unmodifiableList(this.f39219d);
            this.f39217b &= -3;
        }
        c9558i.f39245c = this.f39219d;
        return c9558i;
    }

    /* JADX INFO: renamed from: g */
    public final void m18706g(C9558i c9558i) {
        if (c9558i == C9558i.f39242s) {
            return;
        }
        if (!c9558i.f39244b.isEmpty()) {
            if (this.f39218c.isEmpty()) {
                this.f39218c = c9558i.f39244b;
                this.f39217b &= -2;
            } else {
                if ((this.f39217b & 1) != 1) {
                    this.f39218c = new ArrayList(this.f39218c);
                    this.f39217b |= 1;
                }
                this.f39218c.addAll(c9558i.f39244b);
            }
        }
        if (!c9558i.f39245c.isEmpty()) {
            if (this.f39219d.isEmpty()) {
                this.f39219d = c9558i.f39245c;
                this.f39217b &= -3;
            } else {
                if ((this.f39217b & 2) != 2) {
                    this.f39219d = new ArrayList(this.f39219d);
                    this.f39217b |= 2;
                }
                this.f39219d.addAll(c9558i.f39245c);
            }
        }
        this.f43155a = this.f43155a.m20157f(c9558i.f39243a);
    }
}

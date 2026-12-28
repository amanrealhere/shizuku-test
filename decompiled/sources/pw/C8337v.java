package pw;

import androidx.fragment.app.C0436e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10831k;
import p511vw.AbstractC10833l;
import p511vw.AbstractC10839p;
import p511vw.C10819e;
import p511vw.C10823g;
import p511vw.C10843t;

/* JADX INFO: renamed from: pw.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C8337v extends AbstractC10833l {

    /* JADX INFO: renamed from: d */
    public int f35292d;

    /* JADX INFO: renamed from: e */
    public int f35293e;

    /* JADX INFO: renamed from: f */
    public List f35294f;

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: c */
    public final AbstractC10811a mo17378c() {
        C8339w c8339wM17462g = m17462g();
        if (c8339wM17462g.mo17391b()) {
            return c8339wM17462g;
        }
        throw new C0436e0();
    }

    public final Object clone() {
        C8337v c8337v = new C8337v();
        c8337v.f35294f = Collections.EMPTY_LIST;
        c8337v.m17463i(m17462g());
        return c8337v;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: d */
    public final AbstractC10831k mo17379d(C10819e c10819e, C10823g c10823g) throws Throwable {
        C8339w c8339w = null;
        try {
            try {
                C8339w.f35312L.getClass();
                m17463i(new C8339w(c10819e, c10823g));
                return this;
            } catch (C10843t e2) {
                C8339w c8339w2 = (C8339w) e2.f43168a;
                try {
                    throw e2;
                } catch (Throwable th2) {
                    th = th2;
                    c8339w = c8339w2;
                    if (c8339w != null) {
                        m17463i(c8339w);
                    }
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (c8339w != null) {
                m17463i(c8339w);
            }
            throw th;
        }
    }

    @Override // p511vw.AbstractC10831k
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ AbstractC10831k mo17380e(AbstractC10839p abstractC10839p) {
        m17463i((C8339w) abstractC10839p);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C8339w m17462g() {
        C8339w c8339w = new C8339w(this);
        int i11 = this.f35292d;
        int i12 = (i11 & 1) != 1 ? 0 : 1;
        c8339w.f35315d = this.f35293e;
        if ((i11 & 2) == 2) {
            this.f35294f = Collections.unmodifiableList(this.f35294f);
            this.f35292d &= -3;
        }
        c8339w.f35316e = this.f35294f;
        c8339w.f35314c = i12;
        return c8339w;
    }

    /* JADX INFO: renamed from: i */
    public final void m17463i(C8339w c8339w) {
        if (c8339w == C8339w.f35311H) {
            return;
        }
        if ((c8339w.f35314c & 1) == 1) {
            int i11 = c8339w.f35315d;
            this.f35292d = 1 | this.f35292d;
            this.f35293e = i11;
        }
        if (!c8339w.f35316e.isEmpty()) {
            if (this.f35294f.isEmpty()) {
                this.f35294f = c8339w.f35316e;
                this.f35292d &= -3;
            } else {
                if ((this.f35292d & 2) != 2) {
                    this.f35294f = new ArrayList(this.f35294f);
                    this.f35292d |= 2;
                }
                this.f35294f.addAll(c8339w.f35316e);
            }
        }
        m20208f(c8339w);
        this.f43155a = this.f43155a.m20157f(c8339w.f35313b);
    }
}

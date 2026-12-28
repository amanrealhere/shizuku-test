package com.google.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.protobuf.f6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1820f6 extends C1832g6 {

    /* JADX INFO: renamed from: H */
    public final Method f7569H;

    /* JADX INFO: renamed from: L */
    public final boolean f7570L;

    /* JADX INFO: renamed from: M */
    public final Method f7571M;

    /* JADX INFO: renamed from: Q */
    public final Method f7572Q;

    /* JADX INFO: renamed from: X */
    public final Method f7573X;

    /* JADX INFO: renamed from: f */
    public final C1818f4 f7574f;

    /* JADX INFO: renamed from: s */
    public final Method f7575s;

    public C1820f6(C1878k4 c1878k4, String str, Class cls, Class cls2, String str2) {
        super(c1878k4, str, cls, cls2, str2);
        this.f7574f = c1878k4.m4201m();
        this.f7575s = AbstractC1880k6.m4215D((Class) this.f7591c, "valueOf", new Class[]{C1842h4.class});
        this.f7569H = AbstractC1880k6.m4215D((Class) this.f7591c, "getValueDescriptor", new Class[0]);
        boolean zM4195A = c1878k4.m4195A();
        this.f7570L = !zM4195A;
        if (zM4195A) {
            return;
        }
        this.f7571M = AbstractC1880k6.m4215D(cls, AbstractC2834b.m8493j("get", str, "Value"), new Class[0]);
        this.f7572Q = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str, "Value"), new Class[0]);
        this.f7573X = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("set", str, "Value"), new Class[]{Integer.TYPE});
    }

    @Override // com.google.protobuf.C1832g6, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: b */
    public final Object mo268b(AbstractC1880k6 abstractC1880k6) {
        if (this.f7570L) {
            return this.f7574f.m4034m(((Integer) AbstractC1880k6.m4216E(abstractC1880k6, this.f7571M, new Object[0])).intValue());
        }
        return AbstractC1880k6.m4216E(super.mo268b(abstractC1880k6), this.f7569H, new Object[0]);
    }

    @Override // com.google.protobuf.C1832g6, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: d */
    public final Object mo270d(AbstractC1987t5 abstractC1987t5) {
        if (this.f7570L) {
            return this.f7574f.m4034m(((Integer) AbstractC1880k6.m4216E(abstractC1987t5, this.f7572Q, new Object[0])).intValue());
        }
        return AbstractC1880k6.m4216E(super.mo270d(abstractC1987t5), this.f7569H, new Object[0]);
    }

    @Override // com.google.protobuf.C1832g6, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: i */
    public final void mo275i(AbstractC1987t5 abstractC1987t5, Object obj) {
        if (this.f7570L) {
            AbstractC1880k6.m4216E(abstractC1987t5, this.f7573X, new Object[]{Integer.valueOf(((C1842h4) obj).f7613c.f8028e)});
        } else {
            super.mo275i(abstractC1987t5, AbstractC1880k6.m4216E(null, this.f7575s, new Object[]{obj}));
        }
    }
}

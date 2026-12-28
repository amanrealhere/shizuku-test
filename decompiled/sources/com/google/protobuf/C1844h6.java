package com.google.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.google.protobuf.h6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1844h6 extends C1832g6 {

    /* JADX INFO: renamed from: H */
    public final Method f7616H;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f7617f;

    /* JADX INFO: renamed from: s */
    public final Method f7618s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1844h6(C1878k4 c1878k4, String str, Class cls, Class cls2, String str2, int i11) {
        super(c1878k4, str, cls, cls2, str2);
        this.f7617f = i11;
        switch (i11) {
            case 1:
                super(c1878k4, str, cls, cls2, str2);
                this.f7618s = AbstractC1880k6.m4215D(cls, AbstractC2834b.m8493j("get", str, "Bytes"), new Class[0]);
                this.f7616H = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("set", str, "Bytes"), new Class[]{ByteString.class});
                break;
            default:
                this.f7618s = AbstractC1880k6.m4215D((Class) this.f7591c, "newBuilder", new Class[0]);
                this.f7616H = AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str, "Builder"), new Class[0]);
                break;
        }
    }

    @Override // com.google.protobuf.C1832g6, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: f */
    public AbstractC1752a mo272f() {
        switch (this.f7617f) {
            case 0:
                return (AbstractC1752a) AbstractC1880k6.m4216E(null, this.f7618s, new Object[0]);
            default:
                return super.mo272f();
        }
    }

    @Override // com.google.protobuf.C1832g6, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: g */
    public Object mo273g(AbstractC1880k6 abstractC1880k6) {
        switch (this.f7617f) {
            case 1:
                return AbstractC1880k6.m4216E(abstractC1880k6, this.f7618s, new Object[0]);
            default:
                return super.mo273g(abstractC1880k6);
        }
    }

    @Override // com.google.protobuf.C1832g6, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: i */
    public final void mo275i(AbstractC1987t5 abstractC1987t5, Object obj) {
        switch (this.f7617f) {
            case 0:
                if (!((Class) this.f7591c).isInstance(obj)) {
                    obj = ((AbstractC1752a) AbstractC1880k6.m4216E(null, this.f7618s, new Object[0])).mo3863J((AbstractC1777c) obj).mo3894t();
                }
                super.mo275i(abstractC1987t5, obj);
                break;
            default:
                if (!(obj instanceof ByteString)) {
                    super.mo275i(abstractC1987t5, obj);
                } else {
                    AbstractC1880k6.m4216E(abstractC1987t5, this.f7616H, new Object[]{obj});
                }
                break;
        }
    }

    @Override // com.google.protobuf.C1832g6, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: n */
    public AbstractC1752a mo279n(AbstractC1987t5 abstractC1987t5) {
        switch (this.f7617f) {
            case 0:
                return (AbstractC1752a) AbstractC1880k6.m4216E(abstractC1987t5, this.f7616H, new Object[0]);
            default:
                return super.mo279n(abstractC1987t5);
        }
    }
}

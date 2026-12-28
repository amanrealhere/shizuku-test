package com.google.protobuf;

import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Method;
import p004a3.C0080h;

/* JADX INFO: renamed from: com.google.protobuf.e6 */
/* JADX INFO: loaded from: classes.dex */
public final class C1808e6 extends C0080h {

    /* JADX INFO: renamed from: d */
    public final Method f7552d;

    public C1808e6(String str, Class cls, Class cls2) {
        super(str, cls, cls2);
        this.f7552d = AbstractC1880k6.m4215D((Class) this.f202b, "newBuilder", new Class[0]);
        AbstractC1880k6.m4215D(cls2, AbstractC2834b.m8493j("get", str, "Builder"), new Class[]{Integer.TYPE});
    }

    @Override // p004a3.C0080h, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: f */
    public final AbstractC1752a mo272f() {
        return (AbstractC1752a) AbstractC1880k6.m4216E(null, this.f7552d, new Object[0]);
    }

    @Override // p004a3.C0080h, com.google.protobuf.InterfaceC1759a6
    /* JADX INFO: renamed from: k */
    public final void mo277k(AbstractC1987t5 abstractC1987t5, Object obj) {
        if (!((Class) this.f202b).isInstance(obj)) {
            obj = ((AbstractC1752a) AbstractC1880k6.m4216E(null, this.f7552d, new Object[0])).mo3863J((AbstractC1777c) obj).mo3874z();
        }
        super.mo277k(abstractC1987t5, obj);
    }
}

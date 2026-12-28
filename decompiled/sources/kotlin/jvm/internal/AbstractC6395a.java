package kotlin.jvm.internal;

import java.io.Serializable;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: kotlin.jvm.internal.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6395a implements InterfaceC6401f, Serializable {

    /* JADX INFO: renamed from: a */
    public final Object f28136a;

    /* JADX INFO: renamed from: b */
    public final Class f28137b;

    /* JADX INFO: renamed from: c */
    public final String f28138c;

    /* JADX INFO: renamed from: d */
    public final String f28139d;

    /* JADX INFO: renamed from: e */
    public final boolean f28140e = false;

    /* JADX INFO: renamed from: f */
    public final int f28141f;

    /* JADX INFO: renamed from: s */
    public final int f28142s;

    public AbstractC6395a(int i11, int i12, Class cls, Object obj, String str, String str2) {
        this.f28136a = obj;
        this.f28137b = cls;
        this.f28138c = str;
        this.f28139d = str2;
        this.f28141f = i11;
        this.f28142s = i12 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC6395a)) {
            return false;
        }
        AbstractC6395a abstractC6395a = (AbstractC6395a) obj;
        return this.f28140e == abstractC6395a.f28140e && this.f28141f == abstractC6395a.f28141f && this.f28142s == abstractC6395a.f28142s && AbstractC6405j.m14274b(this.f28136a, abstractC6395a.f28136a) && this.f28137b.equals(abstractC6395a.f28137b) && this.f28138c.equals(abstractC6395a.f28138c) && this.f28139d.equals(abstractC6395a.f28139d);
    }

    @Override // kotlin.jvm.internal.InterfaceC6401f
    public final int getArity() {
        return this.f28141f;
    }

    public final int hashCode() {
        Object obj = this.f28136a;
        return ((((AbstractC6317a.m14159c(AbstractC6317a.m14159c((this.f28137b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.f28138c), 31, this.f28139d) + (this.f28140e ? 1231 : 1237)) * 31) + this.f28141f) * 31) + this.f28142s;
    }

    public final String toString() {
        return AbstractC6416u.f28156a.mo14293h(this);
    }
}

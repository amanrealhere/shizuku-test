package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: renamed from: kotlin.jvm.internal.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6406k implements InterfaceC6401f, Serializable {

    /* JADX INFO: renamed from: a */
    public final int f28149a;

    public AbstractC6406k(int i11) {
        this.f28149a = i11;
    }

    @Override // kotlin.jvm.internal.InterfaceC6401f
    public final int getArity() {
        return this.f28149a;
    }

    public final String toString() {
        String strMo14294i = AbstractC6416u.f28156a.mo14294i(this);
        AbstractC6405j.m14277e(strMo14294i, "renderLambdaToString(...)");
        return strMo14294i;
    }
}

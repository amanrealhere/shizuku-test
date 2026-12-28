package su;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.InterfaceC6401f;

/* JADX INFO: renamed from: su.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9533g extends AbstractC9532f implements InterfaceC6401f {

    /* JADX INFO: renamed from: e */
    public final int f39167e;

    public AbstractC9533g(int i11, Continuation continuation) {
        super(continuation);
        this.f39167e = i11;
    }

    @Override // kotlin.jvm.internal.InterfaceC6401f
    public final int getArity() {
        return this.f39167e;
    }

    @Override // su.AbstractC9527a
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strMo14293h = AbstractC6416u.f28156a.mo14293h(this);
        AbstractC6405j.m14277e(strMo14293h, "renderLambdaToString(...)");
        return strMo14293h;
    }
}

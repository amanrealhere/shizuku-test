package su;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.InterfaceC6401f;

/* JADX INFO: renamed from: su.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9534h extends AbstractC9529c implements InterfaceC6401f {
    private final int arity;

    public AbstractC9534h(int i11, Continuation continuation) {
        super(continuation);
        this.arity = i11;
    }

    @Override // kotlin.jvm.internal.InterfaceC6401f
    public int getArity() {
        return this.arity;
    }

    @Override // su.AbstractC9527a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strMo14293h = AbstractC6416u.f28156a.mo14293h(this);
        AbstractC6405j.m14277e(strMo14293h, "renderLambdaToString(...)");
        return strMo14293h;
    }
}

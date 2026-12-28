package kotlin.jvm.internal;

import p021ay.C0875c0;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5840f;

/* JADX INFO: renamed from: kotlin.jvm.internal.g */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6402g extends AbstractC6398c implements InterfaceC6401f, InterfaceC5840f {
    private final int arity;
    private final int flags;

    public AbstractC6402g(int i11, int i12, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, (i12 & 1) == 1);
        this.arity = i11;
        this.flags = 0;
    }

    @Override // kotlin.jvm.internal.AbstractC6398c
    public InterfaceC5834c computeReflected() {
        return AbstractC6416u.f28156a.mo14286a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6402g) {
            AbstractC6402g abstractC6402g = (AbstractC6402g) obj;
            return getName().equals(abstractC6402g.getName()) && getSignature().equals(abstractC6402g.getSignature()) && this.flags == abstractC6402g.flags && this.arity == abstractC6402g.arity && AbstractC6405j.m14274b(getBoundReceiver(), abstractC6402g.getBoundReceiver()) && AbstractC6405j.m14274b(getOwner(), abstractC6402g.getOwner());
        }
        if (obj instanceof InterfaceC5840f) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC6401f
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p224iv.InterfaceC5840f
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p224iv.InterfaceC5840f
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p224iv.InterfaceC5840f
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p224iv.InterfaceC5840f
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // p224iv.InterfaceC5834c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC5834c interfaceC5834cCompute = compute();
        if (interfaceC5834cCompute != this) {
            return interfaceC5834cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.AbstractC6398c
    public InterfaceC5840f getReflected() {
        InterfaceC5834c interfaceC5834cCompute = compute();
        if (interfaceC5834cCompute != this) {
            return (InterfaceC5840f) interfaceC5834cCompute;
        }
        throw new C0875c0();
    }
}

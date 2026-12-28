package kotlin.jvm.internal;

import kotlin.reflect.KProperty;
import p021ay.C0875c0;
import p224iv.InterfaceC5834c;

/* JADX INFO: renamed from: kotlin.jvm.internal.p */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6411p extends AbstractC6398c implements KProperty {

    /* JADX INFO: renamed from: a */
    public final boolean f28151a;

    public AbstractC6411p(Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.f28151a = (i11 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.AbstractC6398c
    public final InterfaceC5834c compute() {
        return this.f28151a ? this : super.compute();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6411p) {
            AbstractC6411p abstractC6411p = (AbstractC6411p) obj;
            return getOwner().equals(abstractC6411p.getOwner()) && getName().equals(abstractC6411p.getName()) && getSignature().equals(abstractC6411p.getSignature()) && AbstractC6405j.m14274b(getBoundReceiver(), abstractC6411p.getBoundReceiver());
        }
        if (obj instanceof KProperty) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.AbstractC6398c
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final KProperty getReflected() {
        if (this.f28151a) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        InterfaceC5834c interfaceC5834cCompute = compute();
        if (interfaceC5834cCompute != this) {
            return (KProperty) interfaceC5834cCompute;
        }
        throw new C0875c0();
    }

    public final int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC5834c interfaceC5834cCompute = compute();
        if (interfaceC5834cCompute != this) {
            return interfaceC5834cCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}

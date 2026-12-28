package p206i0;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import p041c1.InterfaceC1325j;

/* JADX INFO: renamed from: i0.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5559h0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25463b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC1325j f25464c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5559h0(InterfaceC1325j interfaceC1325j, int i11) {
        super(1);
        this.f25463b = i11;
        this.f25464c = interfaceC1325j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f25463b) {
            case 0:
                InterfaceC1325j interfaceC1325j = this.f25464c;
                return Boolean.valueOf(interfaceC1325j != null ? interfaceC1325j.mo3040b(obj) : true);
            default:
                return new C5563j0(this.f25464c, (Map) obj);
        }
    }
}

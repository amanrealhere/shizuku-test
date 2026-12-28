package p256k2;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p041c1.C1317b;
import p041c1.InterfaceC1328m;

/* JADX INFO: renamed from: k2.u */
/* JADX INFO: loaded from: classes.dex */
public final class C6307u implements InterfaceC1328m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC6406k f27864a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC6406k f27865b;

    /* JADX WARN: Multi-variable type inference failed */
    public C6307u(Function2 function2, Function1 function1) {
        this.f27864a = (AbstractC6406k) function2;
        this.f27865b = (AbstractC6406k) function1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // p041c1.InterfaceC1328m
    /* JADX INFO: renamed from: a */
    public final Object mo2212a(Object obj) {
        return this.f27865b.invoke(obj);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.k] */
    @Override // p041c1.InterfaceC1328m
    /* JADX INFO: renamed from: b */
    public final Object mo2213b(C1317b c1317b, Object obj) {
        return this.f27864a.invoke(c1317b, obj);
    }
}

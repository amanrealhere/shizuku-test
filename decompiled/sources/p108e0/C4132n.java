package p108e0;

import kotlin.jvm.internal.AbstractC6406k;
import p450t0.C9619a1;
import p504vm.C10762a;

/* JADX INFO: renamed from: e0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C4132n implements InterfaceC4130m0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10762a f21138a;

    public C4132n(C10762a c10762a) {
        this.f21138a = c10762a;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    @Override // p108e0.InterfaceC4130m0
    /* JADX INFO: renamed from: a */
    public final float mo11559a(float f11) {
        if (Float.isNaN(f11)) {
            return 0.0f;
        }
        C10762a c10762a = this.f21138a;
        float fFloatValue = ((Number) ((AbstractC6406k) c10762a.f42934b).invoke(Float.valueOf(f11))).floatValue();
        ((C9619a1) c10762a.f42938f).setValue(Boolean.valueOf(fFloatValue > 0.0f));
        ((C9619a1) c10762a.f42939s).setValue(Boolean.valueOf(fFloatValue < 0.0f));
        return fFloatValue;
    }
}

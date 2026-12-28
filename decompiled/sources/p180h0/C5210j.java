package p180h0;

import kotlin.jvm.internal.AbstractC6411p;
import kotlin.jvm.internal.AbstractC6416u;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5853q;
import p224iv.InterfaceC5854r;
import p450t0.InterfaceC9698z1;

/* JADX INFO: renamed from: h0.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5210j extends AbstractC6411p implements InterfaceC5854r {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24310b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5210j(int i11, int i12, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i11);
        this.f24310b = i12;
    }

    @Override // kotlin.jvm.internal.AbstractC6398c
    public final InterfaceC5834c computeReflected() {
        return AbstractC6416u.f28156a.mo14291f(this);
    }

    @Override // p224iv.InterfaceC5854r
    public final Object get() {
        switch (this.f24310b) {
            case 0:
                return ((InterfaceC9698z1) this.receiver).getValue();
            default:
                return this.receiver.getClass().getSimpleName();
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }

    @Override // kotlin.reflect.KProperty
    /* JADX INFO: renamed from: b */
    public final InterfaceC5853q mo11109b() {
        return ((InterfaceC5854r) getReflected()).mo11109b();
    }
}

package p081d2;

import kotlin.jvm.internal.AbstractC6408m;
import kotlin.jvm.internal.AbstractC6416u;
import p224iv.InterfaceC5834c;
import p224iv.InterfaceC5844h;
import p224iv.InterfaceC5845i;
import p224iv.InterfaceC5853q;

/* JADX INFO: renamed from: d2.o */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3778o extends AbstractC6408m implements InterfaceC5845i {
    @Override // kotlin.jvm.internal.AbstractC6398c
    public final InterfaceC5834c computeReflected() {
        return AbstractC6416u.f28156a.mo14289d(this);
    }

    @Override // p224iv.InterfaceC5854r
    public final Object get() {
        return ((C3790r) this.receiver).getLayoutDirection();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }

    @Override // kotlin.reflect.KProperty
    /* JADX INFO: renamed from: b */
    public final InterfaceC5853q mo11109b() {
        return ((InterfaceC5845i) getReflected()).mo11109b();
    }

    @Override // p224iv.InterfaceC5848l
    /* JADX INFO: renamed from: c */
    public final InterfaceC5844h mo11110c() {
        return ((InterfaceC5845i) getReflected()).mo11110c();
    }
}

package androidx.compose.foundation;

import p079d0.C3660n0;
import p079d0.C3662o0;
import p079d0.InterfaceC3656l0;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p135f1.AbstractC4520m;
import p135f1.InterfaceC4519l;
import p450t0.C9620a2;

/* JADX INFO: renamed from: androidx.compose.foundation.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0285d {

    /* JADX INFO: renamed from: a */
    public static final C9620a2 f1247a = new C9620a2(C3660n0.f19698c);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4519l m739a(InterfaceC4519l interfaceC4519l, C4462i c4462i, InterfaceC3656l0 interfaceC3656l0) {
        if (interfaceC3656l0 == null) {
            return interfaceC4519l;
        }
        return interfaceC3656l0 instanceof InterfaceC3668r0 ? interfaceC4519l.mo11932d(new IndicationModifierElement(c4462i, (InterfaceC3668r0) interfaceC3656l0)) : AbstractC4520m.m11934a(interfaceC4519l, new C3662o0(0, interfaceC3656l0, c4462i));
    }
}

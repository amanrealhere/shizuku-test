package androidx.compose.foundation.selection;

import androidx.compose.foundation.AbstractC0285d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p079d0.InterfaceC3656l0;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p135f1.AbstractC4520m;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p208i2.C5609f;

/* JADX INFO: renamed from: androidx.compose.foundation.selection.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0295b {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4519l m771a(InterfaceC4519l interfaceC4519l, boolean z9, C4462i c4462i, InterfaceC3656l0 interfaceC3656l0, boolean z11, C5609f c5609f, Function0 function0) {
        InterfaceC4519l interfaceC4519lMo11932d;
        if (interfaceC3656l0 instanceof InterfaceC3668r0) {
            interfaceC4519lMo11932d = new SelectableElement(z9, c4462i, (InterfaceC3668r0) interfaceC3656l0, z11, c5609f, function0);
        } else if (interfaceC3656l0 == null) {
            interfaceC4519lMo11932d = new SelectableElement(z9, c4462i, null, z11, c5609f, function0);
        } else {
            C4516i c4516i = C4516i.f22167a;
            interfaceC4519lMo11932d = c4462i != null ? AbstractC0285d.m739a(c4516i, c4462i, interfaceC3656l0).mo11932d(new SelectableElement(z9, c4462i, null, z11, c5609f, function0)) : AbstractC4520m.m11934a(c4516i, new C0294a(interfaceC3656l0, z9, z11, c5609f, function0));
        }
        return interfaceC4519l.mo11932d(interfaceC4519lMo11932d);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4519l m772b(InterfaceC4519l interfaceC4519l, boolean z9, C4462i c4462i, boolean z11, C5609f c5609f, Function1 function1) {
        return interfaceC4519l.mo11932d(new ToggleableElement(z9, c4462i, z11, c5609f, function1));
    }
}

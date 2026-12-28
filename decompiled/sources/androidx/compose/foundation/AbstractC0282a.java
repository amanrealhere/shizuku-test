package androidx.compose.foundation;

import kotlin.jvm.functions.Function0;
import p079d0.InterfaceC3656l0;
import p079d0.InterfaceC3668r0;
import p134f0.C4462i;
import p135f1.AbstractC4520m;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;
import p299m1.InterfaceC7052h0;

/* JADX INFO: renamed from: androidx.compose.foundation.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0282a {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4519l m735a(InterfaceC4519l interfaceC4519l, long j11, InterfaceC7052h0 interfaceC7052h0) {
        return interfaceC4519l.mo11932d(new BackgroundElement(j11, interfaceC7052h0));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4519l m736b(InterfaceC4519l interfaceC4519l, C4462i c4462i, InterfaceC3656l0 interfaceC3656l0, boolean z9, Function0 function0) {
        InterfaceC4519l interfaceC4519lMo11932d;
        if (interfaceC3656l0 instanceof InterfaceC3668r0) {
            interfaceC4519lMo11932d = new ClickableElement(c4462i, (InterfaceC3668r0) interfaceC3656l0, z9, function0);
        } else if (interfaceC3656l0 == null) {
            interfaceC4519lMo11932d = new ClickableElement(c4462i, null, z9, function0);
        } else {
            C4516i c4516i = C4516i.f22167a;
            interfaceC4519lMo11932d = c4462i != null ? AbstractC0285d.m739a(c4516i, c4462i, interfaceC3656l0).mo11932d(new ClickableElement(c4462i, null, z9, function0)) : AbstractC4520m.m11934a(c4516i, new C0283b(interfaceC3656l0, z9, function0));
        }
        return interfaceC4519l.mo11932d(interfaceC4519lMo11932d);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC4519l m737c(InterfaceC4519l interfaceC4519l, C4462i c4462i) {
        return interfaceC4519l.mo11932d(new HoverableElement(c4462i));
    }
}

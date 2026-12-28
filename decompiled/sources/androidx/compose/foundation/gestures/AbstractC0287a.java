package androidx.compose.foundation.gestures;

import kotlin.jvm.internal.C6412q;
import p079d0.C3625a;
import p079d0.EnumC3670s0;
import p079d0.InterfaceC3684z0;
import p108e0.C4104d1;
import p108e0.C4129m;
import p108e0.C4136o0;
import p108e0.C4139p0;
import p108e0.C4142q0;
import p108e0.C4145r0;
import p108e0.EnumC4118i0;
import p108e0.InterfaceC4157x0;
import p134f0.C4462i;
import p135f1.InterfaceC4519l;
import p274l1.C6518c;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0287a {

    /* JADX INFO: renamed from: a */
    public static final C4139p0 f1264a = new C4139p0();

    /* JADX INFO: renamed from: b */
    public static final C4136o0 f1265b = new C4136o0();

    /* JADX INFO: renamed from: c */
    public static final C4142q0 f1266c = new C4142q0();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m740a(C4104d1 c4104d1, long j11, AbstractC9529c abstractC9529c) {
        C4145r0 c4145r0;
        C6412q c6412q;
        C4104d1 c4104d2;
        if (abstractC9529c instanceof C4145r0) {
            c4145r0 = (C4145r0) abstractC9529c;
            int i11 = c4145r0.f21163H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4145r0.f21163H = i11 - Integer.MIN_VALUE;
            } else {
                c4145r0 = new C4145r0(abstractC9529c);
            }
        } else {
            c4145r0 = new C4145r0(abstractC9529c);
        }
        Object obj = c4145r0.f21166s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4145r0.f21163H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c6412q = new C6412q();
            EnumC3670s0 enumC3670s0 = EnumC3670s0.Default;
            C3625a c3625a = new C3625a(1, j11, c4104d1, c6412q, null);
            c4145r0.f21164e = c4104d1;
            c4145r0.f21165f = c6412q;
            c4145r0.f21163H = 1;
            if (c4104d1.m11549e(enumC3670s0, c3625a, c4145r0) == enumC9174a) {
                return enumC9174a;
            }
            c4104d2 = c4104d1;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C6412q c6412q2 = c4145r0.f21165f;
            C4104d1 c4104d3 = c4145r0.f21164e;
            AbstractC11267qe.m20542b(obj);
            c6412q = c6412q2;
            c4104d2 = c4104d3;
        }
        return new C6518c(c4104d2.m11551g(c6412q.f28152a));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4519l m741b(InterfaceC4519l interfaceC4519l, InterfaceC4157x0 interfaceC4157x0, EnumC4118i0 enumC4118i0, InterfaceC3684z0 interfaceC3684z0, boolean z9, boolean z11, C4129m c4129m, C4462i c4462i) {
        return interfaceC4519l.mo11932d(new ScrollableElement(interfaceC3684z0, c4129m, enumC4118i0, interfaceC4157x0, c4462i, z9, z11));
    }
}

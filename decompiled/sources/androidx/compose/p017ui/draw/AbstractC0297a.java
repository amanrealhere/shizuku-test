package androidx.compose.p017ui.draw;

import kotlin.jvm.functions.Function1;
import p003a2.C0047o0;
import p135f1.C4508a;
import p135f1.C4511d;
import p135f1.InterfaceC4519l;
import p299m1.C7057k;
import p383q1.C8490a;

/* JADX INFO: renamed from: androidx.compose.ui.draw.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0297a {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4519l m775a(InterfaceC4519l interfaceC4519l, Function1 function1) {
        return interfaceC4519l.mo11932d(new DrawBehindElement(function1));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4519l m776b(InterfaceC4519l interfaceC4519l, C8490a c8490a, C4511d c4511d, C0047o0 c0047o0, C7057k c7057k, int i11) {
        if ((i11 & 4) != 0) {
            c4511d = C4508a.f22155e;
        }
        return interfaceC4519l.mo11932d(new PainterElement(c8490a, c4511d, c0047o0, 1.0f, c7057k));
    }
}

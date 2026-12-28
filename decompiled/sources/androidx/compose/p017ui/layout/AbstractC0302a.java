package androidx.compose.p017ui.layout;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p003a2.C0054s;
import p003a2.InterfaceC0032h0;
import p135f1.InterfaceC4519l;

/* JADX INFO: renamed from: androidx.compose.ui.layout.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0302a {
    /* JADX INFO: renamed from: a */
    public static final Object m783a(InterfaceC0032h0 interfaceC0032h0) {
        Object objMo89B = interfaceC0032h0.mo89B();
        C0054s c0054s = objMo89B instanceof C0054s ? (C0054s) objMo89B : null;
        if (c0054s != null) {
            return c0054s.f103Z;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4519l m784b(InterfaceC4519l interfaceC4519l, Function3 function3) {
        return interfaceC4519l.mo11932d(new LayoutElement(function3));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4519l m785c(Object obj) {
        return new LayoutIdElement(obj);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4519l m786d(InterfaceC4519l interfaceC4519l, Function1 function1) {
        return interfaceC4519l.mo11932d(new OnSizeChangedModifier(function1));
    }
}

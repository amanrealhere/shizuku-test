package androidx.compose.foundation;

import p042c2.AbstractC1414b1;
import p079d0.C3683z;
import p134f0.C4462i;
import p135f1.AbstractC4518k;
import p135f1.C4516i;
import p135f1.InterfaceC4519l;

/* JADX INFO: renamed from: androidx.compose.foundation.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0284c {
    static {
        new AbstractC1414b1() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            @Override // p042c2.AbstractC1414b1
            /* JADX INFO: renamed from: f */
            public final AbstractC4518k mo733f() {
                return new C3683z();
            }

            @Override // p042c2.AbstractC1414b1
            /* JADX INFO: renamed from: g */
            public final /* bridge */ /* synthetic */ void mo734g(AbstractC4518k abstractC4518k) {
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4519l m738a(InterfaceC4519l interfaceC4519l, boolean z9, C4462i c4462i) {
        return interfaceC4519l.mo11932d(z9 ? new FocusableElement(c4462i) : C4516i.f22167a);
    }
}

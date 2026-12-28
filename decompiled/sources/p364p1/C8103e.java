package p364p1;

import android.graphics.Outline;
import p299m1.C7051h;
import p299m1.InterfaceC7042c0;

/* JADX INFO: renamed from: p1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8103e {

    /* JADX INFO: renamed from: a */
    public static final C8103e f34271a = new C8103e();

    /* JADX INFO: renamed from: a */
    public final void m17190a(Outline outline, InterfaceC7042c0 interfaceC7042c0) {
        if (!(interfaceC7042c0 instanceof C7051h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C7051h) interfaceC7042c0).f30180a);
    }
}

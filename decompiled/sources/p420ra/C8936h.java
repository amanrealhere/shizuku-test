package p420ra;

import android.graphics.Typeface;
import p190ha.C5366a;
import p474u9.AbstractC10258s8;

/* JADX INFO: renamed from: ra.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8936h extends AbstractC10258s8 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8938j f37222a;

    public C8936h(C8938j c8938j) {
        this.f37222a = c8938j;
    }

    @Override // p474u9.AbstractC10258s8
    /* JADX INFO: renamed from: a */
    public final void mo12204a(int i11) {
        C8938j c8938j = this.f37222a;
        c8938j.f37227e = true;
        InterfaceC8937i interfaceC8937i = (InterfaceC8937i) c8938j.f37228f.get();
        if (interfaceC8937i != null) {
            ((C5366a) interfaceC8937i).invalidateSelf();
        }
    }

    @Override // p474u9.AbstractC10258s8
    /* JADX INFO: renamed from: b */
    public final void mo12205b(Typeface typeface, boolean z9) {
        if (z9) {
            return;
        }
        C8938j c8938j = this.f37222a;
        c8938j.f37227e = true;
        InterfaceC8937i interfaceC8937i = (InterfaceC8937i) c8938j.f37228f.get();
        if (interfaceC8937i != null) {
            ((C5366a) interfaceC8937i).invalidateSelf();
        }
    }
}

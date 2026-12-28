package p090db;

import android.view.View;
import p012ab.InterfaceC0188a;
import p495v3.AbstractC10659a;
import p578y9.AbstractC12433hb;

/* JADX INFO: renamed from: db.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3987b implements InterfaceC0188a {

    /* JADX INFO: renamed from: a */
    public static final C3987b f20750a = new C3987b();

    /* JADX INFO: renamed from: a */
    public final void m11434a(View view, int i11) {
        AbstractC10659a.m20000a(this, "performHaptic index=" + i11);
        view.performHapticFeedback(AbstractC12433hb.m21947a(i11));
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return "HapticFeedbackHelper";
    }
}

package p083d4;

import a10.C0009b;
import android.view.ScrollFeedbackProvider;
import android.view.ViewGroup;

/* JADX INFO: renamed from: d4.o */
/* JADX INFO: loaded from: classes.dex */
public final class C3900o {

    /* JADX INFO: renamed from: a */
    public final C0009b f20467a;

    public C3900o(ViewGroup viewGroup) {
        this.f20467a = new C0009b(viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public final void m11327a(int i11, int i12, int i13, boolean z9) {
        ((ScrollFeedbackProvider) this.f20467a.f33b).onScrollLimit(i11, i12, i13, z9);
    }
}

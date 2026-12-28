package p111e4;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: renamed from: e4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C4175a extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    public final int f21271a;

    /* JADX INFO: renamed from: b */
    public final C4179e f21272b;

    /* JADX INFO: renamed from: c */
    public final int f21273c;

    public C4175a(int i11, C4179e c4179e, int i12) {
        this.f21271a = i11;
        this.f21272b = c4179e;
        this.f21273c = i12;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f21271a);
        this.f21272b.f21294a.performAction(this.f21273c, bundle);
    }
}

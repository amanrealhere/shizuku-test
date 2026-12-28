package p281l8;

import android.view.Choreographer;
import g10.C5020e;
import p210i4.ChoreographerFrameCallbackC5635i;

/* JADX INFO: renamed from: l8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6658a {

    /* JADX INFO: renamed from: a */
    public C5020e f29038a;

    /* JADX INFO: renamed from: b */
    public final Choreographer f29039b;

    /* JADX INFO: renamed from: c */
    public final ChoreographerFrameCallbackC5635i f29040c = new ChoreographerFrameCallbackC5635i(1, this);

    /* JADX INFO: renamed from: d */
    public boolean f29041d;

    /* JADX INFO: renamed from: e */
    public long f29042e;

    public C6658a(Choreographer choreographer) {
        this.f29039b = choreographer;
    }
}

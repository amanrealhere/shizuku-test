package androidx.core.widget;

import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.core.widget.l */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0325l extends Handler {

    /* JADX INFO: renamed from: a */
    public final WeakReference f1578a;

    public HandlerC0325l(NestedScrollView nestedScrollView) {
        this.f1578a = new WeakReference(nestedScrollView);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f1578a.get();
        if (nestedScrollView != null) {
            nestedScrollView.handleMessage(message);
        }
    }
}

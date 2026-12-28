package mh;

import android.view.View;
import com.samsung.android.app.smartcapture.aiassist.controller.livescroll.LiveScrollWindow;

/* JADX INFO: renamed from: mh.c */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC7270c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30761a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f30762b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7276i f30763c;

    public /* synthetic */ RunnableC7270c(View view, C7276i c7276i, int i11) {
        this.f30761a = i11;
        this.f30762b = view;
        this.f30763c = c7276i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f30761a;
        C7276i c7276i = this.f30763c;
        View view = this.f30762b;
        switch (i11) {
            case 0:
                int i12 = LiveScrollWindow.f11408V;
                view.postOnAnimation(new RunnableC7268a(c7276i, 1));
                break;
            default:
                int i13 = LiveScrollWindow.f11408V;
                view.postOnAnimation(new RunnableC7270c(view, c7276i, 0));
                break;
        }
    }
}

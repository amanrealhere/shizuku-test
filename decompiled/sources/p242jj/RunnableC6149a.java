package p242jj;

import android.view.View;

/* JADX INFO: renamed from: jj.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6149a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27446a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f27447b;

    public /* synthetic */ RunnableC6149a(View view, int i11) {
        this.f27446a = i11;
        this.f27447b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = this.f27446a;
        View view = this.f27447b;
        switch (i11) {
            case 0:
                view.setVisibility(4);
                break;
            default:
                view.setPressed(false);
                break;
        }
    }
}

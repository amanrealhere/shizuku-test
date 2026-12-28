package p122ej;

import android.view.ViewGroup;
import android.widget.TextView;

/* JADX INFO: renamed from: ej.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4269a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21521a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f21522b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ TextView f21523c;

    public /* synthetic */ RunnableC4269a(ViewGroup viewGroup, TextView textView) {
        this.f21522b = viewGroup;
        this.f21523c = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21521a) {
            case 0:
                TextView textView = this.f21523c;
                textView.animate().alpha(0.0f).setDuration(500L).withEndAction(new RunnableC4269a(this.f21522b, textView)).start();
                break;
            default:
                this.f21522b.removeView(this.f21523c);
                break;
        }
    }

    public /* synthetic */ RunnableC4269a(TextView textView, ViewGroup viewGroup) {
        this.f21523c = textView;
        this.f21522b = viewGroup;
    }
}

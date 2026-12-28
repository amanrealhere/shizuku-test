package lb;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: renamed from: lb.n */
/* JADX INFO: loaded from: classes.dex */
public final class C6681n extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29173a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ TextView f29174b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f29175c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ TextView f29176d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6682o f29177e;

    public C6681n(C6682o c6682o, int i11, TextView textView, int i12, TextView textView2) {
        this.f29177e = c6682o;
        this.f29173a = i11;
        this.f29174b = textView;
        this.f29175c = i12;
        this.f29176d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        AppCompatTextView appCompatTextView;
        int i11 = this.f29173a;
        C6682o c6682o = this.f29177e;
        c6682o.f29193n = i11;
        c6682o.f29191l = null;
        TextView textView = this.f29174b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f29175c == 1 && (appCompatTextView = c6682o.f29197r) != null) {
                appCompatTextView.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.f29176d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.f29176d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}

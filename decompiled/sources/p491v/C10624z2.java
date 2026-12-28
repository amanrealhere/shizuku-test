package p491v;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.SeslProgressBar;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: v.z2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10624z2 extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a */
    public final WeakReference f42431a;

    /* JADX INFO: renamed from: b */
    public final Handler f42432b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public final RunnableC10548k1 f42433c = new RunnableC10548k1(2, this);

    public C10624z2(SeslProgressBar seslProgressBar) {
        this.f42431a = new WeakReference(seslProgressBar);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        Handler handler = this.f42432b;
        RunnableC10548k1 runnableC10548k1 = this.f42433c;
        handler.removeCallbacks(runnableC10548k1);
        handler.post(runnableC10548k1);
    }
}

package p210i4;

import android.view.View;
import com.samsung.android.app.smartcapture.R;

/* JADX INFO: renamed from: i4.h */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC5634h implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25699a;

    public /* synthetic */ ViewOnAttachStateChangeListenerC5634h(int i11) {
        this.f25699a = i11;
    }

    /* JADX INFO: renamed from: a */
    private final void m13158a(View view) {
    }

    /* JADX INFO: renamed from: b */
    private final void m13159b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f25699a) {
            case 0:
                (view != null ? (AbstractC5638l) view.getTag(R.id.dataBinding) : null).f25713b.run();
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                view.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i11 = this.f25699a;
    }
}

package p081d2;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import p261kb.C6352l;
import p451t1.C9700a;

/* JADX INFO: renamed from: d2.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewTreeObserverOnTouchModeChangeListenerC3758j implements ViewTreeObserver.OnTouchModeChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20042a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ViewGroup f20043b;

    public /* synthetic */ ViewTreeObserverOnTouchModeChangeListenerC3758j(ViewGroup viewGroup, int i11) {
        this.f20042a = i11;
        this.f20043b = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z9) {
        int i11 = this.f20042a;
        ViewGroup viewGroup = this.f20043b;
        switch (i11) {
            case 0:
                ((C3790r) viewGroup).f20195a3.f40029a.setValue(new C9700a(z9 ? 1 : 2));
                break;
            default:
                C6352l c6352l = (C6352l) viewGroup;
                if (c6352l.f28021v2.f7194S2 == 2 && c6352l.isFocused()) {
                    c6352l.invalidate();
                    break;
                }
                break;
        }
    }
}

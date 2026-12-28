package androidx.core.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.core.widget.i */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC0319i implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1574a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1575b;

    public /* synthetic */ ViewOnLayoutChangeListenerC0319i(int i11, Object obj) {
        this.f1574a = i11;
        this.f1575b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        switch (this.f1574a) {
            case 0:
                NestedScrollView nestedScrollView = (NestedScrollView) this.f1575b;
                nestedScrollView.post(nestedScrollView.mCheckGoToTopAndAutoScrollCondition);
                return;
            default:
                throw null;
        }
    }
}

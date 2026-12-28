package p228j;

import android.view.View;
import p012ab.RunnableC0209u;
import p261kb.C6352l;

/* JADX INFO: renamed from: j.b */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC5928b implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26558a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f26559b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f26560c;

    public /* synthetic */ ViewOnLayoutChangeListenerC5928b(Object obj, View view, int i11) {
        this.f26558a = i11;
        this.f26560c = obj;
        this.f26559b = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        switch (this.f26558a) {
            case 0:
                view.post(new RunnableC0209u(15, this));
                break;
            default:
                View view2 = this.f26559b;
                if (view2.getVisibility() == 0) {
                    ((C6352l) this.f26560c).m14202g(view2);
                }
                break;
        }
    }
}

package p491v;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: renamed from: v.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C10583r1 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C10618y1 f42304a;

    public C10583r1(C10618y1 c10618y1) {
        this.f42304a = c10618y1;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
        C10553l1 c10553l1;
        if (i11 == -1 || (c10553l1 = this.f42304a.f42392c) == null) {
            return;
        }
        c10553l1.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}

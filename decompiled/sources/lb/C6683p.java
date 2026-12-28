package lb;

import android.view.View;
import android.widget.AdapterView;
import p491v.C10618y1;

/* JADX INFO: renamed from: lb.p */
/* JADX INFO: loaded from: classes.dex */
public final class C6683p implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6685r f29206a;

    public C6683p(C6685r c6685r) {
        this.f29206a = c6685r;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        Object item;
        C6685r c6685r = this.f29206a;
        C10618y1 c10618y1 = c6685r.f29214d;
        if (i11 < 0) {
            item = !c10618y1.f42406r2.isShowing() ? null : c10618y1.f42392c.getSelectedItem();
        } else {
            item = c6685r.getAdapter().getItem(i11);
        }
        c6685r.setText(c6685r.convertSelectionToString(item), false);
        AdapterView.OnItemClickListener onItemClickListener = c6685r.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i11 < 0) {
                view = !c10618y1.f42406r2.isShowing() ? null : c10618y1.f42392c.getSelectedView();
                i11 = !c10618y1.f42406r2.isShowing() ? -1 : c10618y1.f42392c.getSelectedItemPosition();
                j11 = !c10618y1.f42406r2.isShowing() ? Long.MIN_VALUE : c10618y1.f42392c.getSelectedItemId();
            }
            onItemClickListener.onItemClick(c10618y1.f42392c, view, i11, j11);
        }
        c10618y1.dismiss();
    }
}

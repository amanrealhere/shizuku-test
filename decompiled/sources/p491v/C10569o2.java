package p491v;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.samsung.android.app.smartcapture.R;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: v.o2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10569o2 extends ArrayAdapter {

    /* JADX INFO: renamed from: a */
    public int f42256a;

    /* JADX INFO: renamed from: b */
    public int f42257b;

    @Override // android.widget.ArrayAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i11, View view, ViewGroup parent) {
        AbstractC6405j.m14278f(parent, "parent");
        View dropDownView = super.getDropDownView(i11, view, parent);
        if (view == null) {
            this.f42256a = dropDownView.getPaddingTop();
            this.f42257b = dropDownView.getPaddingBottom();
        }
        int dimensionPixelSize = dropDownView.getResources().getDimensionPixelSize(R.dimen.sesl_popup_menu_first_last_item_vertical_edge_padding);
        int i12 = this.f42256a + dimensionPixelSize;
        int i13 = this.f42257b + dimensionPixelSize;
        int paddingLeft = dropDownView.getPaddingLeft();
        if (i11 != 0) {
            i12 = this.f42256a;
        }
        int paddingRight = dropDownView.getPaddingRight();
        if (i11 != getCount() - 1) {
            i13 = this.f42257b;
        }
        dropDownView.setPadding(paddingLeft, i12, paddingRight, i13);
        return dropDownView;
    }
}

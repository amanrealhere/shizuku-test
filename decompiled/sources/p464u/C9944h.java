package p464u;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: u.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9944h extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public final MenuC9947k f40723a;

    /* JADX INFO: renamed from: b */
    public int f40724b = -1;

    /* JADX INFO: renamed from: c */
    public int f40725c;

    /* JADX INFO: renamed from: d */
    public int f40726d;

    /* JADX INFO: renamed from: e */
    public boolean f40727e;

    /* JADX INFO: renamed from: f */
    public final boolean f40728f;

    /* JADX INFO: renamed from: g */
    public final LayoutInflater f40729g;

    /* JADX INFO: renamed from: h */
    public final int f40730h;

    public C9944h(MenuC9947k menuC9947k, LayoutInflater layoutInflater, boolean z9, int i11) {
        this.f40728f = z9;
        this.f40729g = layoutInflater;
        this.f40723a = menuC9947k;
        this.f40730h = i11;
        m19222a();
    }

    /* JADX INFO: renamed from: a */
    public final void m19222a() {
        MenuC9947k menuC9947k = this.f40723a;
        C9949m c9949m = menuC9947k.f40753v;
        if (c9949m != null) {
            menuC9947k.m19229i();
            ArrayList arrayList = menuC9947k.f40741j;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((C9949m) arrayList.get(i11)) == c9949m) {
                    this.f40724b = i11;
                    return;
                }
            }
        }
        this.f40724b = -1;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C9949m getItem(int i11) {
        ArrayList arrayListM19230l;
        boolean z9 = this.f40728f;
        MenuC9947k menuC9947k = this.f40723a;
        if (z9) {
            menuC9947k.m19229i();
            arrayListM19230l = menuC9947k.f40741j;
        } else {
            arrayListM19230l = menuC9947k.m19230l();
        }
        int i12 = this.f40724b;
        if (i12 >= 0 && i11 >= i12) {
            i11++;
        }
        return (C9949m) arrayListM19230l.get(i11);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM19230l;
        boolean z9 = this.f40728f;
        MenuC9947k menuC9947k = this.f40723a;
        if (z9) {
            menuC9947k.m19229i();
            arrayListM19230l = menuC9947k.f40741j;
        } else {
            arrayListM19230l = menuC9947k.m19230l();
        }
        return this.f40724b < 0 ? arrayListM19230l.size() : arrayListM19230l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f40729g.inflate(this.f40730h, viewGroup, false);
            this.f40725c = view.getPaddingTop();
            this.f40726d = view.getPaddingBottom();
        }
        int i12 = getItem(i11).f40764b;
        int i13 = i11 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f40723a.mo19214m() && i12 != (i13 >= 0 ? getItem(i13).f40764b : i12));
        InterfaceC9960x interfaceC9960x = (InterfaceC9960x) view;
        if (this.f40727e) {
            listMenuItemView.setForceShowIcon(true);
        }
        listMenuItemView.f909t2 = false;
        interfaceC9960x.mo623c(getItem(i11));
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.sesl_popup_menu_first_last_item_vertical_edge_padding);
        int i14 = this.f40725c + dimensionPixelSize;
        int i15 = this.f40726d + dimensionPixelSize;
        int paddingLeft = view.getPaddingLeft();
        if (i11 != 0) {
            i14 = this.f40725c;
        }
        int paddingRight = view.getPaddingRight();
        if (i11 != getCount() - 1) {
            i15 = this.f40726d;
        }
        view.setPadding(paddingLeft, i14, paddingRight, i15);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i11) {
        return getItem(i11).isEnabled();
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m19222a();
        super.notifyDataSetChanged();
    }
}

package p464u;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: u.f */
/* JADX INFO: loaded from: classes.dex */
public final class C9942f extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public int f40715a = -1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9943g f40716b;

    public C9942f(C9943g c9943g) {
        this.f40716b = c9943g;
        m19217a();
    }

    /* JADX INFO: renamed from: a */
    public final void m19217a() {
        MenuC9947k menuC9947k = this.f40716b.f40719c;
        C9949m c9949m = menuC9947k.f40753v;
        if (c9949m != null) {
            menuC9947k.m19229i();
            ArrayList arrayList = menuC9947k.f40741j;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((C9949m) arrayList.get(i11)) == c9949m) {
                    this.f40715a = i11;
                    return;
                }
            }
        }
        this.f40715a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C9949m getItem(int i11) {
        C9943g c9943g = this.f40716b;
        MenuC9947k menuC9947k = c9943g.f40719c;
        menuC9947k.m19229i();
        ArrayList arrayList = menuC9947k.f40741j;
        c9943g.getClass();
        int i12 = this.f40715a;
        if (i12 >= 0 && i11 >= i12) {
            i11++;
        }
        return (C9949m) arrayList.get(i11);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C9943g c9943g = this.f40716b;
        MenuC9947k menuC9947k = c9943g.f40719c;
        menuC9947k.m19229i();
        int size = menuC9947k.f40741j.size();
        c9943g.getClass();
        return this.f40715a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f40716b.f40718b.inflate(R.layout.sesl_list_menu_item_layout, viewGroup, false);
        }
        ((InterfaceC9960x) view).mo623c(getItem(i11));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m19217a();
        super.notifyDataSetChanged();
    }
}

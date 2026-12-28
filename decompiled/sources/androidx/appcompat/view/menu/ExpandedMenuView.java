package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p306m8.C7238b;
import p464u.C9949m;
import p464u.InterfaceC9946j;
import p464u.InterfaceC9961y;
import p464u.MenuC9947k;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC9946j, InterfaceC9961y, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public static final int[] f883b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a */
    public MenuC9947k f884a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // p464u.InterfaceC9961y
    /* JADX INFO: renamed from: a */
    public final void mo629a(MenuC9947k menuC9947k) {
        this.f884a = menuC9947k;
    }

    @Override // p464u.InterfaceC9946j
    /* JADX INFO: renamed from: b */
    public final boolean mo630b(C9949m c9949m) {
        return this.f884a.m19232q(c9949m, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        mo630b((C9949m) getAdapter().getItem(i11));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, f883b, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c7238bM15540C.m15566s(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c7238bM15540C.m15566s(1));
        }
        c7238bM15540C.m15545F();
    }
}

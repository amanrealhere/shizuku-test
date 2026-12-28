package androidx.recyclerview.widget;

import android.view.View;
import com.google.protobuf.EnumC1814f0;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0615s {

    /* JADX INFO: renamed from: a */
    public boolean f3060a;

    /* JADX INFO: renamed from: b */
    public int f3061b;

    /* JADX INFO: renamed from: c */
    public int f3062c;

    /* JADX INFO: renamed from: d */
    public int f3063d;

    /* JADX INFO: renamed from: e */
    public int f3064e;

    /* JADX INFO: renamed from: f */
    public int f3065f;

    /* JADX INFO: renamed from: g */
    public int f3066g;

    /* JADX INFO: renamed from: h */
    public int f3067h;

    /* JADX INFO: renamed from: i */
    public int f3068i;

    /* JADX INFO: renamed from: j */
    public int f3069j;

    /* JADX INFO: renamed from: k */
    public List f3070k;

    /* JADX INFO: renamed from: l */
    public boolean f3071l;

    /* JADX INFO: renamed from: a */
    public final void m2031a(View view) {
        int iM1866b;
        int size = this.f3070k.size();
        View view2 = null;
        int i11 = EnumC1814f0.EDITION_MAX_VALUE;
        for (int i12 = 0; i12 < size; i12++) {
            View view3 = ((RecyclerView.ViewHolder) this.f3070k.get(i12)).f2861a;
            C0591e0 c0591e0 = (C0591e0) view3.getLayoutParams();
            if (view3 != view && !c0591e0.f2946a.m1872h() && (iM1866b = (c0591e0.f2946a.m1866b() - this.f3063d) * this.f3064e) >= 0 && iM1866b < i11) {
                view2 = view3;
                if (iM1866b == 0) {
                    break;
                } else {
                    i11 = iM1866b;
                }
            }
        }
        if (view2 == null) {
            this.f3063d = -1;
        } else {
            this.f3063d = ((C0591e0) view2.getLayoutParams()).f2946a.m1866b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final View m2032b(C0597h0 c0597h0) {
        List list = this.f3070k;
        if (list == null) {
            View viewM1995d = c0597h0.m1995d(this.f3063d);
            this.f3063d += this.f3064e;
            return viewM1995d;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = ((RecyclerView.ViewHolder) this.f3070k.get(i11)).f2861a;
            C0591e0 c0591e0 = (C0591e0) view.getLayoutParams();
            if (!c0591e0.f2946a.m1872h() && this.f3063d == c0591e0.f2946a.m1866b()) {
                m2031a(view);
                return view;
            }
        }
        return null;
    }
}

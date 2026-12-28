package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C0591e0 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public RecyclerView.ViewHolder f2946a;

    /* JADX INFO: renamed from: b */
    public final Rect f2947b;

    /* JADX INFO: renamed from: c */
    public boolean f2948c;

    /* JADX INFO: renamed from: d */
    public boolean f2949d;

    public C0591e0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2947b = new Rect();
        this.f2948c = true;
        this.f2949d = false;
    }

    public C0591e0(int i11, int i12) {
        super(i11, i12);
        this.f2947b = new Rect();
        this.f2948c = true;
        this.f2949d = false;
    }

    public C0591e0(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f2947b = new Rect();
        this.f2948c = true;
        this.f2949d = false;
    }

    public C0591e0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f2947b = new Rect();
        this.f2948c = true;
        this.f2949d = false;
    }

    public C0591e0(C0591e0 c0591e0) {
        super((ViewGroup.LayoutParams) c0591e0);
        this.f2947b = new Rect();
        this.f2948c = true;
        this.f2949d = false;
    }
}

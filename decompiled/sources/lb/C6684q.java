package lb;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import p301m3.AbstractC7140c;

/* JADX INFO: renamed from: lb.q */
/* JADX INFO: loaded from: classes.dex */
public final class C6684q extends ArrayAdapter {

    /* JADX INFO: renamed from: a */
    public ColorStateList f29207a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f29208b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6685r f29209c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6684q(C6685r c6685r, Context context, int i11, String[] strArr) {
        super(context, i11, strArr);
        this.f29209c = c6685r;
        m14809a();
    }

    /* JADX INFO: renamed from: a */
    public final void m14809a() {
        ColorStateList colorStateList;
        C6685r c6685r = this.f29209c;
        ColorStateList colorStateList2 = c6685r.f29213Q;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f29208b = colorStateList;
        if (c6685r.f29212M != 0 && c6685r.f29213Q != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{AbstractC7140c.m15473g(c6685r.f29213Q.getColorForState(iArr3, 0), c6685r.f29212M), AbstractC7140c.m15473g(c6685r.f29213Q.getColorForState(iArr2, 0), c6685r.f29212M), c6685r.f29212M});
        }
        this.f29207a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i11, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            C6685r c6685r = this.f29209c;
            Drawable rippleDrawable = null;
            if (c6685r.getText().toString().contentEquals(textView.getText()) && c6685r.f29212M != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(c6685r.f29212M);
                if (this.f29208b != null) {
                    colorDrawable.setTintList(this.f29207a);
                    rippleDrawable = new RippleDrawable(this.f29208b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}

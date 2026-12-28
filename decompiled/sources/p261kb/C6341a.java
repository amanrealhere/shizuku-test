package p261kb;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import p117ea.AbstractC4220a;
import p457t9.C9781v;

/* JADX INFO: renamed from: kb.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6341a extends C9781v {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f27973b;

    public /* synthetic */ C6341a(int i11) {
        this.f27973b = i11;
    }

    @Override // p457t9.C9781v
    /* JADX INFO: renamed from: d */
    public final void mo14190d(TabLayout tabLayout, View view, View view2, float f11, Drawable drawable) {
        float fSin;
        float fCos;
        switch (this.f27973b) {
            case 0:
                RectF rectFM19015c = C9781v.m19015c(tabLayout, view);
                RectF rectFM19015c2 = C9781v.m19015c(tabLayout, view2);
                if (rectFM19015c.left < rectFM19015c2.left) {
                    double d11 = (((double) f11) * 3.141592653589793d) / 2.0d;
                    fSin = (float) (1.0d - Math.cos(d11));
                    fCos = (float) Math.sin(d11);
                } else {
                    double d12 = (((double) f11) * 3.141592653589793d) / 2.0d;
                    fSin = (float) Math.sin(d12);
                    fCos = (float) (1.0d - Math.cos(d12));
                }
                drawable.setBounds(AbstractC4220a.m11689c(fSin, (int) rectFM19015c.left, (int) rectFM19015c2.left), drawable.getBounds().top, AbstractC4220a.m11689c(fCos, (int) rectFM19015c.right, (int) rectFM19015c2.right), drawable.getBounds().bottom);
                break;
            default:
                if (f11 >= 0.5f) {
                    view = view2;
                }
                RectF rectFM19015c3 = C9781v.m19015c(tabLayout, view);
                float fM11688b = f11 < 0.5f ? AbstractC4220a.m11688b(1.0f, 0.0f, 0.0f, 0.5f, f11) : AbstractC4220a.m11688b(0.0f, 1.0f, 0.5f, 1.0f, f11);
                drawable.setBounds((int) rectFM19015c3.left, drawable.getBounds().top, (int) rectFM19015c3.right, drawable.getBounds().bottom);
                drawable.setAlpha((int) (fM11688b * 255.0f));
                break;
        }
    }
}

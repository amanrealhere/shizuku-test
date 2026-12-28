package p491v;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p022b.RunnableC0955b;
import p276l3.AbstractC6550b;
import p367p5.C8164u0;

/* JADX INFO: renamed from: v.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10567o0 extends AbstractC6550b {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f42243e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f42244f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ WeakReference f42245g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C10587s0 f42246h;

    public C10567o0(C10587s0 c10587s0, int i11, int i12, WeakReference weakReference) {
        this.f42246h = c10587s0;
        this.f42243e = i11;
        this.f42244f = i12;
        this.f42245g = weakReference;
    }

    @Override // p276l3.AbstractC6550b
    /* JADX INFO: renamed from: h */
    public final void mo12206h(int i11) {
    }

    @Override // p276l3.AbstractC6550b
    /* JADX INFO: renamed from: i */
    public final void mo12207i(Typeface typeface) {
        int i11 = this.f42243e;
        if (i11 != -1) {
            typeface = AbstractC10582r0.m19879a(typeface, i11, (this.f42244f & 2) != 0);
        }
        C10587s0 c10587s0 = this.f42246h;
        if (c10587s0.f42324n) {
            c10587s0.f42322l = typeface;
            TextView textView = (TextView) this.f42245g.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new RunnableC0955b(textView, typeface, c10587s0.f42320j));
                    return;
                }
                int i12 = c10587s0.f42320j;
                C8164u0 c8164u0 = AbstractC10577q0.f42268a;
                String fontVariationSettings = textView.getFontVariationSettings();
                if (!TextUtils.isEmpty(fontVariationSettings)) {
                    AbstractC10577q0.m19870c(textView, null);
                }
                textView.setTypeface(typeface, i12);
                if (TextUtils.isEmpty(fontVariationSettings)) {
                    return;
                }
                AbstractC10577q0.m19870c(textView, fontVariationSettings);
            }
        }
    }
}

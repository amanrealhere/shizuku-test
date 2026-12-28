package p491v;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import p179h.AbstractC5200a;
import p359ow.C8055d;
import p386q4.C8512g;
import p545x9.AbstractC11792l6;

/* JADX INFO: renamed from: v.x */
/* JADX INFO: loaded from: classes.dex */
public final class C10611x {

    /* JADX INFO: renamed from: a */
    public final TextView f42362a;

    /* JADX INFO: renamed from: b */
    public final C8055d f42363b;

    public C10611x(TextView textView) {
        this.f42362a = textView;
        C8055d c8055d = new C8055d();
        c8055d.f34114a = new C8512g(textView);
        this.f42363b = c8055d;
    }

    /* JADX INFO: renamed from: a */
    public final InputFilter[] m19909a(InputFilter[] inputFilterArr) {
        return ((AbstractC11792l6) this.f42363b.f34114a).mo17611a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m19910b(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = this.f42362a.getContext().obtainStyledAttributes(attributeSet, AbstractC5200a.f24265i, i11, 0);
        try {
            boolean z9 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m19912d(z9);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m19911c(boolean z9) {
        ((AbstractC11792l6) this.f42363b.f34114a).mo17613c(z9);
    }

    /* JADX INFO: renamed from: d */
    public final void m19912d(boolean z9) {
        ((AbstractC11792l6) this.f42363b.f34114a).mo17614d(z9);
    }
}

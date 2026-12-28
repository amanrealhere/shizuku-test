package p491v;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import java.util.WeakHashMap;
import p036bq.C1194e;
import p083d4.AbstractC3892l0;
import p083d4.AbstractC3898n0;
import p179h.AbstractC5200a;
import p306m8.C7238b;
import p522w9.AbstractC11227oc;

/* JADX INFO: renamed from: v.z */
/* JADX INFO: loaded from: classes.dex */
public final class C10621z {

    /* JADX INFO: renamed from: a */
    public final ImageView f42425a;

    /* JADX INFO: renamed from: b */
    public C1194e f42426b;

    /* JADX INFO: renamed from: c */
    public int f42427c = 0;

    public C10621z(ImageView imageView) {
        this.f42425a = imageView;
    }

    /* JADX INFO: renamed from: a */
    public final void m19924a() {
        C1194e c1194e;
        ImageView imageView = this.f42425a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = AbstractC10518e1.f42044a;
        }
        if (drawable == null || (c1194e = this.f42426b) == null) {
            return;
        }
        C10596u.m19904d(drawable, c1194e, imageView.getDrawableState());
    }

    /* JADX INFO: renamed from: b */
    public final void m19925b(AttributeSet attributeSet, int i11) {
        int resourceId;
        ImageView imageView = this.f42425a;
        Context context = imageView.getContext();
        int[] iArr = AbstractC5200a.f24262f;
        C7238b c7238bM15540C = C7238b.m15540C(context, attributeSet, iArr, i11);
        TypedArray typedArray = (TypedArray) c7238bM15540C.f30698c;
        Context context2 = imageView.getContext();
        TypedArray typedArray2 = (TypedArray) c7238bM15540C.f30698c;
        WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
        AbstractC3892l0.m11302b(imageView, context2, iArr, attributeSet, typedArray2, i11, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC11227oc.m20516a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = AbstractC10518e1.f42044a;
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(c7238bM15540C.m15565r(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AbstractC10518e1.m19806b(typedArray.getInt(3, -1), null));
            }
        } finally {
            c7238bM15540C.m15545F();
        }
    }
}

package p320nb;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p449t.C9606d;

/* JADX INFO: renamed from: nb.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7520a {

    /* JADX INFO: renamed from: a */
    public static final int[] f31410a = {R.attr.theme, com.samsung.android.app.smartcapture.R.attr.theme};

    /* JADX INFO: renamed from: b */
    public static final int[] f31411b = {com.samsung.android.app.smartcapture.R.attr.materialThemeOverlay};

    /* JADX INFO: renamed from: a */
    public static Context m16047a(Context context, AttributeSet attributeSet, int i11, int i12) {
        return m16048b(context, attributeSet, i11, i12, new int[0]);
    }

    /* JADX INFO: renamed from: b */
    public static Context m16048b(Context context, AttributeSet attributeSet, int i11, int i12, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f31411b, i11, i12);
        int[] iArr2 = {typedArrayObtainStyledAttributes.getResourceId(0, 0)};
        typedArrayObtainStyledAttributes.recycle();
        int i13 = iArr2[0];
        boolean z9 = (context instanceof C9606d) && ((C9606d) context).f39675a == i13;
        if (i13 == 0 || z9) {
            return context;
        }
        C9606d c9606d = new C9606d(context, i13);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
            for (int i14 = 0; i14 < iArr.length; i14++) {
                iArr3[i14] = typedArrayObtainStyledAttributes2.getResourceId(i14, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = iArr3[i15];
            if (i16 != 0) {
                c9606d.getTheme().applyStyle(i16, true);
            }
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f31410a);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            c9606d.getTheme().applyStyle(resourceId, true);
        }
        return c9606d;
    }
}

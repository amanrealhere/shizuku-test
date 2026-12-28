package p137f3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: renamed from: f3.p */
/* JADX INFO: loaded from: classes.dex */
public final class C4550p {

    /* JADX INFO: renamed from: a */
    public int f22401a;

    /* JADX INFO: renamed from: b */
    public int f22402b;

    /* JADX INFO: renamed from: c */
    public float f22403c;

    /* JADX INFO: renamed from: d */
    public float f22404d;

    /* JADX INFO: renamed from: a */
    public final void m11983a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4555u.f22431g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == 1) {
                this.f22403c = typedArrayObtainStyledAttributes.getFloat(index, this.f22403c);
            } else if (index == 0) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f22401a);
                this.f22401a = i12;
                this.f22401a = C4552r.f22419d[i12];
            } else if (index == 4) {
                this.f22402b = typedArrayObtainStyledAttributes.getInt(index, this.f22402b);
            } else if (index == 3) {
                this.f22404d = typedArrayObtainStyledAttributes.getFloat(index, this.f22404d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

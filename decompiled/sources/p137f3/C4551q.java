package p137f3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: f3.q */
/* JADX INFO: loaded from: classes.dex */
public final class C4551q {

    /* JADX INFO: renamed from: n */
    public static final SparseIntArray f22405n;

    /* JADX INFO: renamed from: a */
    public float f22406a;

    /* JADX INFO: renamed from: b */
    public float f22407b;

    /* JADX INFO: renamed from: c */
    public float f22408c;

    /* JADX INFO: renamed from: d */
    public float f22409d;

    /* JADX INFO: renamed from: e */
    public float f22410e;

    /* JADX INFO: renamed from: f */
    public float f22411f;

    /* JADX INFO: renamed from: g */
    public float f22412g;

    /* JADX INFO: renamed from: h */
    public int f22413h;

    /* JADX INFO: renamed from: i */
    public float f22414i;

    /* JADX INFO: renamed from: j */
    public float f22415j;

    /* JADX INFO: renamed from: k */
    public float f22416k;

    /* JADX INFO: renamed from: l */
    public boolean f22417l;

    /* JADX INFO: renamed from: m */
    public float f22418m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f22405n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    /* JADX INFO: renamed from: a */
    public final void m11984a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4555u.f22433i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            switch (f22405n.get(index)) {
                case 1:
                    this.f22406a = typedArrayObtainStyledAttributes.getFloat(index, this.f22406a);
                    break;
                case 2:
                    this.f22407b = typedArrayObtainStyledAttributes.getFloat(index, this.f22407b);
                    break;
                case 3:
                    this.f22408c = typedArrayObtainStyledAttributes.getFloat(index, this.f22408c);
                    break;
                case 4:
                    this.f22409d = typedArrayObtainStyledAttributes.getFloat(index, this.f22409d);
                    break;
                case 5:
                    this.f22410e = typedArrayObtainStyledAttributes.getFloat(index, this.f22410e);
                    break;
                case 6:
                    this.f22411f = typedArrayObtainStyledAttributes.getDimension(index, this.f22411f);
                    break;
                case 7:
                    this.f22412g = typedArrayObtainStyledAttributes.getDimension(index, this.f22412g);
                    break;
                case 8:
                    this.f22414i = typedArrayObtainStyledAttributes.getDimension(index, this.f22414i);
                    break;
                case 9:
                    this.f22415j = typedArrayObtainStyledAttributes.getDimension(index, this.f22415j);
                    break;
                case 10:
                    this.f22416k = typedArrayObtainStyledAttributes.getDimension(index, this.f22416k);
                    break;
                case 11:
                    this.f22417l = true;
                    this.f22418m = typedArrayObtainStyledAttributes.getDimension(index, this.f22418m);
                    break;
                case 12:
                    this.f22413h = C4552r.m11987g(typedArrayObtainStyledAttributes, index, this.f22413h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

package p137f3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import p026b3.AbstractC0989a;

/* JADX INFO: renamed from: f3.o */
/* JADX INFO: loaded from: classes.dex */
public final class C4549o {

    /* JADX INFO: renamed from: j */
    public static final SparseIntArray f22391j;

    /* JADX INFO: renamed from: a */
    public int f22392a;

    /* JADX INFO: renamed from: b */
    public int f22393b;

    /* JADX INFO: renamed from: c */
    public int f22394c;

    /* JADX INFO: renamed from: d */
    public float f22395d;

    /* JADX INFO: renamed from: e */
    public float f22396e;

    /* JADX INFO: renamed from: f */
    public float f22397f;

    /* JADX INFO: renamed from: g */
    public int f22398g;

    /* JADX INFO: renamed from: h */
    public String f22399h;

    /* JADX INFO: renamed from: i */
    public int f22400i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f22391j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    /* JADX INFO: renamed from: a */
    public final void m11982a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4555u.f22430f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            switch (f22391j.get(index)) {
                case 1:
                    this.f22396e = typedArrayObtainStyledAttributes.getFloat(index, this.f22396e);
                    break;
                case 2:
                    this.f22394c = typedArrayObtainStyledAttributes.getInt(index, this.f22394c);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        String str = AbstractC0989a.f4124a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f22392a = C4552r.m11987g(typedArrayObtainStyledAttributes, index, this.f22392a);
                    break;
                case 6:
                    this.f22393b = typedArrayObtainStyledAttributes.getInteger(index, this.f22393b);
                    break;
                case 7:
                    this.f22395d = typedArrayObtainStyledAttributes.getFloat(index, this.f22395d);
                    break;
                case 8:
                    this.f22398g = typedArrayObtainStyledAttributes.getInteger(index, this.f22398g);
                    break;
                case 9:
                    this.f22397f = typedArrayObtainStyledAttributes.getFloat(index, this.f22397f);
                    break;
                case 10:
                    int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i12 == 1) {
                        this.f22400i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i12 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f22399h = string;
                        if (string.indexOf("/") > 0) {
                            this.f22400i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.f22400i);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

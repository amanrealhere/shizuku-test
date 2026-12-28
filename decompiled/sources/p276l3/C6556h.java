package p276l3;

import java.util.ArrayList;

/* JADX INFO: renamed from: l3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C6556h {

    /* JADX INFO: renamed from: a */
    public final int[] f28698a;

    /* JADX INFO: renamed from: b */
    public final float[] f28699b;

    public C6556h(int[] iArr, float[] fArr) {
        this.f28698a = iArr;
        this.f28699b = fArr;
    }

    public C6556h(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f28698a = new int[size];
        this.f28699b = new float[size];
        for (int i11 = 0; i11 < size; i11++) {
            this.f28698a[i11] = ((Integer) arrayList.get(i11)).intValue();
            this.f28699b[i11] = ((Float) arrayList2.get(i11)).floatValue();
        }
    }

    public C6556h(int i11, int i12) {
        this.f28698a = new int[]{i11, i12};
        this.f28699b = new float[]{0.0f, 1.0f};
    }

    public C6556h(int i11, int i12, int i13) {
        this.f28698a = new int[]{i11, i12, i13};
        this.f28699b = new float[]{0.0f, 0.5f, 1.0f};
    }
}

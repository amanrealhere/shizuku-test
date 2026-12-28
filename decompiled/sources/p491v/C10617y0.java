package p491v;

import android.content.Context;
import android.graphics.RectF;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: v.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C10617y0 {

    /* JADX INFO: renamed from: a */
    public int f42373a = 0;

    /* JADX INFO: renamed from: b */
    public float f42374b = -1.0f;

    /* JADX INFO: renamed from: c */
    public float f42375c = -1.0f;

    /* JADX INFO: renamed from: d */
    public float f42376d = -1.0f;

    /* JADX INFO: renamed from: e */
    public int[] f42377e = new int[0];

    /* JADX INFO: renamed from: f */
    public boolean f42378f = false;

    /* JADX INFO: renamed from: g */
    public final TextView f42379g;

    /* JADX INFO: renamed from: h */
    public final Context f42380h;

    static {
        new RectF();
        new ConcurrentHashMap();
    }

    public C10617y0(TextView textView) {
        this.f42379g = textView;
        this.f42380h = textView.getContext();
        new C10607w0();
    }

    /* JADX INFO: renamed from: a */
    public static int[] m19913a(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i11 : iArr) {
                if (i11 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i11)) < 0) {
                    arrayList.add(Integer.valueOf(i11));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i12 = 0; i12 < size; i12++) {
                    iArr2[i12] = ((Integer) arrayList.get(i12)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m19914b() {
        return !(this.f42379g instanceof C10606w);
    }
}

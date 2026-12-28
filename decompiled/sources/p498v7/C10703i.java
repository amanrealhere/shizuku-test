package p498v7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import p009a8.C0174i;
import p087d8.C3963i;
import p188h8.AbstractC5359b;
import p188h8.AbstractC5364g;
import p600z.C12940g0;

/* JADX INFO: renamed from: v7.i */
/* JADX INFO: loaded from: classes.dex */
public final class C10703i {

    /* JADX INFO: renamed from: c */
    public HashMap f42699c;

    /* JADX INFO: renamed from: d */
    public HashMap f42700d;

    /* JADX INFO: renamed from: e */
    public float f42701e;

    /* JADX INFO: renamed from: f */
    public HashMap f42702f;

    /* JADX INFO: renamed from: g */
    public ArrayList f42703g;

    /* JADX INFO: renamed from: h */
    public C12940g0 f42704h;

    /* JADX INFO: renamed from: i */
    public LongSparseArray f42705i;

    /* JADX INFO: renamed from: j */
    public ArrayList f42706j;

    /* JADX INFO: renamed from: k */
    public Rect f42707k;

    /* JADX INFO: renamed from: l */
    public float f42708l;

    /* JADX INFO: renamed from: m */
    public float f42709m;

    /* JADX INFO: renamed from: n */
    public float f42710n;

    /* JADX INFO: renamed from: a */
    public final C10694d0 f42697a = new C10694d0();

    /* JADX INFO: renamed from: b */
    public final HashSet f42698b = new HashSet();

    /* JADX INFO: renamed from: o */
    public int f42711o = 0;

    /* JADX INFO: renamed from: a */
    public final void m20026a(String str) {
        AbstractC5359b.m12837b(str);
        this.f42698b.add(str);
    }

    /* JADX INFO: renamed from: b */
    public final float m20027b() {
        return (long) (((this.f42709m - this.f42708l) / this.f42710n) * 1000.0f);
    }

    /* JADX INFO: renamed from: c */
    public final Map m20028c() {
        float fM12856c = AbstractC5364g.m12856c();
        if (fM12856c != this.f42701e) {
            for (Map.Entry entry : this.f42700d.entrySet()) {
                HashMap map = this.f42700d;
                String str = (String) entry.getKey();
                C10719x c10719x = (C10719x) entry.getValue();
                float f11 = this.f42701e / fM12856c;
                int i11 = (int) (c10719x.f42789a * f11);
                int i12 = (int) (c10719x.f42790b * f11);
                C10719x c10719x2 = new C10719x(c10719x.f42791c, c10719x.f42792d, c10719x.f42793e, i11, i12);
                Bitmap bitmap = c10719x.f42794f;
                if (bitmap != null) {
                    c10719x2.f42794f = Bitmap.createScaledBitmap(bitmap, i11, i12, true);
                }
                map.put(str, c10719x2);
            }
        }
        this.f42701e = fM12856c;
        return this.f42700d;
    }

    /* JADX INFO: renamed from: d */
    public final C0174i m20029d(String str) {
        int size = this.f42703g.size();
        for (int i11 = 0; i11 < size; i11++) {
            C0174i c0174i = (C0174i) this.f42703g.get(i11);
            String str2 = c0174i.f501a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return c0174i;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f42706j.iterator();
        while (it.hasNext()) {
            sb2.append(((C3963i) it.next()).m11397a("\t"));
        }
        return sb2.toString();
    }
}

package p004a3;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Constructor;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import lc.AbstractC6727z;
import p046c6.C1569i;
import p046c6.C1571k;
import p083d4.AbstractC3880h0;
import p083d4.AbstractC3898n0;
import p185h5.C5317a;
import p256k2.C6283b;
import p268kt.AbstractC6436a;
import p367p5.C8131e;
import p367p5.C8147m;
import p368p6.C8177c;
import p483up.C10393d;
import p545x9.AbstractC11726g0;
import p594yr.C12873x;

/* JADX INFO: renamed from: a3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0079g implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f200a;

    public /* synthetic */ C0079g(int i11) {
        this.f200a = i11;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f200a) {
            case 0:
                return ((C0083k) obj).f214b - ((C0083k) obj2).f214b;
            case 1:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 2:
                return AbstractC11726g0.m21021b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 3:
                return AbstractC11726g0.m21021b((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 4:
                return AbstractC11726g0.m21021b(((C1569i) obj).f6416a, ((C1569i) obj2).f6416a);
            case 5:
                return AbstractC11726g0.m21021b(((C1571k) obj).f6428a, ((C1571k) obj2).f6428a);
            case 6:
                return AbstractC11726g0.m21021b(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case 7:
                return AbstractC11726g0.m21021b(AbstractC6436a.m14323d((Charset) obj), AbstractC6436a.m14323d((Charset) obj2));
            case 8:
                return AbstractC11726g0.m21021b((Float) ((Pair) obj2).f28132b, (Float) ((Pair) obj).f28132b);
            case 9:
                WeakHashMap weakHashMap = AbstractC3898n0.f20462a;
                float fM11275e = AbstractC3880h0.m11275e((View) obj);
                float fM11275e2 = AbstractC3880h0.m11275e((View) obj2);
                if (fM11275e > fM11275e2) {
                    return -1;
                }
                return fM11275e < fM11275e2 ? 1 : 0;
            case 10:
                return ((C5317a) obj2).m12789b() - ((C5317a) obj).m12789b();
            case 11:
                return AbstractC11726g0.m21021b((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
            case 12:
                return AbstractC11726g0.m21021b(Integer.valueOf(((Constructor) obj2).getParameterTypes().length), Integer.valueOf(((Constructor) obj).getParameterTypes().length));
            case 13:
                return AbstractC11726g0.m21021b(Float.valueOf(((PointF) obj).x), Float.valueOf(((PointF) obj2).x));
            case 14:
                return AbstractC11726g0.m21021b(Float.valueOf(((PointF) obj).y), Float.valueOf(((PointF) obj2).y));
            case 15:
                return AbstractC11726g0.m21021b(Float.valueOf(((PointF) obj).y), Float.valueOf(((PointF) obj2).y));
            case 16:
                return AbstractC11726g0.m21021b(Integer.valueOf(((C6283b) obj).f27770b), Integer.valueOf(((C6283b) obj2).f27770b));
            case 17:
                return ((AbstractC6727z) obj).mo14819b().compareTo(((AbstractC6727z) obj2).mo14819b());
            case 18:
                return ((C8131e) obj).f34393a - ((C8131e) obj2).f34393a;
            case 19:
                C8147m c8147m = (C8147m) obj;
                C8147m c8147m2 = (C8147m) obj2;
                RecyclerView recyclerView = c8147m.f34456d;
                if ((recyclerView == null) == (c8147m2.f34456d == null)) {
                    boolean z9 = c8147m.f34453a;
                    if (z9 == c8147m2.f34453a) {
                        int i11 = c8147m2.f34454b - c8147m.f34454b;
                        if (i11 != 0) {
                            return i11;
                        }
                        int i12 = c8147m.f34455c - c8147m2.f34455c;
                        if (i12 != 0) {
                            return i12;
                        }
                        return 0;
                    }
                    if (!z9) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 20:
                return ((C8177c) obj).f34549b - ((C8177c) obj2).f34549b;
            case 21:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 22:
                return AbstractC11726g0.m21021b(Integer.valueOf(((C10393d) obj).f41619a), Integer.valueOf(((C10393d) obj2).f41619a));
            case 23:
                return AbstractC11726g0.m21021b((Float) ((Pair) obj).f28131a, (Float) ((Pair) obj2).f28131a);
            case 24:
                return AbstractC11726g0.m21021b((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
            case 25:
                return Long.compare(((C12873x) obj).f47640b, ((C12873x) obj2).f47640b);
            default:
                return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
        }
    }
}

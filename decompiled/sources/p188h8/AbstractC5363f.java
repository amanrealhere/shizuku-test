package p188h8;

import android.graphics.Path;
import android.graphics.PointF;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import p009a8.C0166a;
import p009a8.C0171f;
import p048c8.C1593q;
import p543x7.InterfaceC11638k;

/* JADX INFO: renamed from: h8.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5363f {

    /* JADX INFO: renamed from: a */
    public static final PointF f24835a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m12848a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m12849b(float f11, float f12, float f13) {
        return Math.max(f12, Math.min(f13, f11));
    }

    /* JADX INFO: renamed from: c */
    public static int m12850c(float f11, float f12) {
        int i11 = (int) f11;
        int i12 = (int) f12;
        int i13 = i11 / i12;
        int i14 = i11 % i12;
        if (!((i11 ^ i12) >= 0) && i14 != 0) {
            i13--;
        }
        return i11 - (i12 * i13);
    }

    /* JADX INFO: renamed from: d */
    public static void m12851d(C1593q c1593q, Path path) {
        Path path2;
        path.reset();
        PointF pointF = c1593q.f6502b;
        ArrayList arrayList = c1593q.f6501a;
        path.moveTo(pointF.x, pointF.y);
        float f11 = pointF.x;
        float f12 = pointF.y;
        PointF pointF2 = f24835a;
        pointF2.set(f11, f12);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            C0166a c0166a = (C0166a) arrayList.get(i11);
            PointF pointF3 = c0166a.f471a;
            PointF pointF4 = c0166a.f472b;
            PointF pointF5 = c0166a.f473c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i11++;
            path = path2;
        }
        Path path3 = path;
        if (c1593q.f6503c) {
            path3.close();
        }
    }

    /* JADX INFO: renamed from: e */
    public static float m12852e(float f11, float f12, float f13) {
        return AbstractC2834b.m8484a(f12, f11, f13, f11);
    }

    /* JADX INFO: renamed from: f */
    public static void m12853f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2, InterfaceC11638k interfaceC11638k) {
        if (c0171f.m401a(i11, interfaceC11638k.getName())) {
            String name = interfaceC11638k.getName();
            C0171f c0171f3 = new C0171f(c0171f2);
            c0171f3.f497a.add(name);
            C0171f c0171f4 = new C0171f(c0171f3);
            c0171f4.f498b = interfaceC11638k;
            arrayList.add(c0171f4);
        }
    }
}

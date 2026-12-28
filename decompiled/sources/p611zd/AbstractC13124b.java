package p611zd;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import md.AbstractC7255j;
import md.C7253h;
import p004a3.C0079g;
import p088d9.C3973c;
import p390q9.C8553d;
import p525wd.InterfaceC11447g;
import p578y9.C12298a2;
import p578y9.EnumC12651te;

/* JADX INFO: renamed from: zd.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13124b {

    /* JADX INFO: renamed from: a */
    public static final C0079g f48326a = new C0079g(26);

    /* JADX INFO: renamed from: a */
    public static boolean m22600a(String str, AtomicReference atomicReference) {
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean z9 = C8553d.m17641a(C7253h.m15604c().m15607b(), str) > 0;
        atomicReference.set(Boolean.valueOf(z9));
        return z9;
    }

    /* JADX INFO: renamed from: b */
    public static Rect m22601b(List list) {
        Iterator it = list.iterator();
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    /* JADX INFO: renamed from: c */
    public static EnumC12651te m22602c(int i11) {
        switch (i11) {
            case 1:
                return EnumC12651te.LATIN;
            case 2:
                return EnumC12651te.LATIN_AND_CHINESE;
            case 3:
                return EnumC12651te.LATIN_AND_DEVANAGARI;
            case 4:
                return EnumC12651te.LATIN_AND_JAPANESE;
            case 5:
                return EnumC12651te.LATIN_AND_KOREAN;
            case 6:
                return EnumC12651te.CREDIT_CARD;
            case 7:
                return EnumC12651te.DOCUMENT;
            case 8:
                return EnumC12651te.PIXEL_AI;
            default:
                return EnumC12651te.TYPE_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C3973c[] m22603d(InterfaceC11447g interfaceC11447g) {
        if (interfaceC11447g.mo565g()) {
            return AbstractC7255j.f30721a;
        }
        switch (interfaceC11447g.mo562d()) {
            case 2:
                return new C3973c[]{AbstractC7255j.f30724d};
            case 3:
                return new C3973c[]{AbstractC7255j.f30726f};
            case 4:
                return new C3973c[]{AbstractC7255j.f30727g};
            case 5:
                return new C3973c[]{AbstractC7255j.f30728h};
            case 6:
            case 7:
            case 8:
                return new C3973c[]{AbstractC7255j.f30725e};
            default:
                return new C3973c[]{AbstractC7255j.f30723c};
        }
    }

    /* JADX INFO: renamed from: e */
    public static List m22604e(C12298a2 c12298a2) {
        Point[] pointArr = new Point[4];
        double dSin = Math.sin(Math.toRadians(c12298a2.f46604e));
        double dCos = Math.cos(Math.toRadians(c12298a2.f46604e));
        int i11 = c12298a2.f46600a;
        int i12 = c12298a2.f46601b;
        pointArr[0] = new Point(i11, i12);
        double d11 = c12298a2.f46602c;
        Point point = new Point((int) (((double) i11) + (d11 * dCos)), (int) ((d11 * dSin) + ((double) i12)));
        pointArr[1] = point;
        double d12 = point.x;
        int i13 = c12298a2.f46603d;
        pointArr[2] = new Point((int) (d12 - (((double) i13) * dSin)), (int) ((((double) i13) * dCos) + ((double) pointArr[1].y)));
        Point point2 = pointArr[0];
        int i14 = point2.x;
        Point point3 = pointArr[2];
        int i15 = point3.x;
        Point point4 = pointArr[1];
        pointArr[3] = new Point((i15 - point4.x) + i14, (point3.y - point4.y) + point2.y);
        return Arrays.asList(pointArr);
    }
}

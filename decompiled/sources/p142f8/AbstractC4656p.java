package p142f8;

import android.graphics.Color;
import android.graphics.PointF;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import p143f9.C4679l;
import p171g8.AbstractC5092b;
import p171g8.EnumC5091a;

/* JADX INFO: renamed from: f8.p */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4656p {

    /* JADX INFO: renamed from: a */
    public static final C4679l f22838a = C4679l.m12128I("x", "y");

    /* JADX INFO: renamed from: a */
    public static int m12100a(AbstractC5092b abstractC5092b) {
        abstractC5092b.mo12555a();
        int iMo12562s = (int) (abstractC5092b.mo12562s() * 255.0d);
        int iMo12562s2 = (int) (abstractC5092b.mo12562s() * 255.0d);
        int iMo12562s3 = (int) (abstractC5092b.mo12562s() * 255.0d);
        while (abstractC5092b.mo12560l()) {
            abstractC5092b.mo12553L();
        }
        abstractC5092b.mo12557e();
        return Color.argb(ScoverState.TYPE_NFC_SMART_COVER, iMo12562s, iMo12562s2, iMo12562s3);
    }

    /* JADX INFO: renamed from: b */
    public static PointF m12101b(AbstractC5092b abstractC5092b, float f11) {
        int i11 = AbstractC4655o.f22837a[abstractC5092b.mo12565y().ordinal()];
        if (i11 == 1) {
            float fMo12562s = (float) abstractC5092b.mo12562s();
            float fMo12562s2 = (float) abstractC5092b.mo12562s();
            while (abstractC5092b.mo12560l()) {
                abstractC5092b.mo12553L();
            }
            return new PointF(fMo12562s * f11, fMo12562s2 * f11);
        }
        if (i11 == 2) {
            abstractC5092b.mo12555a();
            float fMo12562s3 = (float) abstractC5092b.mo12562s();
            float fMo12562s4 = (float) abstractC5092b.mo12562s();
            while (abstractC5092b.mo12565y() != EnumC5091a.END_ARRAY) {
                abstractC5092b.mo12553L();
            }
            abstractC5092b.mo12557e();
            return new PointF(fMo12562s3 * f11, fMo12562s4 * f11);
        }
        if (i11 != 3) {
            throw new IllegalArgumentException("Unknown point starts with " + abstractC5092b.mo12565y());
        }
        abstractC5092b.mo12556d();
        float fM12103d = 0.0f;
        float fM12103d2 = 0.0f;
        while (abstractC5092b.mo12560l()) {
            int iMo12551F = abstractC5092b.mo12551F(f22838a);
            if (iMo12551F == 0) {
                fM12103d = m12103d(abstractC5092b);
            } else if (iMo12551F != 1) {
                abstractC5092b.mo12552J();
                abstractC5092b.mo12553L();
            } else {
                fM12103d2 = m12103d(abstractC5092b);
            }
        }
        abstractC5092b.mo12558h();
        return new PointF(fM12103d * f11, fM12103d2 * f11);
    }

    /* JADX INFO: renamed from: c */
    public static ArrayList m12102c(AbstractC5092b abstractC5092b, float f11) {
        ArrayList arrayList = new ArrayList();
        abstractC5092b.mo12555a();
        while (abstractC5092b.mo12565y() == EnumC5091a.BEGIN_ARRAY) {
            abstractC5092b.mo12555a();
            arrayList.add(m12101b(abstractC5092b, f11));
            abstractC5092b.mo12557e();
        }
        abstractC5092b.mo12557e();
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static float m12103d(AbstractC5092b abstractC5092b) {
        EnumC5091a enumC5091aMo12565y = abstractC5092b.mo12565y();
        int i11 = AbstractC4655o.f22837a[enumC5091aMo12565y.ordinal()];
        if (i11 == 1) {
            return (float) abstractC5092b.mo12562s();
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + enumC5091aMo12565y);
        }
        abstractC5092b.mo12555a();
        float fMo12562s = (float) abstractC5092b.mo12562s();
        while (abstractC5092b.mo12560l()) {
            abstractC5092b.mo12553L();
        }
        abstractC5092b.mo12557e();
        return fMo12562s;
    }
}

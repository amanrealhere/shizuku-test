package p009a8;

import android.graphics.PointF;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: a8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0168c {

    /* JADX INFO: renamed from: a */
    public String f474a;

    /* JADX INFO: renamed from: b */
    public String f475b;

    /* JADX INFO: renamed from: c */
    public float f476c;

    /* JADX INFO: renamed from: d */
    public EnumC0167b f477d;

    /* JADX INFO: renamed from: e */
    public int f478e;

    /* JADX INFO: renamed from: f */
    public float f479f;

    /* JADX INFO: renamed from: g */
    public float f480g;

    /* JADX INFO: renamed from: h */
    public int f481h;

    /* JADX INFO: renamed from: i */
    public int f482i;

    /* JADX INFO: renamed from: j */
    public float f483j;

    /* JADX INFO: renamed from: k */
    public boolean f484k;

    /* JADX INFO: renamed from: l */
    public PointF f485l;

    /* JADX INFO: renamed from: m */
    public PointF f486m;

    public final int hashCode() {
        int iOrdinal = ((this.f477d.ordinal() + (((int) (AbstractC6317a.m14159c(this.f474a.hashCode() * 31, 31, this.f475b) + this.f476c)) * 31)) * 31) + this.f478e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f479f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f481h;
    }
}

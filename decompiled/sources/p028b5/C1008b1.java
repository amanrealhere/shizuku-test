package p028b5;

import ac.AbstractC0220f;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import co.AbstractC1708a;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import p084d5.AbstractC3933g;

/* JADX INFO: renamed from: b5.b1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1008b1 {

    /* JADX INFO: renamed from: A */
    public HashMap f4214A;

    /* JADX INFO: renamed from: B */
    public HashSet f4215B;

    /* JADX INFO: renamed from: a */
    public int f4216a;

    /* JADX INFO: renamed from: b */
    public int f4217b;

    /* JADX INFO: renamed from: c */
    public int f4218c;

    /* JADX INFO: renamed from: d */
    public int f4219d;

    /* JADX INFO: renamed from: e */
    public int f4220e;

    /* JADX INFO: renamed from: f */
    public int f4221f;

    /* JADX INFO: renamed from: g */
    public int f4222g;

    /* JADX INFO: renamed from: h */
    public int f4223h;

    /* JADX INFO: renamed from: i */
    public int f4224i;

    /* JADX INFO: renamed from: j */
    public int f4225j;

    /* JADX INFO: renamed from: k */
    public boolean f4226k;

    /* JADX INFO: renamed from: l */
    public C0231q f4227l;

    /* JADX INFO: renamed from: m */
    public int f4228m;

    /* JADX INFO: renamed from: n */
    public C0231q f4229n;

    /* JADX INFO: renamed from: o */
    public int f4230o;

    /* JADX INFO: renamed from: p */
    public int f4231p;

    /* JADX INFO: renamed from: q */
    public int f4232q;

    /* JADX INFO: renamed from: r */
    public C0231q f4233r;

    /* JADX INFO: renamed from: s */
    public C1005a1 f4234s;

    /* JADX INFO: renamed from: t */
    public C0231q f4235t;

    /* JADX INFO: renamed from: u */
    public int f4236u;

    /* JADX INFO: renamed from: v */
    public int f4237v;

    /* JADX INFO: renamed from: w */
    public boolean f4238w;

    /* JADX INFO: renamed from: x */
    public boolean f4239x;

    /* JADX INFO: renamed from: y */
    public boolean f4240y;

    /* JADX INFO: renamed from: z */
    public boolean f4241z;

    /* JADX INFO: renamed from: a */
    public static C0231q m2576a(String[] strArr) {
        C0216b c0216b = AbstractC0220f.f671b;
        AbstractC1708a.m3538b(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int length = strArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            String str = strArr[i11];
            str.getClass();
            String strM11368c = AbstractC3933g.m11368c(str);
            strM11368c.getClass();
            int i13 = i12 + 1;
            int iM512d = C0218d.m512d(objArrCopyOf.length, i13);
            if (iM512d > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
            }
            objArrCopyOf[i12] = strM11368c;
            i11++;
            i12 = i13;
        }
        return AbstractC0220f.m520q(i12, objArrCopyOf);
    }
}

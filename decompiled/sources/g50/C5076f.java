package g50;

import ac.C0222h;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.InputStream;
import p143f9.C4679l;

/* JADX INFO: renamed from: g50.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5076f {

    /* JADX INFO: renamed from: A */
    public int f23842A;

    /* JADX INFO: renamed from: B */
    public int f23843B;

    /* JADX INFO: renamed from: C */
    public int f23844C;

    /* JADX INFO: renamed from: D */
    public int f23845D;

    /* JADX INFO: renamed from: E */
    public int f23846E;

    /* JADX INFO: renamed from: F */
    public int f23847F;

    /* JADX INFO: renamed from: G */
    public byte[] f23848G;

    /* JADX INFO: renamed from: H */
    public int f23849H;

    /* JADX INFO: renamed from: I */
    public int f23850I;

    /* JADX INFO: renamed from: J */
    public int f23851J;

    /* JADX INFO: renamed from: K */
    public int f23852K;

    /* JADX INFO: renamed from: L */
    public int f23853L;

    /* JADX INFO: renamed from: M */
    public int f23854M;

    /* JADX INFO: renamed from: N */
    public int f23855N;

    /* JADX INFO: renamed from: O */
    public int f23856O;

    /* JADX INFO: renamed from: T */
    public int f23861T;

    /* JADX INFO: renamed from: U */
    public int f23862U;

    /* JADX INFO: renamed from: V */
    public int f23863V;

    /* JADX INFO: renamed from: W */
    public int f23864W;

    /* JADX INFO: renamed from: X */
    public int f23865X;

    /* JADX INFO: renamed from: Y */
    public byte[] f23866Y;

    /* JADX INFO: renamed from: b */
    public int f23868b;

    /* JADX INFO: renamed from: d */
    public byte[] f23870d;

    /* JADX INFO: renamed from: g */
    public int f23873g;

    /* JADX INFO: renamed from: h */
    public boolean f23874h;

    /* JADX INFO: renamed from: i */
    public boolean f23875i;

    /* JADX INFO: renamed from: j */
    public boolean f23876j;

    /* JADX INFO: renamed from: k */
    public final C0222h f23877k;

    /* JADX INFO: renamed from: l */
    public final C0222h f23878l;

    /* JADX INFO: renamed from: m */
    public final C0222h f23879m;

    /* JADX INFO: renamed from: v */
    public int f23888v;

    /* JADX INFO: renamed from: w */
    public int f23889w;

    /* JADX INFO: renamed from: x */
    public int f23890x;

    /* JADX INFO: renamed from: y */
    public byte[] f23891y;

    /* JADX INFO: renamed from: z */
    public byte[] f23892z;

    /* JADX INFO: renamed from: a */
    public int f23867a = 0;

    /* JADX INFO: renamed from: c */
    public final C5071a f23869c = new C5071a();

    /* JADX INFO: renamed from: e */
    public final int[] f23871e = new int[3240];

    /* JADX INFO: renamed from: f */
    public final int[] f23872f = new int[3240];

    /* JADX INFO: renamed from: n */
    public final int[] f23880n = new int[3];

    /* JADX INFO: renamed from: o */
    public final int[] f23881o = new int[3];

    /* JADX INFO: renamed from: p */
    public final int[] f23882p = new int[6];

    /* JADX INFO: renamed from: q */
    public final int[] f23883q = {16, 15, 11, 4};

    /* JADX INFO: renamed from: r */
    public int f23884r = 0;

    /* JADX INFO: renamed from: s */
    public int f23885s = 0;

    /* JADX INFO: renamed from: t */
    public int f23886t = 0;

    /* JADX INFO: renamed from: u */
    public boolean f23887u = false;

    /* JADX INFO: renamed from: P */
    public int f23857P = 0;

    /* JADX INFO: renamed from: Q */
    public long f23858Q = 0;

    /* JADX INFO: renamed from: R */
    public final byte[] f23859R = new byte[0];

    /* JADX INFO: renamed from: S */
    public int f23860S = 0;

    public C5076f() {
        int i11 = 4;
        char c11 = 0;
        this.f23877k = new C0222h(c11, i11);
        this.f23878l = new C0222h(c11, i11);
        this.f23879m = new C0222h(c11, i11);
    }

    /* JADX INFO: renamed from: a */
    public static void m12544a(C5076f c5076f, InputStream inputStream) {
        int i11;
        int i12 = c5076f.f23867a;
        C5071a c5071a = c5076f.f23869c;
        if (i12 != 0) {
            throw new IllegalStateException("State MUST be uninitialized");
        }
        if (c5071a.f23813d != null) {
            throw new IllegalStateException("Bit reader already has associated input stream");
        }
        C4679l c4679l = c5071a.f23812c;
        byte[] bArr = c5071a.f23810a;
        int[] iArr = c5071a.f23811b;
        c4679l.f22897b = bArr;
        c4679l.f22898c = iArr;
        c5071a.f23813d = inputStream;
        c5071a.f23815f = 0L;
        c5071a.f23816g = 64;
        c5071a.f23817h = SpenSettingSelectionInfo.FIND_TYPE_FORMULA;
        c5071a.f23814e = false;
        C5071a.m12536e(c5071a);
        C5071a.m12532a(c5071a, false);
        C5071a.m12533b(c5071a);
        C5071a.m12533b(c5071a);
        if (C5071a.m12535d(c5071a, 1) == 0) {
            i11 = 16;
        } else {
            int iM12535d = C5071a.m12535d(c5071a, 3);
            i11 = 17;
            if (iM12535d != 0) {
                i11 = 17 + iM12535d;
            } else {
                int iM12535d2 = C5071a.m12535d(c5071a, 3);
                if (iM12535d2 != 0) {
                    i11 = iM12535d2 + 8;
                }
            }
        }
        if (i11 == 9) {
            throw new C5073c("Invalid 'windowBits' code");
        }
        int i13 = 1 << i11;
        c5076f.f23856O = i13;
        c5076f.f23855N = i13 - 16;
        c5076f.f23867a = 1;
    }
}

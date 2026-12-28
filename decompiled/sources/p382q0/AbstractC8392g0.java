package p382q0;

import androidx.compose.material3.ColorScheme;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import p299m1.C7064p;
import p437s0.AbstractC9363b;
import p437s0.EnumC9364c;
import p450t0.C9620a2;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.g0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8392g0 {

    /* JADX INFO: renamed from: a */
    public static final C9620a2 f35582a = new C9620a2(C8384e0.f35532c);

    /* JADX INFO: renamed from: b */
    public static final C9620a2 f35583b = new C9620a2(C8384e0.f35533d);

    /* JADX INFO: renamed from: a */
    public static final long m17494a(ColorScheme colorScheme, long j11) {
        long j12 = colorScheme.f1355a;
        long j13 = colorScheme.f1371q;
        if (C7064p.m15307c(j11, j12)) {
            return colorScheme.f1356b;
        }
        if (C7064p.m15307c(j11, colorScheme.f1360f)) {
            return colorScheme.f1361g;
        }
        if (C7064p.m15307c(j11, colorScheme.f1364j)) {
            return colorScheme.f1365k;
        }
        if (C7064p.m15307c(j11, colorScheme.f1368n)) {
            return colorScheme.f1369o;
        }
        if (C7064p.m15307c(j11, colorScheme.f1377w)) {
            return colorScheme.f1378x;
        }
        if (C7064p.m15307c(j11, colorScheme.f1357c)) {
            return colorScheme.f1358d;
        }
        if (C7064p.m15307c(j11, colorScheme.f1362h)) {
            return colorScheme.f1363i;
        }
        if (C7064p.m15307c(j11, colorScheme.f1366l)) {
            return colorScheme.f1367m;
        }
        if (C7064p.m15307c(j11, colorScheme.f1379y)) {
            return colorScheme.f1380z;
        }
        if (C7064p.m15307c(j11, colorScheme.f1375u)) {
            return colorScheme.f1376v;
        }
        if (C7064p.m15307c(j11, colorScheme.f1370p)) {
            return j13;
        }
        if (C7064p.m15307c(j11, colorScheme.f1372r)) {
            return colorScheme.f1373s;
        }
        if (C7064p.m15307c(j11, colorScheme.f1340D) || C7064p.m15307c(j11, colorScheme.f1342F) || C7064p.m15307c(j11, colorScheme.f1343G) || C7064p.m15307c(j11, colorScheme.f1344H) || C7064p.m15307c(j11, colorScheme.f1345I) || C7064p.m15307c(j11, colorScheme.f1346J)) {
            return j13;
        }
        int i11 = C7064p.f30211h;
        return C7064p.f30210g;
    }

    /* JADX INFO: renamed from: b */
    public static final long m17495b(long j11, C9663o c9663o) {
        c9663o.m18843Q(-1680936624);
        long jM17494a = m17494a((ColorScheme) c9663o.m18866k(f35582a), j11);
        if (jM17494a == 16) {
            jM17494a = ((C7064p) c9663o.m18866k(AbstractC8416m0.f35693a)).f30212a;
        }
        c9663o.m18871p(false);
        return jM17494a;
    }

    /* JADX INFO: renamed from: c */
    public static final long m17496c(ColorScheme colorScheme, EnumC9364c enumC9364c) {
        switch (AbstractC8388f0.f35557a[enumC9364c.ordinal()]) {
            case 1:
                return colorScheme.f1368n;
            case 2:
                return colorScheme.f1377w;
            case 3:
                return colorScheme.f1379y;
            case 4:
                return colorScheme.f1376v;
            case 5:
                return colorScheme.f1359e;
            case 6:
                return colorScheme.f1375u;
            case 7:
                return colorScheme.f1369o;
            case 8:
                return colorScheme.f1378x;
            case 9:
                return colorScheme.f1380z;
            case 10:
                return colorScheme.f1356b;
            case 11:
                return colorScheme.f1358d;
            case 12:
                return colorScheme.f1361g;
            case 13:
                return colorScheme.f1363i;
            case 14:
                return colorScheme.f1371q;
            case 15:
                return colorScheme.f1373s;
            case 16:
                return colorScheme.f1374t;
            case 17:
                return colorScheme.f1365k;
            case 18:
                return colorScheme.f1367m;
            case 19:
                return colorScheme.f1337A;
            case 20:
                return colorScheme.f1338B;
            case 21:
                return colorScheme.f1355a;
            case 22:
                return colorScheme.f1357c;
            case 23:
                return colorScheme.f1339C;
            case 24:
                return colorScheme.f1360f;
            case 25:
                return colorScheme.f1362h;
            case 26:
                return colorScheme.f1370p;
            case 27:
                return colorScheme.f1372r;
            case 28:
                return colorScheme.f1340D;
            case 29:
                return colorScheme.f1342F;
            case 30:
                return colorScheme.f1343G;
            case 31:
                return colorScheme.f1344H;
            case 32:
                return colorScheme.f1345I;
            case 33:
                return colorScheme.f1346J;
            case 34:
                return colorScheme.f1341E;
            case 35:
                return colorScheme.f1364j;
            case EpisodeConstant.B_VERSION_CODE /* 36 */:
                return colorScheme.f1366l;
            default:
                int i11 = C7064p.f30211h;
                return C7064p.f30210g;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final long m17497d(EnumC9364c enumC9364c, C9663o c9663o) {
        return m17496c((ColorScheme) c9663o.m18866k(f35582a), enumC9364c);
    }

    /* JADX INFO: renamed from: e */
    public static ColorScheme m17498e(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j41, long j42, long j43, long j44, long j45, int i11, int i12) {
        long j46 = (i11 & 1) != 0 ? AbstractC9363b.f38439t : j11;
        return new ColorScheme(j46, (i11 & 2) != 0 ? AbstractC9363b.f38429j : j12, (i11 & 4) != 0 ? AbstractC9363b.f38440u : j13, (i11 & 8) != 0 ? AbstractC9363b.f38430k : j14, (i11 & 16) != 0 ? AbstractC9363b.f38424e : j15, (i11 & 32) != 0 ? AbstractC9363b.f38442w : j16, (i11 & 64) != 0 ? AbstractC9363b.f38431l : j17, (i11 & 128) != 0 ? AbstractC9363b.f38443x : j18, (i11 & 256) != 0 ? AbstractC9363b.f38432m : j19, (i11 & 512) != 0 ? AbstractC9363b.f38418H : j21, (i11 & SpenSettingSelectionInfo.FIND_TYPE_FORMULA) != 0 ? AbstractC9363b.f38435p : j22, (i11 & SpenSettingSelectionInfo.FIND_TYPE_TABLE) != 0 ? AbstractC9363b.f38419I : j23, (i11 & SpenSettingSelectionInfo.FIND_TYPE_WEB) != 0 ? AbstractC9363b.f38436q : j24, (i11 & SpenSettingSelectionInfo.FIND_TYPE_PAINTING) != 0 ? AbstractC9363b.f38420a : j25, (i11 & 16384) != 0 ? AbstractC9363b.f38426g : j26, (32768 & i11) != 0 ? AbstractC9363b.f38444y : j27, (65536 & i11) != 0 ? AbstractC9363b.f38433n : j28, (131072 & i11) != 0 ? AbstractC9363b.f38417G : j29, (262144 & i11) != 0 ? AbstractC9363b.f38434o : j31, (524288 & i11) != 0 ? j46 : j32, (1048576 & i11) != 0 ? AbstractC9363b.f38425f : j33, (2097152 & i11) != 0 ? AbstractC9363b.f38423d : j34, AbstractC9363b.f38421b, AbstractC9363b.f38427h, AbstractC9363b.f38422c, AbstractC9363b.f38428i, (67108864 & i11) != 0 ? AbstractC9363b.f38437r : j35, (134217728 & i11) != 0 ? AbstractC9363b.f38438s : j36, (268435456 & i11) != 0 ? AbstractC9363b.f38441v : j37, (536870912 & i11) != 0 ? AbstractC9363b.f38445z : j38, (i12 & 8) != 0 ? AbstractC9363b.f38416F : j45, (1073741824 & i11) != 0 ? AbstractC9363b.f38411A : j39, (i11 & Integer.MIN_VALUE) != 0 ? AbstractC9363b.f38412B : j41, (i12 & 1) != 0 ? AbstractC9363b.f38413C : j42, (i12 & 2) != 0 ? AbstractC9363b.f38414D : j43, (i12 & 4) != 0 ? AbstractC9363b.f38415E : j44);
    }
}

package p171g8;

import androidx.datastore.preferences.protobuf.C0374l;
import androidx.fragment.app.C0436e0;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.Closeable;
import java.util.Arrays;
import p143f9.C4679l;

/* JADX INFO: renamed from: g8.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5092b implements Closeable {

    /* JADX INFO: renamed from: e */
    public static final String[] f23936e = new String[128];

    /* JADX INFO: renamed from: a */
    public int f23937a;

    /* JADX INFO: renamed from: b */
    public int[] f23938b;

    /* JADX INFO: renamed from: c */
    public String[] f23939c;

    /* JADX INFO: renamed from: d */
    public int[] f23940d;

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f23936e[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f23936e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX INFO: renamed from: D */
    public final void m12550D(int i11) {
        int i12 = this.f23937a;
        int[] iArr = this.f23938b;
        if (i12 == iArr.length) {
            if (i12 == 256) {
                throw new C0436e0("Nesting too deep at " + m12559j(), 3);
            }
            this.f23938b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f23939c;
            this.f23939c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f23940d;
            this.f23940d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f23938b;
        int i13 = this.f23937a;
        this.f23937a = i13 + 1;
        iArr3[i13] = i11;
    }

    /* JADX INFO: renamed from: F */
    public abstract int mo12551F(C4679l c4679l);

    /* JADX INFO: renamed from: J */
    public abstract void mo12552J();

    /* JADX INFO: renamed from: L */
    public abstract void mo12553L();

    /* JADX INFO: renamed from: M */
    public final void m12554M(String str) throws C0374l {
        StringBuilder sbM8500q = AbstractC2834b.m8500q(str, " at path ");
        sbM8500q.append(m12559j());
        throw new C0374l(sbM8500q.toString());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo12555a();

    /* JADX INFO: renamed from: d */
    public abstract void mo12556d();

    /* JADX INFO: renamed from: e */
    public abstract void mo12557e();

    /* JADX INFO: renamed from: h */
    public abstract void mo12558h();

    /* JADX INFO: renamed from: j */
    public final String m12559j() {
        int i11 = this.f23937a;
        int[] iArr = this.f23938b;
        String[] strArr = this.f23939c;
        int[] iArr2 = this.f23940d;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = iArr[i12];
            if (i13 == 1 || i13 == 2) {
                sb2.append('[');
                sb2.append(iArr2[i12]);
                sb2.append(']');
            } else if (i13 == 3 || i13 == 4 || i13 == 5) {
                sb2.append('.');
                String str = strArr[i12];
                if (str != null) {
                    sb2.append(str);
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    public abstract boolean mo12560l();

    /* JADX INFO: renamed from: r */
    public abstract boolean mo12561r();

    /* JADX INFO: renamed from: s */
    public abstract double mo12562s();

    /* JADX INFO: renamed from: t */
    public abstract int mo12563t();

    /* JADX INFO: renamed from: x */
    public abstract String mo12564x();

    /* JADX INFO: renamed from: y */
    public abstract EnumC5091a mo12565y();
}

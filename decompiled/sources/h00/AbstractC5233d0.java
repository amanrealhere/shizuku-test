package h00;

import android.view.View;
import androidx.recyclerview.widget.AbstractC0589d0;
import c10.C1344e1;
import c10.C1388t0;
import p336o4.C7796c;
import p336o4.InterfaceC7800g;
import p367p5.C8165v;

/* JADX INFO: renamed from: h00.d0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5233d0 {

    /* JADX INFO: renamed from: b */
    public Object f24413b;

    /* JADX INFO: renamed from: a */
    public int f24412a = 0;

    /* JADX INFO: renamed from: c */
    public Object f24414c = new C7796c();

    public AbstractC5233d0(InterfaceC7800g interfaceC7800g) {
        this.f24413b = interfaceC7800g;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m12684a(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[(cArr.length + 1) * 2];
        for (int i11 = 0; i11 != cArr.length; i11++) {
            int i12 = i11 * 2;
            char c11 = cArr[i11];
            bArr[i12] = (byte) (c11 >>> '\b');
            bArr[i12 + 1] = (byte) c11;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m12685b(char[] cArr) {
        if (cArr == null) {
            return new byte[0];
        }
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 != length; i11++) {
            bArr[i11] = (byte) cArr[i11];
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC5233d0 m12686c(AbstractC0589d0 abstractC0589d0, int i11) {
        if (i11 == 0) {
            return new C8165v(abstractC0589d0, 0);
        }
        if (i11 == 1) {
            return new C8165v(abstractC0589d0, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: d */
    public abstract C1388t0 mo12687d(int i11);

    /* JADX INFO: renamed from: e */
    public abstract C1388t0 mo12688e(int i11);

    /* JADX INFO: renamed from: f */
    public abstract C1344e1 mo12689f(int i11, int i12);

    /* JADX INFO: renamed from: g */
    public abstract int mo12690g(View view);

    /* JADX INFO: renamed from: h */
    public abstract int mo12691h(View view);

    /* JADX INFO: renamed from: i */
    public abstract int mo12692i(View view);

    /* JADX INFO: renamed from: j */
    public abstract int mo12693j(View view);

    /* JADX INFO: renamed from: k */
    public abstract int mo12694k();

    /* JADX INFO: renamed from: l */
    public abstract int mo12695l();

    /* JADX INFO: renamed from: m */
    public abstract int mo12696m();

    /* JADX INFO: renamed from: n */
    public abstract int mo12697n();

    /* JADX INFO: renamed from: o */
    public abstract int mo12698o();

    /* JADX INFO: renamed from: p */
    public abstract int mo12699p();

    /* JADX INFO: renamed from: q */
    public abstract int mo12700q();

    /* JADX INFO: renamed from: r */
    public int m12701r() {
        if (Integer.MIN_VALUE == this.f24412a) {
            return 0;
        }
        return mo12700q() - this.f24412a;
    }

    /* JADX INFO: renamed from: s */
    public abstract int mo12702s(View view);

    /* JADX INFO: renamed from: t */
    public abstract int mo12703t(View view);

    /* JADX INFO: renamed from: u */
    public void m12704u(int i11, byte[] bArr, byte[] bArr2) {
        this.f24413b = bArr;
        this.f24414c = bArr2;
        this.f24412a = i11;
    }

    /* JADX INFO: renamed from: v */
    public abstract void mo12705v(int i11);
}

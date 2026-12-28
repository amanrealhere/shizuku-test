package p139f5;

import android.os.Bundle;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.PlaybackStateCompat;
import b10.InterfaceC0978a;
import c10.C1344e1;
import c10.C1388t0;
import h00.InterfaceC5227a0;
import h00.InterfaceC5238g;
import java.util.Collections;
import java.util.List;
import md.C7247b;
import o00.C7738l;
import p168g5.C5068o;
import y00.C12204c;

/* JADX INFO: renamed from: f5.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4581g0 implements InterfaceC5227a0 {

    /* JADX INFO: renamed from: H */
    public Object f22558H;

    /* JADX INFO: renamed from: a */
    public int f22559a;

    /* JADX INFO: renamed from: b */
    public final int f22560b;

    /* JADX INFO: renamed from: c */
    public final Object f22561c;

    /* JADX INFO: renamed from: d */
    public final Object f22562d;

    /* JADX INFO: renamed from: e */
    public final Object f22563e;

    /* JADX INFO: renamed from: f */
    public final Object f22564f;

    /* JADX INFO: renamed from: s */
    public Object f22565s;

    public C4581g0(C7738l c7738l, int i11, C7247b c7247b) {
        if (i11 % 8 != 0) {
            throw new IllegalArgumentException("MAC size must be multiple of 8");
        }
        this.f22563e = new C12204c(c7738l);
        this.f22564f = c7247b;
        this.f22560b = i11 / 8;
        this.f22561c = new byte[8];
        this.f22562d = new byte[8];
        this.f22559a = 0;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        C1388t0 c1388t0;
        C12204c c12204c = (C12204c) this.f22563e;
        reset();
        boolean z9 = interfaceC5238g instanceof C1388t0;
        if (!z9 && !(interfaceC5238g instanceof C1344e1)) {
            throw new IllegalArgumentException("params must be an instance of KeyParameter or ParametersWithIV");
        }
        byte[] bArr = (z9 ? (C1388t0) interfaceC5238g : (C1388t0) ((C1344e1) interfaceC5238g).f5516b).f5653a;
        if (bArr.length == 16) {
            c1388t0 = new C1388t0(0, 8, bArr);
            this.f22565s = new C1388t0(8, 8, bArr);
            this.f22558H = c1388t0;
        } else {
            if (bArr.length != 24) {
                throw new IllegalArgumentException("Key must be either 112 or 168 bit long");
            }
            c1388t0 = new C1388t0(0, 8, bArr);
            this.f22565s = new C1388t0(8, 8, bArr);
            this.f22558H = new C1388t0(16, 8, bArr);
        }
        if (interfaceC5238g instanceof C1344e1) {
            c12204c.mo11668a(true, new C1344e1(c1388t0, ((C1344e1) interfaceC5238g).f5515a));
        } else {
            c12204c.mo11668a(true, c1388t0);
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        return "ISO9797Alg3";
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f22562d;
        byte[] bArr3 = (byte[]) this.f22561c;
        C12204c c12204c = (C12204c) this.f22563e;
        int iMo11673p = c12204c.f46191e.mo11673p();
        InterfaceC0978a interfaceC0978a = (InterfaceC0978a) this.f22564f;
        if (interfaceC0978a == null) {
            while (true) {
                int i12 = this.f22559a;
                if (i12 >= iMo11673p) {
                    break;
                }
                bArr2[i12] = 0;
                this.f22559a = i12 + 1;
            }
        } else {
            if (this.f22559a == iMo11673p) {
                c12204c.mo11674q(bArr2, bArr3, 0, 0);
                this.f22559a = 0;
            }
            interfaceC0978a.mo2522l(this.f22559a, bArr2);
        }
        c12204c.mo11674q(bArr2, bArr3, 0, 0);
        C7738l c7738l = new C7738l();
        c7738l.mo11668a(false, (C1388t0) this.f22565s);
        c7738l.mo11674q(bArr3, bArr3, 0, 0);
        c7738l.mo11668a(true, (C1388t0) this.f22558H);
        c7738l.mo11674q(bArr3, bArr3, 0, 0);
        int i13 = this.f22560b;
        System.arraycopy(bArr3, 0, bArr, 0, i13);
        reset();
        return i13;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) {
        int i11 = this.f22559a;
        byte[] bArr = (byte[]) this.f22562d;
        if (i11 == bArr.length) {
            ((C12204c) this.f22563e).mo11674q(bArr, (byte[]) this.f22561c, 0, 0);
            this.f22559a = 0;
        }
        int i12 = this.f22559a;
        this.f22559a = i12 + 1;
        bArr[i12] = b9;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        byte[] bArr2 = (byte[]) this.f22561c;
        byte[] bArr3 = (byte[]) this.f22562d;
        C12204c c12204c = (C12204c) this.f22563e;
        if (i12 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int iMo11673p = c12204c.f46191e.mo11673p();
        int i13 = this.f22559a;
        int i14 = iMo11673p - i13;
        if (i12 > i14) {
            System.arraycopy(bArr, i11, bArr3, i13, i14);
            c12204c.mo11674q(bArr3, bArr2, 0, 0);
            this.f22559a = 0;
            i12 -= i14;
            i11 += i14;
            while (i12 > iMo11673p) {
                c12204c.mo11674q(bArr, bArr2, i11, 0);
                i12 -= iMo11673p;
                i11 += iMo11673p;
            }
        }
        System.arraycopy(bArr, i11, bArr3, this.f22559a, i12);
        this.f22559a += i12;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        return this.f22560b;
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        int i11 = 0;
        while (true) {
            byte[] bArr = (byte[]) this.f22562d;
            if (i11 >= bArr.length) {
                this.f22559a = 0;
                ((C12204c) this.f22563e).reset();
                return;
            } else {
                bArr[i11] = 0;
                i11++;
            }
        }
    }

    public C4581g0() {
        this.f22561c = null;
        this.f22562d = null;
        this.f22563e = null;
        this.f22564f = Collections.EMPTY_LIST;
        this.f22565s = null;
        this.f22559a = 0;
        this.f22560b = 0;
        this.f22558H = Bundle.EMPTY;
    }

    public C4581g0(C5068o c5068o, PlaybackStateCompat playbackStateCompat, MediaMetadataCompat mediaMetadataCompat, List list, CharSequence charSequence, int i11, int i12, Bundle bundle) {
        this.f22561c = c5068o;
        this.f22562d = playbackStateCompat;
        this.f22563e = mediaMetadataCompat;
        list.getClass();
        this.f22564f = list;
        this.f22565s = charSequence;
        this.f22559a = i11;
        this.f22560b = i12;
        this.f22558H = bundle == null ? Bundle.EMPTY : bundle;
    }

    public C4581g0(C4581g0 c4581g0) {
        this.f22561c = (C5068o) c4581g0.f22561c;
        this.f22562d = (PlaybackStateCompat) c4581g0.f22562d;
        this.f22563e = (MediaMetadataCompat) c4581g0.f22563e;
        this.f22564f = (List) c4581g0.f22564f;
        this.f22565s = (CharSequence) c4581g0.f22565s;
        this.f22559a = c4581g0.f22559a;
        this.f22560b = c4581g0.f22560b;
        this.f22558H = (Bundle) c4581g0.f22558H;
    }
}

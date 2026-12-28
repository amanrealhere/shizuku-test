package p005a4;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import aq.C0726b0;
import c10.AbstractC1333b;
import c10.C1330a;
import c10.C1344e1;
import c10.C1388t0;
import c10.C1395v1;
import c10.C1401x1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import h00.C5265x;
import h00.InterfaceC5227a0;
import h00.InterfaceC5230c;
import h00.InterfaceC5238g;
import h00.InterfaceC5243i0;
import h00.InterfaceC5257p0;
import i00.C5592g;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7328k;
import p012ab.C0191c;
import p012ab.InterfaceC0188a;
import p040c0.AbstractC1301s;
import p040c0.C1272d0;
import p040c0.InterfaceC1310w0;
import p040c0.InterfaceC1313y;
import p088d9.C3971a;
import p090db.C3986a;
import p111e4.InterfaceC4189o;
import p172g9.AbstractC5116s;
import p228j.C5930c;
import p228j.C5932d;
import p228j.C5934e;
import p228j.C5936f;
import p228j.C5940h;
import p228j.C5942i;
import p228j.DialogInterfaceC5952n;
import p410qz.C8783q;
import p463ty.AbstractC9903b;
import p463ty.C9904c;
import p464u.DialogInterfaceOnKeyListenerC9948l;
import p495v3.AbstractC10659a;
import p578y9.AbstractC12503la;
import p578y9.AbstractC12597qe;
import v30.AbstractC10665f;
import y00.C12214m;
import y00.C12220s;

/* JADX INFO: renamed from: a4.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0099k implements InterfaceC0188a, InterfaceC1310w0, InterfaceC5230c, InterfaceC4189o, InterfaceC5227a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f266a;

    /* JADX INFO: renamed from: b */
    public int f267b;

    /* JADX INFO: renamed from: c */
    public Object f268c;

    public /* synthetic */ C0099k(int i11, int i12, Object obj) {
        this.f266a = i12;
        this.f268c = obj;
        this.f267b = i11;
    }

    /* JADX INFO: renamed from: A */
    public void m305A(int i11) {
        if (this.f267b == i11) {
            return;
        }
        AbstractC10659a.m20000a(this, "callback onStateChanged=" + ((Object) C0191c.m463a(i11)));
        ((C3986a) this.f268c).mo459h(i11);
        this.f267b = i11;
    }

    /* JADX INFO: renamed from: B */
    public void m306B(String text) {
        AbstractC6405j.m14278f(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        m323t(this.f267b, length);
        text.getChars(0, text.length(), (char[]) this.f268c, this.f267b);
        this.f267b += length;
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: a */
    public void mo307a(InterfaceC5238g interfaceC5238g) {
        switch (this.f266a) {
            case 10:
                C12214m c12214m = (C12214m) this.f268c;
                if (interfaceC5238g instanceof C1330a) {
                    C1330a c1330a = (C1330a) interfaceC5238g;
                    this.f267b = c1330a.f5467d;
                    c12214m.mo21736a(true, c1330a);
                    return;
                } else {
                    if (!(interfaceC5238g instanceof C1344e1)) {
                        throw new IllegalArgumentException("GMAC requires ParametersWithIV or AEADParameters");
                    }
                    C1344e1 c1344e1 = (C1344e1) interfaceC5238g;
                    c12214m.mo21736a(true, new C1330a((C1388t0) c1344e1.f5516b, this.f267b, c1344e1.f5515a, null));
                    return;
                }
            default:
                if (!(interfaceC5238g instanceof C1344e1)) {
                    throw new IllegalArgumentException("KGMAC requires ParametersWithIV");
                }
                C1344e1 c1344e2 = (C1344e1) interfaceC5238g;
                byte[] bArr = c1344e2.f5515a;
                ((C12220s) this.f268c).mo21736a(true, new C1330a((C1388t0) c1344e2.f5516b, this.f267b, bArr, null));
                return;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: b */
    public String mo308b() {
        switch (this.f266a) {
            case 10:
                return ((C12214m) this.f268c).f46272a.mo11669b() + "-GMAC";
            default:
                return ((C12220s) this.f268c).f46343a.mo11669b() + "-KGMAC";
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: c */
    public int mo309c(int i11, byte[] bArr) {
        switch (this.f266a) {
            case 10:
                try {
                    return ((C12214m) this.f268c).mo21738c(0, bArr);
                } catch (C5265x e2) {
                    throw new IllegalStateException(e2.toString());
                }
            default:
                try {
                    return ((C12220s) this.f268c).mo21738c(0, bArr);
                } catch (C5265x e11) {
                    throw new IllegalStateException(e11.toString());
                }
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: d */
    public void mo310d(byte b9) throws IOException {
        int i11 = this.f266a;
        Object obj = this.f268c;
        switch (i11) {
            case 10:
                C12214m c12214m = (C12214m) obj;
                c12214m.m21756j();
                byte[] bArr = c12214m.f46292u;
                int i12 = c12214m.f46293v;
                bArr[i12] = b9;
                int i13 = i12 + 1;
                c12214m.f46293v = i13;
                if (i13 == 16) {
                    byte[] bArr2 = c12214m.f46286o;
                    AbstractC12597qe.m22131d(bArr2, bArr);
                    c12214m.f46273b.m18978F0(bArr2);
                    c12214m.f46293v = 0;
                    c12214m.f46294w += 16;
                }
                break;
            default:
                ((C12220s) obj).f46354l.write(b9);
                break;
        }
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: e */
    public void mo311e(int i11, int i12, byte[] bArr) {
        switch (this.f266a) {
            case 10:
                ((C12214m) this.f268c).mo21742h(i11, i12, bArr);
                break;
            default:
                ((C12220s) this.f268c).mo21742h(i11, i12, bArr);
                break;
        }
    }

    @Override // h00.InterfaceC5230c
    public int getFieldSize() {
        return this.f267b;
    }

    @Override // p458ta.InterfaceC9782a
    public String getLogTag() {
        return "FloatingPaneViewModel";
    }

    @Override // p111e4.InterfaceC4189o
    /* JADX INFO: renamed from: h */
    public boolean mo312h(View view) {
        ((BottomSheetBehavior) this.f268c).m3685D(this.f267b);
        return true;
    }

    @Override // h00.InterfaceC5230c
    /* JADX INFO: renamed from: i */
    public BigInteger mo313i(AbstractC1333b abstractC1333b) {
        byte[] bArr = new byte[this.f267b];
        ((InterfaceC5243i0) this.f268c).mo12715b(abstractC1333b, bArr, 0);
        return new BigInteger(1, bArr);
    }

    @Override // h00.InterfaceC5227a0
    /* JADX INFO: renamed from: k */
    public int mo314k() {
        switch (this.f266a) {
            case 10:
                break;
        }
        return this.f267b / 8;
    }

    /* JADX INFO: renamed from: l */
    public byte[] m315l(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.f267b) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length == 32) {
            return m320q(3, bArr, bArr2);
        }
        throw new IllegalArgumentException("wrong address length");
    }

    /* JADX INFO: renamed from: m */
    public void m316m(long j11) {
        if (m317n(j11)) {
            return;
        }
        int i11 = this.f267b;
        long[] jArr = (long[]) this.f268c;
        if (i11 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i11 + 1, jArr.length * 2));
            AbstractC6405j.m14277e(jArrCopyOf, "copyOf(this, newSize)");
            this.f268c = jArrCopyOf;
        }
        ((long[]) this.f268c)[i11] = j11;
        if (i11 >= this.f267b) {
            this.f267b = i11 + 1;
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m317n(long j11) {
        int i11 = this.f267b;
        for (int i12 = 0; i12 < i11; i12++) {
            if (((long[]) this.f268c)[i12] == j11) {
                return true;
            }
        }
        return false;
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: o */
    public AbstractC1301s mo318o(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return ((C0726b0) this.f268c).mo318o(j11, abstractC1301s, abstractC1301s2, abstractC1301s3);
    }

    @Override // p040c0.InterfaceC1310w0
    /* JADX INFO: renamed from: p */
    public int mo319p() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [h00.v, java.lang.Object] */
    /* JADX INFO: renamed from: q */
    public byte[] m320q(int i11, byte[] bArr, byte[] bArr2) {
        long j11 = i11;
        int i12 = this.f267b;
        byte[] bArrM22016h = AbstractC12503la.m22016h(i12, j11);
        ?? r5 = this.f268c;
        r5.mo11227e(0, bArrM22016h.length, bArrM22016h);
        r5.mo11227e(0, bArr.length, bArr);
        r5.mo11227e(0, bArr2.length, bArr2);
        byte[] bArr3 = new byte[i12];
        if (r5 instanceof InterfaceC5257p0) {
            ((InterfaceC5257p0) r5).mo12729h(0, i12, bArr3);
            return bArr3;
        }
        if (i12 >= r5.mo11228i()) {
            r5.mo11225c(0, bArr3);
            return bArr3;
        }
        byte[] bArr4 = new byte[r5.mo11228i()];
        r5.mo11225c(0, bArr4);
        System.arraycopy(bArr4, 0, bArr3, 0, i12);
        return bArr3;
    }

    @Override // h00.InterfaceC5230c
    /* JADX INFO: renamed from: r */
    public void mo321r(AbstractC1333b abstractC1333b) {
        C5592g c5592g;
        if (abstractC1333b instanceof C1395v1) {
            this.f267b = 32;
            c5592g = new C5592g(0);
        } else {
            if (!(abstractC1333b instanceof C1401x1)) {
                throw new IllegalArgumentException("key is neither X25519 nor X448");
            }
            this.f267b = 56;
            c5592g = new C5592g(1);
        }
        this.f268c = c5592g;
        ((InterfaceC5243i0) this.f268c).mo12714a(abstractC1333b);
    }

    @Override // h00.InterfaceC5227a0
    public void reset() {
        switch (this.f266a) {
            case 10:
                ((C12214m) this.f268c).m21762q(true);
                break;
            default:
                ((C12220s) this.f268c).m21778k();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.widget.ListAdapter] */
    /* JADX INFO: renamed from: s */
    public DialogInterfaceC5952n m322s() {
        ?? c5940h;
        C5936f c5936f = (C5936f) this.f268c;
        ContextThemeWrapper contextThemeWrapper = c5936f.f26594a;
        ContextThemeWrapper contextThemeWrapper2 = c5936f.f26594a;
        DialogInterfaceC5952n dialogInterfaceC5952n = new DialogInterfaceC5952n(contextThemeWrapper, this.f267b);
        View view = c5936f.f26598e;
        C5942i c5942i = dialogInterfaceC5952n.f26732a;
        if (view != null) {
            c5942i.f26707w = view;
        } else {
            CharSequence charSequence = c5936f.f26597d;
            if (charSequence != null) {
                c5942i.f26688d = charSequence;
                TextView textView = c5942i.f26705u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                c5942i.f26687c.setTitle(charSequence);
            }
            Drawable drawable = c5936f.f26596c;
            if (drawable != null) {
                c5942i.f26703s = drawable;
                ImageView imageView = c5942i.f26704t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c5942i.f26704t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = c5936f.f26599f;
        if (charSequence2 != null) {
            c5942i.f26689e = charSequence2;
            TextView textView2 = c5942i.f26706v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = c5936f.f26600g;
        if (charSequence3 != null) {
            c5942i.m13614d(-1, charSequence3, c5936f.f26601h);
        }
        CharSequence charSequence4 = c5936f.f26602i;
        if (charSequence4 != null) {
            c5942i.m13614d(-2, charSequence4, c5936f.f26603j);
        }
        if (c5936f.f26606m != null || c5936f.f26607n != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c5936f.f26595b.inflate(c5942i.f26675A, (ViewGroup) null);
            if (c5936f.f26611r) {
                c5940h = new C5930c(c5936f, contextThemeWrapper2, c5942i.f26676B, c5936f.f26606m, alertController$RecycleListView);
            } else {
                int i11 = c5936f.f26612s ? c5942i.f26677C : c5942i.f26678D;
                Object obj = c5936f.f26607n;
                c5940h = obj;
                if (obj == null) {
                    c5940h = new C5940h(contextThemeWrapper2, i11, R.id.text1, c5936f.f26606m);
                }
            }
            c5942i.f26708x = c5940h;
            c5942i.f26709y = c5936f.f26613t;
            if (c5936f.f26608o != null) {
                alertController$RecycleListView.setOnItemClickListener(new C5932d(c5936f, c5942i));
            } else if (c5936f.f26614u != null) {
                alertController$RecycleListView.setOnItemClickListener(new C5934e(c5936f, alertController$RecycleListView, c5942i));
            }
            if (c5936f.f26612s) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (c5936f.f26611r) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            c5942i.f26690f = alertController$RecycleListView;
        }
        View view2 = c5936f.f26609p;
        if (view2 != null) {
            c5942i.f26691g = view2;
            c5942i.f26692h = false;
        }
        dialogInterfaceC5952n.setCancelable(true);
        dialogInterfaceC5952n.setCanceledOnTouchOutside(true);
        dialogInterfaceC5952n.setOnCancelListener(c5936f.f26604k);
        dialogInterfaceC5952n.setOnDismissListener(null);
        DialogInterfaceOnKeyListenerC9948l dialogInterfaceOnKeyListenerC9948l = c5936f.f26605l;
        if (dialogInterfaceOnKeyListenerC9948l != null) {
            dialogInterfaceC5952n.setOnKeyListener(dialogInterfaceOnKeyListenerC9948l);
        }
        return dialogInterfaceC5952n;
    }

    /* JADX INFO: renamed from: t */
    public void m323t(int i11, int i12) {
        int i13 = i12 + i11;
        char[] cArr = (char[]) this.f268c;
        if (cArr.length <= i13) {
            int i14 = i11 * 2;
            if (i13 < i14) {
                i13 = i14;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i13);
            AbstractC6405j.m14277e(cArrCopyOf, "copyOf(...)");
            this.f268c = cArrCopyOf;
        }
    }

    public String toString() {
        switch (this.f266a) {
            case 8:
                return new String((char[]) this.f268c, 0, this.f267b);
            default:
                return super.toString();
        }
    }

    @Override // p040c0.InterfaceC1310w0
    /* JADX INFO: renamed from: u */
    public int mo324u() {
        return this.f267b;
    }

    @Override // p040c0.InterfaceC1312x0
    /* JADX INFO: renamed from: v */
    public AbstractC1301s mo325v(long j11, AbstractC1301s abstractC1301s, AbstractC1301s abstractC1301s2, AbstractC1301s abstractC1301s3) {
        return ((C0726b0) this.f268c).mo325v(j11, abstractC1301s, abstractC1301s2, abstractC1301s3);
    }

    /* JADX INFO: renamed from: w */
    public boolean m326w() {
        return this.f267b < ((ArrayList) this.f268c).size();
    }

    /* JADX INFO: renamed from: x */
    public void m327x() {
        C9904c c9904c = C9904c.f40575c;
        char[] array = (char[]) this.f268c;
        c9904c.getClass();
        AbstractC6405j.m14278f(array, "array");
        synchronized (c9904c) {
            int i11 = c9904c.f1666a;
            if (array.length + i11 < AbstractC9903b.f40574a) {
                c9904c.f1666a = i11 + array.length;
                ((C7328k) c9904c.f1667b).addLast(array);
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m328y(int i11) {
        int i12 = this.f267b;
        if (i11 < i12) {
            int i13 = i12 - 1;
            while (i11 < i13) {
                long[] jArr = (long[]) this.f268c;
                int i14 = i11 + 1;
                jArr[i11] = jArr[i14];
                i11 = i14;
            }
            this.f267b--;
        }
    }

    /* JADX INFO: renamed from: z */
    public void m329z(int i11, DialogInterface.OnClickListener onClickListener) {
        C5936f c5936f = (C5936f) this.f268c;
        c5936f.f26600g = c5936f.f26594a.getText(i11);
        c5936f.f26601h = onClickListener;
    }

    public C0099k(int i11, C8783q c8783q) {
        this.f266a = 9;
        if (c8783q == null) {
            throw new NullPointerException("digest == null");
        }
        this.f268c = AbstractC10665f.m20011a(c8783q);
        this.f267b = i11;
    }

    public /* synthetic */ C0099k(int i11, boolean z9) {
        this.f266a = i11;
    }

    public C0099k(C12214m c12214m) {
        this.f266a = 10;
        this.f268c = c12214m;
        this.f267b = 128;
    }

    public C0099k(C3971a c3971a, int i11) {
        this.f266a = 3;
        AbstractC5116s.m12595e(c3971a);
        this.f268c = c3971a;
        this.f267b = i11;
    }

    public C0099k(C3986a c3986a) {
        this.f266a = 1;
        this.f268c = c3986a;
        this.f267b = 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0099k(Context context) {
        this(context, DialogInterfaceC5952n.m13640d(context, 0));
        this.f266a = 5;
    }

    public C0099k(Context context, int i11) {
        this.f266a = 5;
        this.f268c = new C5936f(new ContextThemeWrapper(context, DialogInterfaceC5952n.m13640d(context, i11)));
        this.f267b = i11;
    }

    public C0099k(int i11) {
        this.f266a = i11;
        switch (i11) {
            case 4:
                this.f267b = 0;
                break;
            default:
                this.f267b = 1;
                this.f268c = Collections.singletonList(null);
                break;
        }
    }

    public C0099k(int i11, ArrayList arrayList) {
        this.f266a = i11;
        switch (i11) {
            case 14:
                this.f268c = arrayList;
                break;
            default:
                this.f267b = 0;
                this.f268c = arrayList;
                break;
        }
    }

    public C0099k(int i11, InterfaceC1313y interfaceC1313y) {
        this.f266a = 2;
        this.f267b = i11;
        this.f268c = new C0726b0(new C1272d0(i11, interfaceC1313y));
    }
}

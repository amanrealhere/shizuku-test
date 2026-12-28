package t00;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.fragment.app.C0436e0;
import b50.AbstractC1064d;
import bw.C1219i;
import c10.C1332a1;
import c10.C1335b1;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.security.keystore.AttestationUtils;
import com.samsung.android.settings.search.provider.SearchIndexablesContract;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3294c;
import com.sec.spac.core.domain.model.PublicMetadata;
import g10.C5031p;
import io.grpc.okhttp.internal.C5699e;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import l00.C6489h0;
import mo.InterfaceC7289a;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mw.C7379g;
import mx.AbstractC7399g;
import mx.C7393a;
import mx.C7397e;
import mx.C7398f;
import mx.C7401i;
import mx.C7412t;
import mx.InterfaceC7394b;
import mx.InterfaceC7395c;
import p115e8.C4206c;
import p124en.EnumC4277d;
import p143f9.C4678k;
import p179h.AbstractC5200a;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC6979c;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.C6989g0;
import p295lx.C6999l0;
import p295lx.C7000m;
import p295lx.InterfaceC7001m0;
import p319n8.C7514b;
import p329nx.C7694l;
import p329nx.EnumC7693k;
import p336o4.C7801h;
import p358ov.AbstractC8039i;
import p359ow.C8055d;
import p359ow.C8056e;
import p360ox.C8059a;
import p360ox.EnumC8060b;
import p360ox.EnumC8069k;
import p360ox.InterfaceC8061c;
import p360ox.InterfaceC8062d;
import p360ox.InterfaceC8063e;
import p360ox.InterfaceC8064f;
import p360ox.InterfaceC8065g;
import p360ox.InterfaceC8066h;
import p386q4.C8507b;
import p386q4.C8510e;
import p386q4.C8513h;
import p386q4.C8514i;
import p389q8.C8541b;
import p403qr.C8642l;
import p432rv.InterfaceC9224s0;
import p464u.InterfaceC9958v;
import p464u.MenuC9947k;
import p464u.SubMenuC9939c0;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p474u9.AbstractC10237q7;
import p474u9.AbstractC10299x;
import p474u9.C10108e8;
import p474u9.C10120f9;
import p474u9.C10205n6;
import p476uc.C10368c;
import p485ur.C10400a;
import p491v.C10551l;
import p499v8.C10725d;
import p504vm.C10762a;
import p517w1.C10908m;
import p517w1.C10911p;
import p521w8.C10940b;
import p521w8.C10944f;
import p521w8.C10945g;
import p521w8.InterfaceC10941c;
import p521w8.InterfaceC10943e;
import p522w9.AbstractC11358vd;
import p528wm.AbstractC11459a;
import p544x8.InterfaceC11651b;
import p545x9.AbstractC11949y7;
import p545x9.C11844pa;
import p578y9.AbstractC12344cc;
import p580yb.AbstractC12787o;
import p580yb.AbstractC12798z;
import p580yb.C12761a;
import p596yw.C12893a;
import p596yw.InterfaceC12894b;
import q00.AbstractC8471a;
import q00.C8473c;
import r50.C8886s;
import sr.C9497o;
import w00.C10894a;

/* JADX INFO: renamed from: t00.a */
/* JADX INFO: loaded from: classes2.dex */
public class C9699a implements InterfaceC7289a, InterfaceC9958v, InterfaceC11651b, InterfaceC10943e, InterfaceC7394b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40025a;

    /* JADX INFO: renamed from: b */
    public Object f40026b;

    /* JADX INFO: renamed from: c */
    public Object f40027c;

    public /* synthetic */ C9699a(char c11, int i11) {
        this.f40025a = i11;
    }

    /* JADX INFO: renamed from: t0 */
    public static String m18972t0(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM);
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrDigest = messageDigest.digest(AbstractC8471a.m17564y(charset, "UTF_8", str, charset, "getBytes(...)"));
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b9 : bArrDigest) {
            sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1)));
        }
        return sb2.toString();
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: A */
    public boolean mo16A(MenuC9947k menuC9947k) {
        C10551l c10551l = (C10551l) this.f40027c;
        if (menuC9947k == c10551l.f42126c) {
            return false;
        }
        ((SubMenuC9939c0) menuC9947k).f40713A.getClass();
        c10551l.getClass();
        c10551l.f42137o2 = true;
        C10551l.m19824n((View) this.f40026b, true);
        InterfaceC9958v interfaceC9958v = c10551l.f42128e;
        if (interfaceC9958v != null) {
            return interfaceC9958v.mo16A(menuC9947k);
        }
        return false;
    }

    /* JADX INFO: renamed from: A0 */
    public KeyListener m18973A0(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((C8473c) ((C4206c) this.f40027c).f21320b).getClass();
        if (keyListener instanceof C8510e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C8510e(keyListener);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: B */
    public InterfaceC8061c mo15809B(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15913e(this, m18981I0(interfaceC8063e));
    }

    /* JADX INFO: renamed from: B0 */
    public void m18974B0(String str, String str2) {
        ArrayList arrayList = ((C5699e) this.f40027c).f25868a;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt <= 31 || cCharAt >= 127) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i12), str));
            }
        }
        if (str2 == null) {
            throw new IllegalArgumentException("value == null");
        }
        int length2 = str2.length();
        for (int i13 = 0; i13 < length2; i13++) {
            char cCharAt2 = str2.charAt(i13);
            if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i13), str2));
            }
        }
        while (i11 < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i11))) {
                arrayList.remove(i11);
                arrayList.remove(i11);
                i11 -= 2;
            }
            i11 += 2;
        }
        arrayList.add(str);
        arrayList.add(str2.trim());
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: C */
    public /* bridge */ boolean mo15810C(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15881C(interfaceC8066h);
    }

    /* JADX INFO: renamed from: C0 */
    public void m18975C0(byte[] bArr) {
        if (((long[][]) this.f40027c) == null) {
            this.f40027c = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 256, 2);
        } else {
            byte[] bArr2 = (byte[]) this.f40026b;
            int i11 = 0;
            for (int i12 = 0; i12 < 16; i12++) {
                i11 |= bArr2[i12] ^ bArr[i12];
            }
            if (((byte) AbstractC11949y7.m21343h(i11)) != 0) {
                return;
            }
        }
        byte[] bArr3 = new byte[16];
        this.f40026b = bArr3;
        for (int i13 = 0; i13 < 16; i13++) {
            bArr3[i13] = bArr[i13];
        }
        byte[] bArr4 = (byte[]) this.f40026b;
        long[] jArr = ((long[][]) this.f40027c)[1];
        int i14 = 0;
        for (int i15 = 0; i15 < 2; i15++) {
            jArr[i15] = AbstractC1064d.m2644e(i14, bArr4);
            i14 += 8;
        }
        long[] jArr2 = ((long[][]) this.f40027c)[1];
        long j11 = jArr2[0];
        long j12 = jArr2[1];
        long j13 = j12 << 57;
        jArr2[0] = (j13 >>> 7) ^ ((((j11 >>> 7) ^ j13) ^ (j13 >>> 1)) ^ (j13 >>> 2));
        jArr2[1] = (j11 << 57) | (j12 >>> 7);
        for (int i16 = 2; i16 < 256; i16 += 2) {
            long[][] jArr3 = (long[][]) this.f40027c;
            long[] jArr4 = jArr3[i16 >> 1];
            long[] jArr5 = jArr3[i16];
            long j14 = jArr4[0];
            long j15 = jArr4[1];
            long j16 = j14 >> 63;
            long j17 = ((j14 ^ ((-2233785415175766016L) & j16)) << 1) | (j15 >>> 63);
            jArr5[0] = j17;
            long j18 = (j15 << 1) | (-j16);
            jArr5[1] = j18;
            long[] jArr6 = jArr3[1];
            long[] jArr7 = jArr3[i16 + 1];
            jArr7[0] = j17 ^ jArr6[0];
            jArr7[1] = jArr6[1] ^ j18;
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: D */
    public /* bridge */ AbstractC6977b0 mo15811D(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15916h(interfaceC8062d);
    }

    /* JADX INFO: renamed from: D0 */
    public void m18976D0(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f40026b).getContext().obtainStyledAttributes(attributeSet, AbstractC5200a.f24265i, i11, 0);
        try {
            boolean z9 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m18983K0(z9);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: E */
    public boolean mo15812E(InterfaceC8062d receiver) {
        AbstractC6405j.m14278f(receiver, "$receiver");
        return receiver instanceof C7379g;
    }

    /* JADX INFO: renamed from: E0 */
    public void m18977E0() throws IOException {
        String str = (String) this.f40026b;
        if (((FileChannel) this.f40027c) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.f40027c = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th2) {
            FileChannel fileChannel = (FileChannel) this.f40027c;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.f40027c = null;
            throw new IllegalStateException(AbstractC2834b.m8493j("Unable to lock file: '", str, "'."), th2);
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: F */
    public boolean mo15813F(InterfaceC8066h c11, InterfaceC8066h c12) {
        AbstractC6405j.m14278f(c11, "c1");
        AbstractC6405j.m14278f(c12, "c2");
        if (!(c11 instanceof InterfaceC7001m0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(c12 instanceof InterfaceC7001m0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (AbstractC7399g.m15907b(c11, c12)) {
            return true;
        }
        InterfaceC7001m0 interfaceC7001m0 = (InterfaceC7001m0) c11;
        InterfaceC7001m0 interfaceC7001m1 = (InterfaceC7001m0) c12;
        Map map = (Map) this.f40026b;
        if (((InterfaceC7395c) this.f40027c).mo581a(interfaceC7001m0, interfaceC7001m1)) {
            return true;
        }
        if (map == null) {
            return false;
        }
        InterfaceC7001m0 interfaceC7001m2 = (InterfaceC7001m0) map.get(interfaceC7001m0);
        InterfaceC7001m0 interfaceC7001m3 = (InterfaceC7001m0) map.get(interfaceC7001m1);
        if (interfaceC7001m2 == null || !interfaceC7001m2.equals(interfaceC7001m1)) {
            return interfaceC7001m3 != null && interfaceC7001m3.equals(interfaceC7001m0);
        }
        return true;
    }

    /* JADX INFO: renamed from: F0 */
    public void m18978F0(byte[] bArr) {
        long[] jArr = ((long[][]) this.f40027c)[bArr[15] & 255];
        long j11 = jArr[0];
        long j12 = jArr[1];
        for (int i11 = 14; i11 >= 0; i11--) {
            long[] jArr2 = ((long[][]) this.f40027c)[bArr[i11] & 255];
            long j13 = j12 << 56;
            j12 = ((j12 >>> 8) | (j11 << 56)) ^ jArr2[1];
            j11 = (((((j11 >>> 8) ^ jArr2[0]) ^ j13) ^ (j13 >>> 1)) ^ (j13 >>> 2)) ^ (j13 >>> 7);
        }
        AbstractC1064d.m2629Q(j11, 0, bArr);
        AbstractC1064d.m2629Q(j12, 8, bArr);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: G */
    public /* bridge */ AbstractC7010r mo15814G(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15915g(interfaceC8062d);
    }

    /* JADX INFO: renamed from: G0 */
    public C6999l0 m18979G0() {
        return new C6999l0(true, true, this, C7397e.f31017a, C7398f.f31018a);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: H */
    public boolean mo15815H(AbstractC6978b1 abstractC6978b1) {
        AbstractC6405j.m14278f(abstractC6978b1, "<this>");
        return AbstractC7399g.m15887I(mo15823P(abstractC6978b1)) != AbstractC7399g.m15887I(mo15863p0(abstractC6978b1));
    }

    /* JADX INFO: renamed from: H0 */
    public C8507b m18980H0(InputConnection inputConnection, EditorInfo editorInfo) {
        C4206c c4206c = (C4206c) this.f40027c;
        if (inputConnection == null) {
            c4206c.getClass();
            inputConnection = null;
        } else {
            C8473c c8473c = (C8473c) c4206c.f21320b;
            c8473c.getClass();
            if (!(inputConnection instanceof C8507b)) {
                inputConnection = new C8507b((EditText) c8473c.f35952c, inputConnection, editorInfo);
            }
        }
        return (C8507b) inputConnection;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: I */
    public /* bridge */ InterfaceC9224s0 mo15816I(InterfaceC8066h interfaceC8066h, int i11) {
        return AbstractC7399g.m15926r(interfaceC8066h, i11);
    }

    /* JADX INFO: renamed from: I0 */
    public InterfaceC8064f m18981I0(InterfaceC8063e interfaceC8063e) {
        AbstractC6977b0 abstractC6977b0;
        C7000m c7000mM15914f = AbstractC7399g.m15914f(interfaceC8063e);
        return (c7000mM15914f == null || (abstractC6977b0 = c7000mM15914f.f30092b) == null) ? (InterfaceC8064f) interfaceC8063e : abstractC6977b0;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: J */
    public /* bridge */ boolean mo15817J(InterfaceC8063e interfaceC8063e, InterfaceC8063e interfaceC8063e2) {
        return AbstractC7399g.m15934z(interfaceC8063e, interfaceC8063e2);
    }

    /* JADX INFO: renamed from: J0 */
    public void mo18982J0(C12761a c12761a) {
        this.f40026b = c12761a;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: K */
    public boolean mo15818K(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        return (abstractC6977b0M15916h != null ? AbstractC7399g.m15913e(this, m18981I0(abstractC6977b0M15916h)) : null) != null;
    }

    /* JADX INFO: renamed from: K0 */
    public void m18983K0(boolean z9) {
        C8514i c8514i = (C8514i) ((C8473c) ((C4206c) this.f40027c).f21320b).f35951b;
        if (c8514i.f36089c != z9) {
            if (c8514i.f36088b != null) {
                C7801h c7801hM16533a = C7801h.m16533a();
                C8513h c8513h = c8514i.f36088b;
                c7801hM16533a.getClass();
                AbstractC10299x.m19558a(c8513h, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = c7801hM16533a.f32594a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    c7801hM16533a.f32595b.remove(c8513h);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th2) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th2;
                }
            }
            c8514i.f36089c = z9;
            if (z9) {
                C8514i.m17616a(c8514i.f36087a, C7801h.m16533a().m16535b());
            }
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: L */
    public InterfaceC7001m0 mo15819L(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        if (abstractC6977b0M15916h == null) {
            abstractC6977b0M15916h = mo15823P(interfaceC8062d);
        }
        return AbstractC7399g.m15904Z(abstractC6977b0M15916h);
    }

    /* JADX INFO: renamed from: L0 */
    public void m18984L0(Annotation annotation) {
        if (((HashMap) this.f40027c) == null) {
            this.f40027c = new HashMap();
        }
        ((HashMap) this.f40027c).put(annotation.annotationType(), annotation);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: M */
    public /* bridge */ AbstractC6977b0 mo15820M(InterfaceC8063e interfaceC8063e, EnumC8060b enumC8060b) {
        return AbstractC7399g.m15918j(interfaceC8063e, enumC8060b);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: N */
    public /* bridge */ AbstractC6977b0 mo15821N(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15908b0(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: O */
    public /* bridge */ AbstractC6977b0 mo15822O(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15895Q(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: P */
    public AbstractC6977b0 mo15823P(InterfaceC8062d interfaceC8062d) {
        AbstractC6977b0 abstractC6977b0M15895Q;
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC7010r abstractC7010rM15915g = AbstractC7399g.m15915g(interfaceC8062d);
        if (abstractC7010rM15915g != null && (abstractC6977b0M15895Q = AbstractC7399g.m15895Q(abstractC7010rM15915g)) != null) {
            return abstractC6977b0M15895Q;
        }
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        AbstractC6405j.m14275c(abstractC6977b0M15916h);
        return abstractC6977b0M15916h;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: Q */
    public /* bridge */ AbstractC7007p0 mo15824Q(InterfaceC8062d interfaceC8062d, int i11) {
        return AbstractC7399g.m15924p(interfaceC8062d, i11);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: R */
    public /* bridge */ EnumC8069k mo15825R(InterfaceC9224s0 interfaceC9224s0) {
        return AbstractC7399g.m15931w(interfaceC9224s0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: S */
    public /* bridge */ void mo15826S(InterfaceC8063e interfaceC8063e) {
        AbstractC7399g.m15894P(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: T */
    public /* bridge */ AbstractC6977b0 mo15827T(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15908b0(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: U */
    public /* bridge */ InterfaceC8065g mo15828U(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15911d(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: V */
    public AbstractC6978b1 mo15829V(ArrayList arrayList) {
        AbstractC6977b0 abstractC6977b0;
        int size = arrayList.size();
        if (size == 0) {
            throw new IllegalStateException("Expected some types");
        }
        if (size == 1) {
            return (AbstractC6978b1) AbstractC7332o.m15748j0(arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        boolean z9 = false;
        boolean z11 = false;
        while (it.hasNext()) {
            AbstractC6978b1 abstractC6978b1 = (AbstractC6978b1) it.next();
            z9 = z9 || AbstractC6979c.m15149k(abstractC6978b1);
            if (abstractC6978b1 instanceof AbstractC6977b0) {
                abstractC6977b0 = (AbstractC6977b0) abstractC6978b1;
            } else {
                if (!(abstractC6978b1 instanceof AbstractC7010r)) {
                    throw new C0436e0(7);
                }
                abstractC6977b0 = ((AbstractC7010r) abstractC6978b1).f30101b;
                z11 = true;
            }
            arrayList2.add(abstractC6977b0);
        }
        if (z9) {
            return C7694l.m16251c(EnumC7693k.INTERSECTION_OF_ERROR_TYPES, arrayList.toString());
        }
        C7412t c7412t = C7412t.f31039a;
        if (!z11) {
            return c7412t.m15944b(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC6979c.m15136F((AbstractC6978b1) it2.next()));
        }
        return AbstractC6979c.m15144f(c7412t.m15944b(arrayList2), c7412t.m15944b(arrayList3));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: W */
    public boolean mo15830W(InterfaceC8063e interfaceC8063e) {
        AbstractC6405j.m14278f(interfaceC8063e, "<this>");
        return AbstractC7399g.m15914f(interfaceC8063e) != null;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: X */
    public void mo15831X(InterfaceC8063e interfaceC8063e, InterfaceC8066h interfaceC8066h) {
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: Y */
    public /* bridge */ void mo15832Y(InterfaceC8063e interfaceC8063e) {
        AbstractC7399g.m15893O(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: Z */
    public /* bridge */ int mo15833Z(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15898T(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: a */
    public boolean mo15834a(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        return (abstractC6977b0M15916h != null ? AbstractC7399g.m15914f(abstractC6977b0M15916h) : null) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: a0 */
    public AbstractC7007p0 mo15835a0(InterfaceC8065g interfaceC8065g, int i11) {
        AbstractC6405j.m14278f(interfaceC8065g, "<this>");
        if (interfaceC8065g instanceof InterfaceC8064f) {
            return AbstractC7399g.m15924p((InterfaceC8062d) interfaceC8065g, i11);
        }
        if (interfaceC8065g instanceof C8059a) {
            E e2 = ((C8059a) interfaceC8065g).get(i11);
            AbstractC6405j.m14277e(e2, "get(...)");
            return (AbstractC7007p0) e2;
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC8065g + ArcCommonLog.TAG_COMMA + AbstractC6416u.f28156a.mo14287b(interfaceC8065g.getClass())).toString());
    }

    @Override // p521w8.InterfaceC10943e
    public Object apply(Object obj) {
        C10945g c10945g = (C10945g) this.f40026b;
        C8541b c8541b = (C8541b) this.f40027c;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C7514b c7514b = C10945g.f43588e;
        c10945g.getClass();
        ArrayList arrayList = new ArrayList();
        Long lM20317d = C10945g.m20317d(sQLiteDatabase, c8541b);
        if (lM20317d != null) {
            C10945g.m20319l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", SearchIndexablesContract.RawData.PAYLOAD, "code", "inline"}, "context_id = ?", new String[]{lM20317d.toString()}, null, null, null, String.valueOf(c10945g.f43592d.f43578b)), new C10725d(c10945g, arrayList, c8541b, 5));
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            sb2.append(((C10940b) arrayList.get(i11)).f43582a);
            if (i11 < arrayList.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        C10945g.m20319l(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new C8886s(map));
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            C10940b c10940b = (C10940b) listIterator.next();
            long j11 = c10940b.f43582a;
            if (map.containsKey(Long.valueOf(j11))) {
                C10762a c10762aM17635c = c10940b.f43584c.m17635c();
                for (C10944f c10944f : (Set) map.get(Long.valueOf(j11))) {
                    c10762aM17635c.m20102w(c10944f.f43586a, c10944f.f43587b);
                }
                listIterator.set(new C10940b(j11, c10940b.f43583b, c10762aM17635c.m20103x()));
            }
        }
        return arrayList;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: b */
    public /* bridge */ boolean mo15836b(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15880B(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: b0 */
    public /* bridge */ boolean mo15837b0(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15887I(interfaceC8062d);
    }

    @Override // mo.InterfaceC7289a
    /* JADX INFO: renamed from: c */
    public int mo430c() {
        switch (this.f40025a) {
        }
        return 0;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: c0 */
    public /* bridge */ InterfaceC8062d mo15838c0(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15912d0(this, interfaceC8062d);
    }

    @Override // p464u.InterfaceC9958v
    /* JADX INFO: renamed from: d */
    public void mo35d(MenuC9947k menuC9947k, boolean z9) {
        if (menuC9947k instanceof SubMenuC9939c0) {
            ((SubMenuC9939c0) menuC9947k).f40714z.mo19213k().m19226c(false);
        }
        InterfaceC9958v interfaceC9958v = ((C10551l) this.f40027c).f42128e;
        if (interfaceC9958v != null) {
            interfaceC9958v.mo35d(menuC9947k, z9);
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: d0 */
    public /* bridge */ AbstractC6977b0 mo15839d0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15910c0(interfaceC8063e, true);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: e */
    public AbstractC8039i mo15840e() {
        throw new UnsupportedOperationException("Not supported");
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: e0 */
    public /* bridge */ boolean mo15841e0(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15882D(interfaceC8066h);
    }

    @Override // p544x8.InterfaceC11651b
    public Object execute() {
        C1219i c1219i = (C1219i) this.f40026b;
        C8541b c8541b = (C8541b) this.f40027c;
        C10945g c10945g = (C10945g) ((InterfaceC10941c) c1219i.f5121d);
        c10945g.getClass();
        return (Iterable) c10945g.m20321e(new C9699a(14, c10945g, c8541b, false));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: f */
    public /* bridge */ EnumC8069k mo15842f(AbstractC7007p0 abstractC7007p0) {
        return AbstractC7399g.m15930v(abstractC7007p0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: f0 */
    public /* bridge */ AbstractC6977b0 mo15843f0(AbstractC7010r abstractC7010r) {
        return AbstractC7399g.m15895Q(abstractC7010r);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: g */
    public /* bridge */ AbstractC7007p0 mo15844g(InterfaceC12894b interfaceC12894b) {
        return AbstractC7399g.m15900V(interfaceC12894b);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: g0 */
    public /* bridge */ Collection mo15845g0(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15903Y(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: h */
    public /* bridge */ AbstractC6978b1 mo15846h(AbstractC7007p0 abstractC7007p0) {
        return AbstractC7399g.m15928t(this, abstractC7007p0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: h0 */
    public void mo15847h0(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC7399g.m15915g(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: i */
    public boolean mo15848i(InterfaceC8063e interfaceC8063e) {
        AbstractC6405j.m14278f(interfaceC8063e, "<this>");
        return AbstractC7399g.m15888J(mo15819L(interfaceC8063e)) && !AbstractC7399g.m15889K(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: i0 */
    public /* bridge */ Collection mo15849i0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15899U(this, interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: j */
    public boolean mo15850j(InterfaceC8061c interfaceC8061c) {
        return interfaceC8061c instanceof C12893a;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: j0 */
    public /* bridge */ EnumC8060b mo15851j0(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15919k(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: k */
    public /* bridge */ boolean mo15852k(AbstractC7007p0 abstractC7007p0) {
        return AbstractC7399g.m15892N(abstractC7007p0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: k0 */
    public /* bridge */ C7393a mo15853k0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15902X(this, interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: l */
    public boolean mo15854l(InterfaceC8062d interfaceC8062d) {
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        return !AbstractC6405j.m14274b(AbstractC7399g.m15904Z(mo15823P(interfaceC8062d)), AbstractC7399g.m15904Z(mo15863p0(interfaceC8062d)));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: l0 */
    public /* bridge */ C6989g0 mo15855l0(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15917i(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: m */
    public /* bridge */ boolean mo15856m(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15886H(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: m0 */
    public /* bridge */ AbstractC6977b0 mo15857m0(AbstractC7022x abstractC7022x) {
        return AbstractC7399g.m15916h(abstractC7022x);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: n */
    public /* bridge */ boolean mo15858n(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15891M(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: n0 */
    public /* bridge */ AbstractC6978b1 mo15859n0(InterfaceC8064f interfaceC8064f, InterfaceC8064f interfaceC8064f2) {
        return AbstractC7399g.m15921m(this, interfaceC8064f, interfaceC8064f2);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: o */
    public /* bridge */ C7401i mo15860o(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15906a0(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: o0 */
    public /* bridge */ InterfaceC7001m0 mo15861o0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15904Z(interfaceC8063e);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: p */
    public AbstractC6978b1 mo15862p(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15897S(interfaceC8062d);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: p0 */
    public AbstractC6977b0 mo15863p0(InterfaceC8062d interfaceC8062d) {
        AbstractC6977b0 abstractC6977b0M15908b0;
        AbstractC6405j.m14278f(interfaceC8062d, "<this>");
        AbstractC7010r abstractC7010rM15915g = AbstractC7399g.m15915g(interfaceC8062d);
        if (abstractC7010rM15915g != null && (abstractC6977b0M15908b0 = AbstractC7399g.m15908b0(abstractC7010rM15915g)) != null) {
            return abstractC6977b0M15908b0;
        }
        AbstractC6977b0 abstractC6977b0M15916h = AbstractC7399g.m15916h(interfaceC8062d);
        AbstractC6405j.m14275c(abstractC6977b0M15916h);
        return abstractC6977b0M15916h;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: q */
    public /* bridge */ InterfaceC8061c mo15864q(AbstractC6977b0 abstractC6977b0) {
        return AbstractC7399g.m15913e(this, abstractC6977b0);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: q0 */
    public boolean mo15865q0(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15885G(AbstractC7399g.m15904Z(interfaceC8063e));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: r */
    public /* bridge */ AbstractC6977b0 mo15866r(InterfaceC8063e interfaceC8063e) {
        return AbstractC7399g.m15910c0(interfaceC8063e, false);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: r0 */
    public AbstractC7007p0 mo15867r0(InterfaceC8063e interfaceC8063e, int i11) {
        if (i11 < 0 || i11 >= AbstractC7399g.m15909c(interfaceC8063e)) {
            return null;
        }
        return AbstractC7399g.m15924p(interfaceC8063e, i11);
    }

    @Override // mo.InterfaceC7289a
    public void run() {
        String str;
        HashMap map;
        switch (this.f40025a) {
            case 5:
                Map map2 = (Map) this.f40026b;
                C5031p c5031p = (C5031p) this.f40027c;
                boolean zM12478f = C5031p.m12478f(c5031p);
                C4678k c4678k = (C4678k) c5031p.f23748d;
                Context context = (Context) c5031p.f23749e;
                if (zM12478f) {
                    if (710000000 > AbstractC11358vd.m20604a(context)) {
                        if (!((C8055d) c4678k.f22892b).m17122C()) {
                            AbstractC10217o7.m19475a("user do not agree");
                        } else {
                            map2.remove("pd");
                            map2.remove("ps");
                        }
                    }
                    if (map2 == null || map2.isEmpty()) {
                        AbstractC10217o7.m19475a("Failure to send Logs : No data");
                    } else {
                        if (AbstractC12344cc.f46649a < 2) {
                            c4678k.getClass();
                            if (TextUtils.isEmpty(null)) {
                                AbstractC10217o7.m19475a("did is empty");
                            }
                        }
                        if ("pp".equals(map2.get("t"))) {
                            map2.remove("t");
                            SharedPreferences sharedPreferences = context.getSharedPreferences(AbstractC10227p7.m19490a("SAProperties"), 0);
                            for (Map.Entry entry : map2.entrySet()) {
                                if (TextUtils.isEmpty((CharSequence) entry.getValue())) {
                                    sharedPreferences.edit().remove((String) entry.getKey()).apply();
                                } else {
                                    sharedPreferences.edit().putString((String) entry.getKey(), (String) entry.getValue()).apply();
                                }
                            }
                            AbstractC10237q7.m19504g(context, c4678k);
                        } else {
                            if ("ev".equals(map2.get("t")) && (str = (String) map2.get("et")) != null && (str.equals(String.valueOf(10)) || str.equals(String.valueOf(11)))) {
                                String string = context.getSharedPreferences(AbstractC10227p7.m19490a("SAProperties"), 0).getString("guid", "");
                                if (!TextUtils.isEmpty(string)) {
                                    String str2 = (String) map2.get("cd");
                                    if (TextUtils.isEmpty(str2)) {
                                        map = new HashMap();
                                    } else {
                                        EnumC4277d enumC4277d = EnumC4277d.TWO_DEPTH;
                                        HashMap map3 = new HashMap();
                                        for (String str3 : str2.split(enumC4277d.m11736a())) {
                                            String[] strArrSplit = str3.split(enumC4277d.m11737b());
                                            if (strArrSplit.length > 1) {
                                                map3.put(strArrSplit[0], strArrSplit[1]);
                                            }
                                        }
                                        map = map3;
                                    }
                                    map.put("guid", string);
                                    map2.put("cd", AbstractC10237q7.m19503f(AbstractC11459a.m20699b(map), EnumC4277d.TWO_DEPTH));
                                }
                            }
                            AbstractC3294c.m10009b((Application) c5031p.f23747c, AbstractC12344cc.f46649a, c4678k).mo10005c(map2);
                        }
                    }
                    break;
                }
                break;
            default:
                C5031p c5031p2 = (C5031p) this.f40027c;
                Context context2 = (Context) c5031p2.f23749e;
                HashMap map4 = (HashMap) this.f40026b;
                AbstractC10217o7.m19480f("register setting status");
                SharedPreferences sharedPreferencesM19491b = AbstractC10227p7.m19491b(context2);
                Set<String> stringSet = sharedPreferencesM19491b.getStringSet("AppPrefs", new HashSet());
                HashSet hashSet = new HashSet();
                if (AbstractC10237q7.m19501d(context2, "appVersionForSetting")) {
                    Iterator<String> it = stringSet.iterator();
                    while (it.hasNext()) {
                        sharedPreferencesM19491b.edit().remove(it.next()).apply();
                    }
                    sharedPreferencesM19491b.edit().remove("AppPrefs").apply();
                } else {
                    hashSet.addAll(stringSet);
                }
                for (Map.Entry entry2 : map4.entrySet()) {
                    String str4 = (String) entry2.getKey();
                    hashSet.add(str4);
                    HashSet hashSet2 = new HashSet();
                    hashSet2.addAll(sharedPreferencesM19491b.getStringSet(str4, new HashSet()));
                    hashSet2.addAll((Collection) entry2.getValue());
                    sharedPreferencesM19491b.edit().putStringSet(str4, hashSet2).apply();
                }
                sharedPreferencesM19491b.edit().putStringSet("AppPrefs", hashSet).apply();
                if (C5031p.m12478f(c5031p2)) {
                    AbstractC10237q7.m19505h((Context) c5031p2.f23749e, (C4678k) c5031p2.f23748d);
                }
                break;
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: s */
    public /* bridge */ boolean mo15868s(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15885G(interfaceC8066h);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: s0 */
    public /* bridge */ AbstractC6978b1 mo15869s0(InterfaceC8061c interfaceC8061c) {
        return AbstractC7399g.m15896R(interfaceC8061c);
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: t */
    public /* bridge */ boolean mo15870t(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15883E(interfaceC8062d);
    }

    public String toString() {
        switch (this.f40025a) {
            case 8:
                return "Request{url=" + ((C10400a) this.f40026b) + '}';
            default:
                return super.toString();
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: u */
    public boolean mo15871u(InterfaceC8063e interfaceC8063e) {
        AbstractC6405j.m14278f(interfaceC8063e, "<this>");
        return AbstractC7399g.m15880B(AbstractC7399g.m15904Z(interfaceC8063e));
    }

    /* JADX INFO: renamed from: u0 */
    public void m18985u0() {
        synchronized (this.f40026b) {
            ((C9497o) this.f40027c).clear();
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: v */
    public /* bridge */ boolean mo15872v(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15888J(interfaceC8066h);
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m18986v0(String noteUtf8, String str) {
        boolean zM14274b;
        AbstractC6405j.m14278f(noteUtf8, "noteUtf8");
        synchronized (this.f40026b) {
            zM14274b = AbstractC6405j.m14274b(((C9497o) this.f40027c).get(m18972t0(noteUtf8)), str);
        }
        return zM14274b;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: w */
    public /* bridge */ boolean mo15873w(InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15879A(interfaceC8066h);
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m18987w0(long j11) {
        Object obj;
        List list = (List) ((C9699a) this.f40027c).f40026b;
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i11);
            if (C10908m.m20297a(((C10911p) obj).f43486a, j11)) {
                break;
            }
            i11++;
        }
        C10911p c10911p = (C10911p) obj;
        if (c10911p != null) {
            return c10911p.f43493h;
        }
        return false;
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: x */
    public /* bridge */ int mo15874x(InterfaceC8062d interfaceC8062d) {
        return AbstractC7399g.m15909c(interfaceC8062d);
    }

    /* JADX INFO: renamed from: x0 */
    public void m18988x0(String noteUtf8, String anchorDigest) {
        AbstractC6405j.m14278f(noteUtf8, "noteUtf8");
        AbstractC6405j.m14278f(anchorDigest, "anchorDigest");
        synchronized (this.f40026b) {
            ((C9497o) this.f40027c).put(m18972t0(noteUtf8), anchorDigest);
        }
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: y */
    public /* bridge */ boolean mo15875y(InterfaceC9224s0 interfaceC9224s0, InterfaceC8066h interfaceC8066h) {
        return AbstractC7399g.m15933y(interfaceC9224s0, interfaceC8066h);
    }

    /* JADX INFO: renamed from: y0 */
    public C10368c m18989y0() {
        return new C10368c((String) this.f40026b, ((HashMap) this.f40027c) == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap((HashMap) this.f40027c)));
    }

    @Override // mx.InterfaceC7394b
    /* JADX INFO: renamed from: z */
    public int mo15876z(InterfaceC8065g interfaceC8065g) {
        AbstractC6405j.m14278f(interfaceC8065g, "<this>");
        if (interfaceC8065g instanceof InterfaceC8063e) {
            return AbstractC7399g.m15909c((InterfaceC8062d) interfaceC8065g);
        }
        if (interfaceC8065g instanceof C8059a) {
            return ((C8059a) interfaceC8065g).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC8065g + ArcCommonLog.TAG_COMMA + AbstractC6416u.f28156a.mo14287b(interfaceC8065g.getClass())).toString());
    }

    /* JADX INFO: renamed from: z0 */
    public byte[] m18990z0(byte[] bArr) {
        int length = bArr.length;
        C10894a c10894a = (C10894a) this.f40027c;
        int i11 = c10894a.f43441j;
        C8886s c8886s = c10894a.f43432a;
        if (length != i11) {
            throw new IllegalArgumentException("encapsulation wrong length");
        }
        C1335b1 c1335b1 = (C1335b1) this.f40026b;
        int i12 = c10894a.f43440i;
        byte[] encoded = c1335b1.getEncoded();
        byte[] bArr2 = new byte[64];
        C10894a c10894a2 = (C10894a) c8886s.f37036a;
        int i13 = c10894a2.f43433b;
        C8056e c8056e = new C8056e(i13);
        C8056e c8056e2 = new C8056e(i13);
        short[] sArr = new short[256];
        C8055d c8055d = new C8055d(16);
        short[] sArr2 = (short[]) c8055d.f34114a;
        C8055d[] c8055dArr = (C8055d[]) c8056e.f34116b;
        int i14 = 8;
        if (c8055dArr.length == 4) {
            int i15 = 0;
            int i16 = 0;
            while (i15 < c8055dArr.length) {
                int i17 = i15;
                int i18 = 0;
                while (i18 < 32) {
                    int i19 = bArr[i16] & 255;
                    int i21 = i18;
                    int i22 = bArr[i16 + 1] & 255;
                    short s5 = (short) (i19 | (((short) i22) << 8));
                    int i23 = i22 >> 3;
                    int i24 = bArr[i16 + 2] & 255;
                    short s6 = (short) (i23 | (((short) i24) << 5));
                    int i25 = (i24 >> 6) | (((short) (bArr[i16 + 3] & 255)) << 2);
                    int i26 = bArr[i16 + 4] & 255;
                    short s11 = (short) (i25 | ((short) (i26 << 10)));
                    int i27 = i26 >> 1;
                    int i28 = bArr[i16 + 5] & 255;
                    short s12 = (short) (i27 | (((short) i28) << 7));
                    int i29 = i28 >> 4;
                    int i31 = bArr[i16 + 6] & 255;
                    short s13 = (short) (i29 | (((short) i31) << 4));
                    int i32 = (i31 >> 7) | (((short) (bArr[i16 + 7] & 255)) << 1);
                    int i33 = bArr[i16 + 8] & 255;
                    short s14 = (short) (i32 | ((short) (i33 << 9)));
                    int i34 = i33 >> 2;
                    int i35 = bArr[i16 + 9] & 255;
                    short s15 = (short) (i34 | (((short) i35) << 6));
                    short s16 = (short) ((i35 >> 5) | (((short) (bArr[i16 + 10] & 255)) << 3));
                    short[] sArr3 = new short[i14];
                    sArr3[0] = s5;
                    sArr3[1] = s6;
                    sArr3[2] = s11;
                    sArr3[3] = s12;
                    sArr3[4] = s13;
                    sArr3[5] = s14;
                    sArr3[6] = s15;
                    sArr3[7] = s16;
                    i16 += 11;
                    int i36 = 0;
                    while (i36 < 8) {
                        int i37 = i36;
                        ((short[]) c8055dArr[i17].f34114a)[(i21 * 8) + i36] = (short) ((((sArr3[i37] & 2047) * 3329) + SpenSettingSelectionInfo.FIND_TYPE_FORMULA) >> 11);
                        i36 = i37 + 1;
                    }
                    i18 = i21 + 1;
                    i14 = 8;
                }
                i15 = i17 + 1;
                i14 = 8;
            }
        } else {
            int i38 = 0;
            int i39 = 0;
            while (i38 < c8055dArr.length) {
                int i41 = i38;
                int i42 = 0;
                while (i42 < 64) {
                    int i43 = bArr[i39] & 255;
                    int i44 = bArr[i39 + 1] & 255;
                    short s17 = (short) (i43 | ((short) (i44 << 8)));
                    int i45 = i44 >> 2;
                    int i46 = bArr[i39 + 2] & 255;
                    short s18 = (short) (i45 | ((short) (i46 << 6)));
                    int i47 = i46 >> 4;
                    int i48 = bArr[i39 + 3] & 255;
                    short s19 = (short) (i47 | ((short) (i48 << 4)));
                    short s21 = (short) ((i48 >> 6) | ((short) ((bArr[i39 + 4] & 255) << 2)));
                    int i49 = i39;
                    short[] sArr4 = {s17, s18, s19, s21};
                    int i51 = i49 + 5;
                    int i52 = 0;
                    for (int i53 = 4; i52 < i53; i53 = 4) {
                        int i54 = i52;
                        ((short[]) c8055dArr[i41].f34114a)[(i42 * 4) + i52] = (short) ((((sArr4[i54] & 1023) * 3329) + 512) >> 10);
                        i52 = i54 + 1;
                    }
                    i42++;
                    i39 = i51;
                }
                i38 = i41 + 1;
            }
        }
        int i55 = c10894a2.f43436e;
        if (i13 == 4) {
            int i56 = 0;
            while (i56 < 32) {
                int i57 = bArr[i55] & 255;
                byte b9 = (byte) i57;
                int i58 = bArr[i55 + 1] & 255;
                byte b11 = (byte) ((i57 >> 5) | (i58 << 3));
                int i59 = i55;
                byte b12 = (byte) (i58 >> 2);
                int i60 = bArr[i59 + 2] & 255;
                byte b13 = (byte) ((i58 >> 7) | (i60 << 1));
                int i61 = i60 >> 4;
                int i62 = bArr[i59 + 3] & 255;
                byte b14 = (byte) (i61 | (i62 << 4));
                byte b15 = (byte) (i62 >> 1);
                int i63 = i62 >> 6;
                int i64 = bArr[i59 + 4] & 255;
                byte b16 = (byte) (i63 | (i64 << 2));
                byte b17 = (byte) (i64 >> 3);
                int i65 = i56;
                byte[] bArr3 = {b9, b11, b12, b13, b14, b15, b16, b17};
                int i66 = i59 + 5;
                int i67 = 0;
                for (int i68 = 8; i67 < i68; i68 = 8) {
                    sArr[(i65 * 8) + i67] = (short) ((((bArr3[i67] & 31) * 3329) + 16) >> 5);
                    i67++;
                }
                i56 = i65 + 1;
                i55 = i66;
            }
        } else {
            for (int i69 = 0; i69 < 128; i69++) {
                int i70 = i69 * 2;
                byte b18 = bArr[i55];
                sArr[i70] = (short) (((((short) (b18 & 15)) * 3329) + 8) >> 4);
                sArr[i70 + 1] = (short) (((((short) ((b18 & 255) >> 4)) * 3329) + 8) >> 4);
                i55++;
            }
        }
        c8056e2.m17151O(0, encoded);
        c8056e.m17153R();
        C8056e.m17149Q(c8055d, c8056e2, c8056e, c10894a2);
        c8055d.m17123D();
        for (int i71 = 0; i71 < 256; i71++) {
            sArr2[i71] = (short) (sArr[i71] - sArr2[i71]);
        }
        c8055d.m17124E();
        c8055d.m17140l();
        for (int i72 = 0; i72 < 32; i72++) {
            bArr2[i72] = 0;
            for (int i73 = 0; i73 < 8; i73++) {
                short s22 = sArr2[(i72 * 8) + i73];
                bArr2[i72] = (byte) (((byte) ((((s22 - 2497) & (832 - s22)) >>> 31) << i73)) | bArr2[i72]);
            }
        }
        System.arraycopy(encoded, i12 - 64, bArr2, 32, 32);
        byte[] bArr4 = new byte[64];
        C10894a.m20285d(bArr2, bArr4);
        byte[] bArrM18152b = c8886s.m18152b(c10894a.f43439h, encoded, bArr2, bArr4);
        int length2 = bArrM18152b.length ^ bArr.length;
        for (int i74 = 0; i74 != bArrM18152b.length; i74++) {
            length2 |= bArr[i74] ^ bArrM18152b[i74];
        }
        int i75 = length2 & ScoverState.TYPE_NFC_SMART_COVER;
        int i76 = 32;
        byte[] bArr5 = new byte[32];
        C6489h0 c6489h0 = new C6489h0(256);
        c6489h0.m14448k(i12 - 32, 32, encoded);
        c6489h0.m14448k(0, c10894a.f43441j, bArr);
        c6489h0.mo12729h(0, 32, bArr5);
        int i77 = (0 - i75) >> 24;
        int i78 = 0;
        while (i78 != i76) {
            bArr4[i78] = (byte) ((bArr5[i78] & i77) | (bArr4[i78] & (~i77)));
            i78++;
            i76 = 32;
        }
        return AbstractC1064d.m2659t(0, i76, bArr4);
    }

    public /* synthetic */ C9699a(int i11, Object obj, Object obj2) {
        this.f40025a = i11;
        this.f40027c = obj;
        this.f40026b = obj2;
    }

    public /* synthetic */ C9699a(int i11, Object obj, Object obj2, boolean z9) {
        this.f40025a = i11;
        this.f40026b = obj;
        this.f40027c = obj2;
    }

    public C9699a(C1335b1 c1335b1) {
        this.f40025a = 0;
        if (c1335b1 == null) {
            throw new NullPointerException("'privateKey' cannot be null");
        }
        this.f40026b = c1335b1;
        this.f40027c = C10894a.m20284c((C1332a1) c1335b1.f220b);
    }

    public C9699a(byte b9, int i11) {
        this.f40025a = i11;
        switch (i11) {
            case 23:
                this.f40026b = new AtomicLong();
                this.f40027c = new AtomicLong();
                break;
            default:
                this.f40026b = new Object();
                this.f40027c = new C9497o(this);
                break;
        }
    }

    public C9699a(C10205n6 c10205n6) {
        this.f40025a = 3;
        this.f40027c = new C10108e8();
        this.f40026b = c10205n6;
        C10120f9.m19363b();
    }

    public C9699a(C10725d c10725d) {
        this.f40025a = 17;
        this.f40027c = new C10108e8();
        this.f40026b = c10725d;
        C11844pa.m21164b();
    }

    public C9699a(byte[] blindLttRequest, PublicMetadata publicMetadata) {
        this.f40025a = 25;
        AbstractC6405j.m14278f(blindLttRequest, "blindLttRequest");
        AbstractC6405j.m14278f(publicMetadata, "publicMetadata");
        this.f40026b = blindLttRequest;
        this.f40027c = publicMetadata;
    }

    public C9699a(HashMap map, InterfaceC7395c equalityAxioms) {
        this.f40025a = 18;
        AbstractC6405j.m14278f(equalityAxioms, "equalityAxioms");
        this.f40026b = map;
        this.f40027c = equalityAxioms;
    }

    public C9699a(C9699a c9699a) {
        this.f40025a = 8;
        this.f40026b = (C10400a) c9699a.f40026b;
        C5699e c5699e = (C5699e) c9699a.f40027c;
        c5699e.getClass();
        this.f40027c = new C8642l(c5699e);
    }

    public C9699a(EditText editText) {
        this.f40025a = 10;
        this.f40026b = editText;
        this.f40027c = new C4206c(editText);
    }

    public C9699a(String str, int i11) {
        this.f40025a = i11;
        switch (i11) {
            case 20:
                this.f40026b = str.concat(".lck");
                break;
            default:
                this.f40027c = null;
                this.f40026b = str;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9699a(AbstractC12787o abstractC12787o) {
        this(0);
        this.f40025a = 22;
        mo18982J0(abstractC12787o.m22297d());
        this.f40027c = abstractC12787o.f47322L;
    }

    public C9699a(int i11) {
        this.f40025a = 22;
        Duration duration = AbstractC12798z.f47360f;
    }
}

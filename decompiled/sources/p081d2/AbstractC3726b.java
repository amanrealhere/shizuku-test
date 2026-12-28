package p081d2;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p141f7.C4626d;
import p168g5.C5061h;
import p228j.LayoutInflaterFactory2C5937f0;
import p335o3.InterfaceMenuItemC7790a;
import p338o7.C7832a;
import p355os.AbstractC7987k;
import p355os.C7986j;
import p369p7.AbstractC8181a;
import p388q7.EnumC8523a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p464u.MenuItemC9954r;
import p566xx.AbstractC12165o;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12580pf;
import p600z.C12938f0;

/* JADX INFO: renamed from: d2.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3726b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19913a;

    /* JADX INFO: renamed from: b */
    public Object f19914b;

    /* JADX INFO: renamed from: c */
    public Object f19915c;

    public /* synthetic */ AbstractC3726b(int i11, Object obj, Object obj2) {
        this.f19913a = i11;
        this.f19915c = obj;
        this.f19914b = obj2;
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC3726b mo2822d(AbstractC8618d abstractC8618d, C8610b c8610b);

    /* JADX INFO: renamed from: e */
    public void m11014e() {
        C4626d c4626d = (C4626d) this.f19914b;
        if (c4626d != null) {
            try {
                ((LayoutInflaterFactory2C5937f0) this.f19915c).f26633L.unregisterReceiver(c4626d);
            } catch (IllegalArgumentException unused) {
            }
            this.f19914b = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public abstract IntentFilter mo11015f();

    /* JADX INFO: renamed from: g */
    public byte[] m11016g(long j11) throws C7832a {
        if (j11 > 2147483647L) {
            throw new C7832a("Decoding fixed size items is limited to INTMAX");
        }
        int i11 = (int) j11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.abs(i11));
        if (j11 > 4096) {
            j11 = 4096;
        }
        int i12 = (int) j11;
        byte[] bArr = new byte[i12];
        while (i11 > 0) {
            try {
                int i13 = ((InputStream) this.f19914b).read(bArr, 0, i11 > i12 ? i12 : i11);
                if (i13 == -1) {
                    throw new IOException("Unexpected end of stream");
                }
                byteArrayOutputStream.write(bArr, 0, i13);
                i11 -= i13;
            } catch (IOException e2) {
                throw new C7832a(e2);
            }
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo11017h(long[] jArr, long[] jArr2);

    /* JADX INFO: renamed from: i */
    public abstract void mo11018i(long[] jArr, long[] jArr2);

    /* JADX INFO: renamed from: j */
    public abstract int[] mo11019j(int i11);

    /* JADX INFO: renamed from: k */
    public abstract int mo11020k();

    /* JADX INFO: renamed from: l */
    public long m11021l(int i11) throws C7832a {
        EnumC8523a enumC8523a;
        int[] iArr = AbstractC8181a.f34559a;
        int i12 = i11 & 31;
        switch (i12) {
            case 24:
                enumC8523a = EnumC8523a.ONE_BYTE;
                break;
            case 25:
                enumC8523a = EnumC8523a.TWO_BYTES;
                break;
            case 26:
                enumC8523a = EnumC8523a.FOUR_BYTES;
                break;
            case 27:
                enumC8523a = EnumC8523a.EIGHT_BYTES;
                break;
            case 28:
            case 29:
            case 30:
                enumC8523a = EnumC8523a.RESERVED;
                break;
            case 31:
                enumC8523a = EnumC8523a.INDEFINITE;
                break;
            default:
                enumC8523a = EnumC8523a.DIRECT;
                break;
        }
        switch (iArr[enumC8523a.ordinal()]) {
            case 1:
                return i12;
            case 2:
                return m11026q();
            case 3:
                byte[] bArrM11027r = m11027r(2);
                return ((long) (bArrM11027r[1] & 255)) | ((long) ((bArrM11027r[0] & 255) << 8));
            case 4:
                byte[] bArrM11027r2 = m11027r(4);
                return ((long) (bArrM11027r2[3] & 255)) | (((long) (bArrM11027r2[1] & 255)) << 16) | (((long) (bArrM11027r2[0] & 255)) << 24) | (((long) (bArrM11027r2[2] & 255)) << 8);
            case 5:
                byte[] bArrM11027r3 = m11027r(8);
                return ((long) (bArrM11027r3[7] & 255)) | (((long) (bArrM11027r3[5] & 255)) << 16) | (((long) (bArrM11027r3[4] & 255)) << 24) | (((long) (bArrM11027r3[1] & 255)) << 48) | (((long) (bArrM11027r3[0] & 255)) << 56) | (((long) (bArrM11027r3[2] & 255)) << 40) | (((long) (bArrM11027r3[3] & 255)) << 32) | (((long) (bArrM11027r3[6] & 255)) << 8);
            case 6:
                return -1L;
            default:
                throw new C7832a("Reserved additional information");
        }
    }

    /* JADX INFO: renamed from: m */
    public BigInteger m11022m(int i11) throws C7832a {
        EnumC8523a enumC8523a;
        int[] iArr = AbstractC8181a.f34559a;
        int i12 = i11 & 31;
        switch (i12) {
            case 24:
                enumC8523a = EnumC8523a.ONE_BYTE;
                break;
            case 25:
                enumC8523a = EnumC8523a.TWO_BYTES;
                break;
            case 26:
                enumC8523a = EnumC8523a.FOUR_BYTES;
                break;
            case 27:
                enumC8523a = EnumC8523a.EIGHT_BYTES;
                break;
            case 28:
            case 29:
            case 30:
                enumC8523a = EnumC8523a.RESERVED;
                break;
            case 31:
                enumC8523a = EnumC8523a.INDEFINITE;
                break;
            default:
                enumC8523a = EnumC8523a.DIRECT;
                break;
        }
        switch (iArr[enumC8523a.ordinal()]) {
            case 1:
                return BigInteger.valueOf(i12);
            case 2:
                return BigInteger.valueOf(m11026q());
            case 3:
                byte[] bArrM11027r = m11027r(2);
                return BigInteger.valueOf(((long) (bArrM11027r[1] & 255)) | ((long) ((bArrM11027r[0] & 255) << 8)));
            case 4:
                byte[] bArrM11027r2 = m11027r(4);
                return BigInteger.valueOf(((long) (bArrM11027r2[3] & 255)) | (((long) (bArrM11027r2[1] & 255)) << 16) | (((long) (bArrM11027r2[0] & 255)) << 24) | (((long) (bArrM11027r2[2] & 255)) << 8));
            case 5:
                BigInteger bigInteger = BigInteger.ZERO;
                byte[] bArrM11027r3 = m11027r(8);
                return bigInteger.or(BigInteger.valueOf(bArrM11027r3[0] & 255).shiftLeft(56)).or(BigInteger.valueOf(bArrM11027r3[1] & 255).shiftLeft(48)).or(BigInteger.valueOf(bArrM11027r3[2] & 255).shiftLeft(40)).or(BigInteger.valueOf(bArrM11027r3[3] & 255).shiftLeft(32)).or(BigInteger.valueOf(bArrM11027r3[4] & 255).shiftLeft(24)).or(BigInteger.valueOf(bArrM11027r3[5] & 255).shiftLeft(16)).or(BigInteger.valueOf(bArrM11027r3[6] & 255).shiftLeft(8)).or(BigInteger.valueOf(bArrM11027r3[7] & 255).shiftLeft(0));
            case 6:
                return BigInteger.valueOf(-1L);
            default:
                throw new C7832a("Reserved additional information");
        }
    }

    /* JADX INFO: renamed from: n */
    public MenuItem m11023n(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC7790a)) {
            return menuItem;
        }
        InterfaceMenuItemC7790a interfaceMenuItemC7790a = (InterfaceMenuItemC7790a) menuItem;
        if (((C12938f0) this.f19915c) == null) {
            this.f19915c = new C12938f0(0);
        }
        MenuItem menuItem2 = (MenuItem) ((C12938f0) this.f19915c).get(interfaceMenuItemC7790a);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC9954r menuItemC9954r = new MenuItemC9954r((Context) this.f19914b, interfaceMenuItemC7790a);
        ((C12938f0) this.f19915c).put(interfaceMenuItemC7790a, menuItemC9954r);
        return menuItemC9954r;
    }

    /* JADX INFO: renamed from: o */
    public int[] m11024o(int i11, int i12) {
        if (i11 < 0 || i12 < 0 || i11 == i12) {
            return null;
        }
        int[] iArr = (int[]) this.f19915c;
        iArr[0] = i11;
        iArr[1] = i12;
        return iArr;
    }

    /* JADX INFO: renamed from: p */
    public String m11025p() {
        String str = (String) this.f19914b;
        if (str != null) {
            return str;
        }
        AbstractC6405j.m14283k("text");
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public int m11026q() throws C7832a {
        try {
            int i11 = ((InputStream) this.f19914b).read();
            if (i11 != -1) {
                return i11;
            }
            throw new IOException("Unexpected end of stream");
        } catch (IOException e2) {
            throw new C7832a(e2);
        }
    }

    /* JADX INFO: renamed from: r */
    public byte[] m11027r(int i11) throws C7832a {
        InputStream inputStream = (InputStream) this.f19914b;
        try {
            byte[] bArr = new byte[i11];
            int i12 = inputStream.read(bArr);
            if (i12 != i11) {
                if (i12 == -1) {
                    throw new IOException("Unexpected end of stream");
                }
                int i13 = i11 - i12;
                while (i13 > 0) {
                    int i14 = inputStream.read(bArr, i11 - i13, i13);
                    if (i14 == -1) {
                        throw new IOException("Unexpected end of stream");
                    }
                    i13 -= i14;
                }
            }
            return bArr;
        } catch (IOException e2) {
            throw new C7832a(e2);
        }
    }

    /* JADX INFO: renamed from: s */
    public abstract void mo11028s();

    /* JADX INFO: renamed from: t */
    public abstract void mo11029t();

    /* JADX WARN: Code duplicated, block: B:43:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:58:0x0100  */
    /* JADX WARN: Code duplicated, block: B:60:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x010c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0112  */
    /* JADX WARN: Code duplicated, block: B:66:0x0128 A[LOOP:4: B:44:0x00c0->B:66:0x0128, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00d2 A[SYNTHETIC] */
    public String toString() {
        StringBuilder sb2;
        int length;
        int i11;
        char cCharAt;
        int length2;
        int i12;
        switch (this.f19913a) {
            case 6:
                String str = (String) this.f19914b;
                List<C7986j> list = (List) this.f19915c;
                if (list.isEmpty()) {
                    return str;
                }
                int length3 = str.length();
                int length4 = 0;
                for (C7986j c7986j : list) {
                    length4 += c7986j.f33892b.length() + c7986j.f33891a.length() + 3;
                }
                StringBuilder sb3 = new StringBuilder(length3 + length4);
                sb3.append(str);
                int iM15778h = AbstractC7333p.m15778h(list);
                if (iM15778h >= 0) {
                    int i13 = 0;
                    while (true) {
                        C7986j c7986j2 = (C7986j) list.get(i13);
                        sb3.append("; ");
                        sb3.append(c7986j2.f33891a);
                        sb3.append("=");
                        String str2 = c7986j2.f33892b;
                        Set set = AbstractC7987k.f33893a;
                        if (str2.length() != 0) {
                            if (str2.length() < 2) {
                                length2 = str2.length();
                                i12 = 0;
                                while (true) {
                                    if (i12 < length2) {
                                        if (AbstractC7987k.f33893a.contains(Character.valueOf(str2.charAt(i12)))) {
                                            sb2 = new StringBuilder("\"");
                                            length = str2.length();
                                            for (i11 = 0; i11 < length; i11++) {
                                                cCharAt = str2.charAt(i11);
                                                if (cCharAt == '\\') {
                                                    sb2.append("\\\\");
                                                } else if (cCharAt == '\n') {
                                                    sb2.append("\\n");
                                                } else if (cCharAt == '\r') {
                                                    sb2.append("\\r");
                                                } else if (cCharAt == '\t') {
                                                    sb2.append("\\t");
                                                } else if (cCharAt == '\"') {
                                                    sb2.append("\\\"");
                                                } else {
                                                    sb2.append(cCharAt);
                                                }
                                            }
                                            sb2.append("\"");
                                            String string = sb2.toString();
                                            AbstractC6405j.m14277e(string, "StringBuilder().apply(builderAction).toString()");
                                            sb3.append(string);
                                        } else {
                                            i12++;
                                        }
                                    }
                                }
                            } else {
                                if (str2.length() == 0) {
                                    throw new NoSuchElementException("Char sequence is empty.");
                                }
                                if (str2.charAt(0) == '\"' && AbstractC12165o.m21649D(str2) == '\"') {
                                    int i14 = 1;
                                    while (true) {
                                        int iM21679z = AbstractC12165o.m21679z(str2, '\"', i14, 4);
                                        if (iM21679z != AbstractC12165o.m21676w(str2)) {
                                            int i15 = 0;
                                            for (int i16 = iM21679z - 1; str2.charAt(i16) == '\\'; i16--) {
                                                i15++;
                                            }
                                            if (i15 % 2 == 0) {
                                                length2 = str2.length();
                                                i12 = 0;
                                                while (true) {
                                                    if (i12 < length2) {
                                                        if (AbstractC7987k.f33893a.contains(Character.valueOf(str2.charAt(i12)))) {
                                                            sb2 = new StringBuilder("\"");
                                                            length = str2.length();
                                                            while (i11 < length) {
                                                                cCharAt = str2.charAt(i11);
                                                                if (cCharAt == '\\') {
                                                                    sb2.append("\\\\");
                                                                } else if (cCharAt == '\n') {
                                                                    sb2.append("\\n");
                                                                } else if (cCharAt == '\r') {
                                                                    sb2.append("\\r");
                                                                } else if (cCharAt == '\t') {
                                                                    sb2.append("\\t");
                                                                } else if (cCharAt == '\"') {
                                                                    sb2.append("\\\"");
                                                                } else {
                                                                    sb2.append(cCharAt);
                                                                }
                                                            }
                                                            sb2.append("\"");
                                                            String string2 = sb2.toString();
                                                            AbstractC6405j.m14277e(string2, "StringBuilder().apply(builderAction).toString()");
                                                            sb3.append(string2);
                                                        } else {
                                                            i12++;
                                                        }
                                                    }
                                                }
                                            } else {
                                                i14 = iM21679z + 1;
                                                if (i14 >= str2.length()) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    length2 = str2.length();
                                    i12 = 0;
                                    while (true) {
                                        if (i12 < length2) {
                                            if (AbstractC7987k.f33893a.contains(Character.valueOf(str2.charAt(i12)))) {
                                                sb2 = new StringBuilder("\"");
                                                length = str2.length();
                                                while (i11 < length) {
                                                    cCharAt = str2.charAt(i11);
                                                    if (cCharAt == '\\') {
                                                        sb2.append("\\\\");
                                                    } else if (cCharAt == '\n') {
                                                        sb2.append("\\n");
                                                    } else if (cCharAt == '\r') {
                                                        sb2.append("\\r");
                                                    } else if (cCharAt == '\t') {
                                                        sb2.append("\\t");
                                                    } else if (cCharAt == '\"') {
                                                        sb2.append("\\\"");
                                                    } else {
                                                        sb2.append(cCharAt);
                                                    }
                                                }
                                                sb2.append("\"");
                                                String string3 = sb2.toString();
                                                AbstractC6405j.m14277e(string3, "StringBuilder().apply(builderAction).toString()");
                                                sb3.append(string3);
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                }
                            }
                            sb3.append(str2);
                        } else {
                            sb2 = new StringBuilder("\"");
                            length = str2.length();
                            while (i11 < length) {
                                cCharAt = str2.charAt(i11);
                                if (cCharAt == '\\') {
                                    sb2.append("\\\\");
                                } else if (cCharAt == '\n') {
                                    sb2.append("\\n");
                                } else if (cCharAt == '\r') {
                                    sb2.append("\\r");
                                } else if (cCharAt == '\t') {
                                    sb2.append("\\t");
                                } else if (cCharAt == '\"') {
                                    sb2.append("\\\"");
                                } else {
                                    sb2.append(cCharAt);
                                }
                            }
                            sb2.append("\"");
                            String string4 = sb2.toString();
                            AbstractC6405j.m14277e(string4, "StringBuilder().apply(builderAction).toString()");
                            sb3.append(string4);
                        }
                        if (i13 != iM15778h) {
                            i13++;
                        }
                    }
                }
                String string5 = sb3.toString();
                AbstractC6405j.m14277e(string5, "{\n            val size =…   }.toString()\n        }");
                return string5;
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo11030u();

    /* JADX INFO: renamed from: v */
    public abstract void mo11031v();

    /* JADX INFO: renamed from: w */
    public String m11032w(String name) {
        AbstractC6405j.m14278f(name, "name");
        List list = (List) this.f19915c;
        int iM15778h = AbstractC7333p.m15778h(list);
        if (iM15778h < 0) {
            return null;
        }
        int i11 = 0;
        while (true) {
            C7986j c7986j = (C7986j) list.get(i11);
            if (AbstractC12172v.m21687h(c7986j.f33891a, name, true)) {
                return c7986j.f33892b;
            }
            if (i11 == iM15778h) {
                return null;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: x */
    public abstract int[] mo11033x(int i11);

    /* JADX INFO: renamed from: y */
    public void m11034y() {
        m11014e();
        IntentFilter intentFilterMo11015f = mo11015f();
        if (intentFilterMo11015f.countActions() == 0) {
            return;
        }
        if (((C4626d) this.f19914b) == null) {
            this.f19914b = new C4626d(1, this);
        }
        ((LayoutInflaterFactory2C5937f0) this.f19915c).f26633L.registerReceiver((C4626d) this.f19914b, intentFilterMo11015f);
    }

    public /* synthetic */ AbstractC3726b(int i11, boolean z9) {
        this.f19913a = i11;
    }

    public AbstractC3726b(String content, List parameters) {
        this.f19913a = 6;
        AbstractC6405j.m14278f(content, "content");
        AbstractC6405j.m14278f(parameters, "parameters");
        this.f19914b = content;
        this.f19915c = parameters;
    }

    public AbstractC3726b(Context context) {
        this.f19913a = 8;
        this.f19914b = context;
    }

    public AbstractC3726b(int i11) {
        this.f19913a = i11;
        switch (i11) {
            case 2:
                this.f19914b = new C5061h(this);
                break;
            default:
                this.f19915c = new int[2];
                break;
        }
    }

    public AbstractC3726b(AbstractC8618d abstractC8618d, C8610b c8610b) {
        this.f19913a = 9;
        AbstractC12580pf.m22112i(abstractC8618d, "channel");
        this.f19914b = abstractC8618d;
        AbstractC12580pf.m22112i(c8610b, "callOptions");
        this.f19915c = c8610b;
    }

    public AbstractC3726b(LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0) {
        this.f19913a = 3;
        this.f19915c = layoutInflaterFactory2C5937f0;
    }
}

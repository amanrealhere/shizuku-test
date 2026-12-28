package p522w9;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p474u9.AbstractC10177l0;
import p474u9.C10099e;
import p474u9.C10165k;
import p476uc.C10367b;
import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;
import p476uc.InterfaceC10371f;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: w9.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11253q0 implements InterfaceC10370e {

    /* JADX INFO: renamed from: f */
    public static final Charset f44103f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final C10368c f44104g;

    /* JADX INFO: renamed from: h */
    public static final C10368c f44105h;

    /* JADX INFO: renamed from: i */
    public static final C11234p0 f44106i;

    /* JADX INFO: renamed from: a */
    public OutputStream f44107a;

    /* JADX INFO: renamed from: b */
    public final HashMap f44108b;

    /* JADX INFO: renamed from: c */
    public final HashMap f44109c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC10369d f44110d;

    /* JADX INFO: renamed from: e */
    public final C10165k f44111e = new C10165k(this, 1);

    static {
        EnumC11196n0 enumC11196n0 = EnumC11196n0.zza;
        f44104g = new C10368c("key", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(1, enumC11196n0))));
        f44105h = new C10368c("value", AbstractC8471a.m17559t(AbstractC10177l0.m19448n(InterfaceC11215o0.class, new C11158l0(2, enumC11196n0))));
        f44106i = new C11234p0(0);
    }

    public C11253q0(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, InterfaceC10369d interfaceC10369d) {
        this.f44107a = byteArrayOutputStream;
        this.f44108b = map;
        this.f44109c = map2;
        this.f44110d = interfaceC10369d;
    }

    /* JADX INFO: renamed from: f */
    public static int m20531f(C10368c c10368c) {
        InterfaceC11215o0 interfaceC11215o0 = (InterfaceC11215o0) c10368c.m19628b(InterfaceC11215o0.class);
        if (interfaceC11215o0 != null) {
            return ((C11158l0) interfaceC11215o0).f43986a;
        }
        throw new C10367b("Field has no @Protobuf config");
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: a */
    public final InterfaceC10370e mo19399a(C10368c c10368c, Object obj) {
        m20532c(c10368c, obj, true);
        return this;
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC10370e mo19400b(C10368c c10368c, long j11) throws IOException {
        m20534e(c10368c, j11, true);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m20532c(C10368c c10368c, Object obj, boolean z9) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z9 && charSequence.length() == 0) {
                return;
            }
            m20536h((m20531f(c10368c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f44103f);
            m20536h(bytes.length);
            this.f44107a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m20532c(c10368c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m20535g(f44106i, c10368c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z9 && dDoubleValue == 0.0d) {
                return;
            }
            m20536h((m20531f(c10368c) << 3) | 1);
            this.f44107a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z9 && fFloatValue == 0.0f) {
                return;
            }
            m20536h((m20531f(c10368c) << 3) | 5);
            this.f44107a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            m20534e(c10368c, ((Number) obj).longValue(), z9);
            return;
        }
        if (obj instanceof Boolean) {
            m20533d(c10368c, ((Boolean) obj).booleanValue() ? 1 : 0, z9);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z9 && bArr.length == 0) {
                return;
            }
            m20536h((m20531f(c10368c) << 3) | 2);
            m20536h(bArr.length);
            this.f44107a.write(bArr);
            return;
        }
        InterfaceC10369d interfaceC10369d = (InterfaceC10369d) this.f44108b.get(obj.getClass());
        if (interfaceC10369d != null) {
            m20535g(interfaceC10369d, c10368c, obj, z9);
            return;
        }
        InterfaceC10371f interfaceC10371f = (InterfaceC10371f) this.f44109c.get(obj.getClass());
        if (interfaceC10371f != null) {
            C10165k c10165k = this.f44111e;
            c10165k.f41229b = false;
            c10165k.f41231d = c10368c;
            c10165k.f41230c = z9;
            interfaceC10371f.mo17302a(obj, c10165k);
            return;
        }
        if (obj instanceof InterfaceC11177m0) {
            m20533d(c10368c, ((InterfaceC11177m0) obj).mo20381a(), true);
        } else if (obj instanceof Enum) {
            m20533d(c10368c, ((Enum) obj).ordinal(), true);
        } else {
            m20535g(this.f44110d, c10368c, obj, z9);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m20533d(C10368c c10368c, int i11, boolean z9) {
        if (z9 && i11 == 0) {
            return;
        }
        InterfaceC11215o0 interfaceC11215o0 = (InterfaceC11215o0) c10368c.m19628b(InterfaceC11215o0.class);
        if (interfaceC11215o0 == null) {
            throw new C10367b("Field has no @Protobuf config");
        }
        C11158l0 c11158l0 = (C11158l0) interfaceC11215o0;
        int i12 = c11158l0.f43986a;
        int iOrdinal = c11158l0.f43987b.ordinal();
        if (iOrdinal == 0) {
            m20536h(i12 << 3);
            m20536h(i11);
        } else if (iOrdinal == 1) {
            m20536h(i12 << 3);
            m20536h((i11 + i11) ^ (i11 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m20536h((i12 << 3) | 5);
            this.f44107a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i11).array());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m20534e(C10368c c10368c, long j11, boolean z9) throws IOException {
        if (z9 && j11 == 0) {
            return;
        }
        InterfaceC11215o0 interfaceC11215o0 = (InterfaceC11215o0) c10368c.m19628b(InterfaceC11215o0.class);
        if (interfaceC11215o0 == null) {
            throw new C10367b("Field has no @Protobuf config");
        }
        C11158l0 c11158l0 = (C11158l0) interfaceC11215o0;
        int i11 = c11158l0.f43986a;
        int iOrdinal = c11158l0.f43987b.ordinal();
        if (iOrdinal == 0) {
            m20536h(i11 << 3);
            m20537i(j11);
        } else if (iOrdinal == 1) {
            m20536h(i11 << 3);
            m20537i((j11 >> 63) ^ (j11 + j11));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m20536h((i11 << 3) | 1);
            this.f44107a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j11).array());
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m20535g(InterfaceC10369d interfaceC10369d, C10368c c10368c, Object obj, boolean z9) throws IOException {
        C10099e c10099e = new C10099e(2);
        c10099e.f41152b = 0L;
        try {
            OutputStream outputStream = this.f44107a;
            this.f44107a = c10099e;
            try {
                interfaceC10369d.mo17302a(obj, this);
                this.f44107a = outputStream;
                long j11 = c10099e.f41152b;
                c10099e.close();
                if (z9 && j11 == 0) {
                    return;
                }
                m20536h((m20531f(c10368c) << 3) | 2);
                m20537i(j11);
                interfaceC10369d.mo17302a(obj, this);
            } catch (Throwable th2) {
                this.f44107a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c10099e.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m20536h(int i11) throws IOException {
        while (true) {
            int i12 = i11 & 127;
            if ((i11 & (-128)) == 0) {
                this.f44107a.write(i12);
                return;
            } else {
                this.f44107a.write(i12 | 128);
                i11 >>>= 7;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m20537i(long j11) throws IOException {
        while (true) {
            int i11 = ((int) j11) & 127;
            if (((-128) & j11) == 0) {
                this.f44107a.write(i11);
                return;
            } else {
                this.f44107a.write(i11 | 128);
                j11 >>>= 7;
            }
        }
    }
}

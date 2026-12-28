package p578y9;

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

/* JADX INFO: renamed from: y9.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12404g0 implements InterfaceC10370e {

    /* JADX INFO: renamed from: f */
    public static final Charset f46682f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final C10368c f46683g;

    /* JADX INFO: renamed from: h */
    public static final C10368c f46684h;

    /* JADX INFO: renamed from: i */
    public static final C12386f0 f46685i;

    /* JADX INFO: renamed from: a */
    public OutputStream f46686a;

    /* JADX INFO: renamed from: b */
    public final HashMap f46687b;

    /* JADX INFO: renamed from: c */
    public final HashMap f46688c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC10369d f46689d;

    /* JADX INFO: renamed from: e */
    public final C10165k f46690e = new C10165k(this, 3);

    static {
        EnumC12350d0 enumC12350d0 = EnumC12350d0.zza;
        f46683g = new C10368c("key", AbstractC8471a.m17559t(AbstractC10177l0.m19450p(InterfaceC12368e0.class, new C12314b0(1, enumC12350d0))));
        f46684h = new C10368c("value", AbstractC8471a.m17559t(AbstractC10177l0.m19450p(InterfaceC12368e0.class, new C12314b0(2, enumC12350d0))));
        f46685i = new C12386f0(0);
    }

    public C12404g0(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, InterfaceC10369d interfaceC10369d) {
        this.f46686a = byteArrayOutputStream;
        this.f46687b = map;
        this.f46688c = map2;
        this.f46689d = interfaceC10369d;
    }

    /* JADX INFO: renamed from: f */
    public static int m21919f(C10368c c10368c) {
        InterfaceC12368e0 interfaceC12368e0 = (InterfaceC12368e0) c10368c.m19628b(InterfaceC12368e0.class);
        if (interfaceC12368e0 != null) {
            return ((C12314b0) interfaceC12368e0).f46622a;
        }
        throw new C10367b("Field has no @Protobuf config");
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: a */
    public final InterfaceC10370e mo19399a(C10368c c10368c, Object obj) {
        m21920c(c10368c, obj, true);
        return this;
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC10370e mo19400b(C10368c c10368c, long j11) throws IOException {
        m21922e(c10368c, j11, true);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m21920c(C10368c c10368c, Object obj, boolean z9) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z9 && charSequence.length() == 0) {
                return;
            }
            m21924h((m21919f(c10368c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f46682f);
            m21924h(bytes.length);
            this.f46686a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m21920c(c10368c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m21923g(f46685i, c10368c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z9 && dDoubleValue == 0.0d) {
                return;
            }
            m21924h((m21919f(c10368c) << 3) | 1);
            this.f46686a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z9 && fFloatValue == 0.0f) {
                return;
            }
            m21924h((m21919f(c10368c) << 3) | 5);
            this.f46686a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            m21922e(c10368c, ((Number) obj).longValue(), z9);
            return;
        }
        if (obj instanceof Boolean) {
            m21921d(c10368c, ((Boolean) obj).booleanValue() ? 1 : 0, z9);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z9 && bArr.length == 0) {
                return;
            }
            m21924h((m21919f(c10368c) << 3) | 2);
            m21924h(bArr.length);
            this.f46686a.write(bArr);
            return;
        }
        InterfaceC10369d interfaceC10369d = (InterfaceC10369d) this.f46687b.get(obj.getClass());
        if (interfaceC10369d != null) {
            m21923g(interfaceC10369d, c10368c, obj, z9);
            return;
        }
        InterfaceC10371f interfaceC10371f = (InterfaceC10371f) this.f46688c.get(obj.getClass());
        if (interfaceC10371f != null) {
            C10165k c10165k = this.f46690e;
            c10165k.f41229b = false;
            c10165k.f41231d = c10368c;
            c10165k.f41230c = z9;
            interfaceC10371f.mo17302a(obj, c10165k);
            return;
        }
        if (obj instanceof InterfaceC12332c0) {
            m21921d(c10368c, ((InterfaceC12332c0) obj).mo21860a(), true);
        } else if (obj instanceof Enum) {
            m21921d(c10368c, ((Enum) obj).ordinal(), true);
        } else {
            m21923g(this.f46689d, c10368c, obj, z9);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m21921d(C10368c c10368c, int i11, boolean z9) {
        if (z9 && i11 == 0) {
            return;
        }
        InterfaceC12368e0 interfaceC12368e0 = (InterfaceC12368e0) c10368c.m19628b(InterfaceC12368e0.class);
        if (interfaceC12368e0 == null) {
            throw new C10367b("Field has no @Protobuf config");
        }
        C12314b0 c12314b0 = (C12314b0) interfaceC12368e0;
        int i12 = c12314b0.f46622a;
        int iOrdinal = c12314b0.f46623b.ordinal();
        if (iOrdinal == 0) {
            m21924h(i12 << 3);
            m21924h(i11);
        } else if (iOrdinal == 1) {
            m21924h(i12 << 3);
            m21924h((i11 + i11) ^ (i11 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m21924h((i12 << 3) | 5);
            this.f46686a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i11).array());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m21922e(C10368c c10368c, long j11, boolean z9) throws IOException {
        if (z9 && j11 == 0) {
            return;
        }
        InterfaceC12368e0 interfaceC12368e0 = (InterfaceC12368e0) c10368c.m19628b(InterfaceC12368e0.class);
        if (interfaceC12368e0 == null) {
            throw new C10367b("Field has no @Protobuf config");
        }
        C12314b0 c12314b0 = (C12314b0) interfaceC12368e0;
        int i11 = c12314b0.f46622a;
        int iOrdinal = c12314b0.f46623b.ordinal();
        if (iOrdinal == 0) {
            m21924h(i11 << 3);
            m21925i(j11);
        } else if (iOrdinal == 1) {
            m21924h(i11 << 3);
            m21925i((j11 >> 63) ^ (j11 + j11));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m21924h((i11 << 3) | 1);
            this.f46686a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j11).array());
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m21923g(InterfaceC10369d interfaceC10369d, C10368c c10368c, Object obj, boolean z9) throws IOException {
        C10099e c10099e = new C10099e(4);
        c10099e.f41152b = 0L;
        try {
            OutputStream outputStream = this.f46686a;
            this.f46686a = c10099e;
            try {
                interfaceC10369d.mo17302a(obj, this);
                this.f46686a = outputStream;
                long j11 = c10099e.f41152b;
                c10099e.close();
                if (z9 && j11 == 0) {
                    return;
                }
                m21924h((m21919f(c10368c) << 3) | 2);
                m21925i(j11);
                interfaceC10369d.mo17302a(obj, this);
            } catch (Throwable th2) {
                this.f46686a = outputStream;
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
    public final void m21924h(int i11) throws IOException {
        while (true) {
            int i12 = i11 & 127;
            if ((i11 & (-128)) == 0) {
                this.f46686a.write(i12);
                return;
            } else {
                this.f46686a.write(i12 | 128);
                i11 >>>= 7;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m21925i(long j11) throws IOException {
        while (true) {
            int i11 = ((int) j11) & 127;
            if (((-128) & j11) == 0) {
                this.f46686a.write(i11);
                return;
            } else {
                this.f46686a.write(i11 | 128);
                j11 >>>= 7;
            }
        }
    }
}

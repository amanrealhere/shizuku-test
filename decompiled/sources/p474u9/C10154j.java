package p474u9;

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
import p476uc.C10367b;
import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;
import p476uc.InterfaceC10371f;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: u9.j */
/* JADX INFO: loaded from: classes.dex */
public final class C10154j implements InterfaceC10370e {

    /* JADX INFO: renamed from: f */
    public static final Charset f41214f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    public static final C10368c f41215g;

    /* JADX INFO: renamed from: h */
    public static final C10368c f41216h;

    /* JADX INFO: renamed from: i */
    public static final C10143i f41217i;

    /* JADX INFO: renamed from: a */
    public OutputStream f41218a;

    /* JADX INFO: renamed from: b */
    public final HashMap f41219b;

    /* JADX INFO: renamed from: c */
    public final HashMap f41220c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC10369d f41221d;

    /* JADX INFO: renamed from: e */
    public final C10165k f41222e = new C10165k(this, 0);

    static {
        EnumC10121g enumC10121g = EnumC10121g.zza;
        C10088d c10088d = new C10088d(1, enumC10121g);
        HashMap map = new HashMap();
        map.put(InterfaceC10132h.class, c10088d);
        f41215g = new C10368c("key", AbstractC8471a.m17559t(map));
        C10088d c10088d2 = new C10088d(2, enumC10121g);
        HashMap map2 = new HashMap();
        map2.put(InterfaceC10132h.class, c10088d2);
        f41216h = new C10368c("value", AbstractC8471a.m17559t(map2));
        f41217i = C10143i.f41203b;
    }

    public C10154j(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, InterfaceC10369d interfaceC10369d) {
        this.f41218a = byteArrayOutputStream;
        this.f41219b = map;
        this.f41220c = map2;
        this.f41221d = interfaceC10369d;
    }

    /* JADX INFO: renamed from: f */
    public static int m19398f(C10368c c10368c) {
        InterfaceC10132h interfaceC10132h = (InterfaceC10132h) c10368c.m19628b(InterfaceC10132h.class);
        if (interfaceC10132h != null) {
            return ((C10088d) interfaceC10132h).f41142a;
        }
        throw new C10367b("Field has no @Protobuf config");
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: a */
    public final InterfaceC10370e mo19399a(C10368c c10368c, Object obj) {
        m19401c(c10368c, obj, true);
        return this;
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC10370e mo19400b(C10368c c10368c, long j11) throws IOException {
        m19403e(c10368c, j11, true);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final void m19401c(C10368c c10368c, Object obj, boolean z9) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z9 && charSequence.length() == 0) {
                return;
            }
            m19405h((m19398f(c10368c) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f41214f);
            m19405h(bytes.length);
            this.f41218a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                m19401c(c10368c, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m19404g(f41217i, c10368c, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z9 && dDoubleValue == 0.0d) {
                return;
            }
            m19405h((m19398f(c10368c) << 3) | 1);
            this.f41218a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z9 && fFloatValue == 0.0f) {
                return;
            }
            m19405h((m19398f(c10368c) << 3) | 5);
            this.f41218a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            m19403e(c10368c, ((Number) obj).longValue(), z9);
            return;
        }
        if (obj instanceof Boolean) {
            m19402d(c10368c, ((Boolean) obj).booleanValue() ? 1 : 0, z9);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z9 && bArr.length == 0) {
                return;
            }
            m19405h((m19398f(c10368c) << 3) | 2);
            m19405h(bArr.length);
            this.f41218a.write(bArr);
            return;
        }
        InterfaceC10369d interfaceC10369d = (InterfaceC10369d) this.f41219b.get(obj.getClass());
        if (interfaceC10369d != null) {
            m19404g(interfaceC10369d, c10368c, obj, z9);
            return;
        }
        InterfaceC10371f interfaceC10371f = (InterfaceC10371f) this.f41220c.get(obj.getClass());
        if (interfaceC10371f != null) {
            C10165k c10165k = this.f41222e;
            c10165k.f41229b = false;
            c10165k.f41231d = c10368c;
            c10165k.f41230c = z9;
            interfaceC10371f.mo17302a(obj, c10165k);
            return;
        }
        if (obj instanceof InterfaceC10110f) {
            m19402d(c10368c, ((InterfaceC10110f) obj).mo19352a(), true);
        } else if (obj instanceof Enum) {
            m19402d(c10368c, ((Enum) obj).ordinal(), true);
        } else {
            m19404g(this.f41221d, c10368c, obj, z9);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m19402d(C10368c c10368c, int i11, boolean z9) {
        if (z9 && i11 == 0) {
            return;
        }
        InterfaceC10132h interfaceC10132h = (InterfaceC10132h) c10368c.m19628b(InterfaceC10132h.class);
        if (interfaceC10132h == null) {
            throw new C10367b("Field has no @Protobuf config");
        }
        C10088d c10088d = (C10088d) interfaceC10132h;
        int i12 = c10088d.f41142a;
        int iOrdinal = c10088d.f41143b.ordinal();
        if (iOrdinal == 0) {
            m19405h(i12 << 3);
            m19405h(i11);
        } else if (iOrdinal == 1) {
            m19405h(i12 << 3);
            m19405h((i11 + i11) ^ (i11 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m19405h((i12 << 3) | 5);
            this.f41218a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i11).array());
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m19403e(C10368c c10368c, long j11, boolean z9) throws IOException {
        if (z9 && j11 == 0) {
            return;
        }
        InterfaceC10132h interfaceC10132h = (InterfaceC10132h) c10368c.m19628b(InterfaceC10132h.class);
        if (interfaceC10132h == null) {
            throw new C10367b("Field has no @Protobuf config");
        }
        C10088d c10088d = (C10088d) interfaceC10132h;
        int i11 = c10088d.f41142a;
        int iOrdinal = c10088d.f41143b.ordinal();
        if (iOrdinal == 0) {
            m19405h(i11 << 3);
            m19406i(j11);
        } else if (iOrdinal == 1) {
            m19405h(i11 << 3);
            m19406i((j11 >> 63) ^ (j11 + j11));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            m19405h((i11 << 3) | 1);
            this.f41218a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j11).array());
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m19404g(InterfaceC10369d interfaceC10369d, C10368c c10368c, Object obj, boolean z9) throws IOException {
        C10099e c10099e = new C10099e(0);
        c10099e.f41152b = 0L;
        try {
            OutputStream outputStream = this.f41218a;
            this.f41218a = c10099e;
            try {
                interfaceC10369d.mo17302a(obj, this);
                this.f41218a = outputStream;
                long j11 = c10099e.f41152b;
                c10099e.close();
                if (z9 && j11 == 0) {
                    return;
                }
                m19405h((m19398f(c10368c) << 3) | 2);
                m19406i(j11);
                interfaceC10369d.mo17302a(obj, this);
            } catch (Throwable th2) {
                this.f41218a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                c10099e.close();
            } catch (Throwable th4) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                } catch (Exception unused) {
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m19405h(int i11) throws IOException {
        while ((i11 & (-128)) != 0) {
            this.f41218a.write((i11 & 127) | 128);
            i11 >>>= 7;
        }
        this.f41218a.write(i11 & 127);
    }

    /* JADX INFO: renamed from: i */
    public final void m19406i(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            this.f41218a.write((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        this.f41218a.write(((int) j11) & 127);
    }
}

package p524wc;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p476uc.C10367b;
import p476uc.C10368c;
import p476uc.InterfaceC10369d;
import p476uc.InterfaceC10370e;
import p476uc.InterfaceC10371f;
import p476uc.InterfaceC10372g;

/* JADX INFO: renamed from: wc.e */
/* JADX INFO: loaded from: classes.dex */
public final class C11440e implements InterfaceC10370e, InterfaceC10372g {

    /* JADX INFO: renamed from: a */
    public final boolean f44351a = true;

    /* JADX INFO: renamed from: b */
    public final JsonWriter f44352b;

    /* JADX INFO: renamed from: c */
    public final Map f44353c;

    /* JADX INFO: renamed from: d */
    public final Map f44354d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC10369d f44355e;

    /* JADX INFO: renamed from: f */
    public final boolean f44356f;

    public C11440e(Writer writer, Map map, Map map2, InterfaceC10369d interfaceC10369d, boolean z9) {
        this.f44352b = new JsonWriter(writer);
        this.f44353c = map;
        this.f44354d = map2;
        this.f44355e = interfaceC10369d;
        this.f44356f = z9;
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: a */
    public final InterfaceC10370e mo19399a(C10368c c10368c, Object obj) throws IOException {
        m20696f(obj, c10368c.f41542a);
        return this;
    }

    @Override // p476uc.InterfaceC10370e
    /* JADX INFO: renamed from: b */
    public final InterfaceC10370e mo19400b(C10368c c10368c, long j11) throws IOException {
        String str = c10368c.f41542a;
        m20697g();
        JsonWriter jsonWriter = this.f44352b;
        jsonWriter.name(str);
        m20697g();
        jsonWriter.value(j11);
        return this;
    }

    @Override // p476uc.InterfaceC10372g
    /* JADX INFO: renamed from: c */
    public final InterfaceC10372g mo19417c(String str) throws IOException {
        m20697g();
        this.f44352b.value(str);
        return this;
    }

    @Override // p476uc.InterfaceC10372g
    /* JADX INFO: renamed from: d */
    public final InterfaceC10372g mo19418d(boolean z9) throws IOException {
        m20697g();
        this.f44352b.value(z9);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C11440e m20695e(Object obj) {
        JsonWriter jsonWriter = this.f44352b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m20695e(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m20696f(entry.getValue(), (String) key);
                    } catch (ClassCastException e2) {
                        throw new C10367b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e2);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            InterfaceC10369d interfaceC10369d = (InterfaceC10369d) this.f44353c.get(obj.getClass());
            if (interfaceC10369d != null) {
                jsonWriter.beginObject();
                interfaceC10369d.mo17302a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            InterfaceC10371f interfaceC10371f = (InterfaceC10371f) this.f44354d.get(obj.getClass());
            if (interfaceC10371f != null) {
                interfaceC10371f.mo17302a(obj, this);
                return this;
            }
            if (obj instanceof Enum) {
                String strName = ((Enum) obj).name();
                m20697g();
                jsonWriter.value(strName);
                return this;
            }
            jsonWriter.beginObject();
            this.f44355e.mo17302a(obj, this);
            jsonWriter.endObject();
            return this;
        }
        if (obj instanceof byte[]) {
            m20697g();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i11 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i11 < length) {
                jsonWriter.value(iArr[i11]);
                i11++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i11 < length2) {
                long j11 = jArr[i11];
                m20697g();
                jsonWriter.value(j11);
                i11++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i11 < length3) {
                jsonWriter.value(dArr[i11]);
                i11++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i11 < length4) {
                jsonWriter.value(zArr[i11]);
                i11++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i11 < length5) {
                m20695e(numberArr[i11]);
                i11++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i11 < length6) {
                m20695e(objArr[i11]);
                i11++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C11440e m20696f(Object obj, String str) throws IOException {
        boolean z9 = this.f44356f;
        JsonWriter jsonWriter = this.f44352b;
        if (z9) {
            if (obj == null) {
                return this;
            }
            m20697g();
            jsonWriter.name(str);
            m20695e(obj);
            return this;
        }
        m20697g();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        m20695e(obj);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final void m20697g() {
        if (!this.f44351a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}

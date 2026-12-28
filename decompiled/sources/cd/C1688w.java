package cd;

import com.google.gson.JsonElement;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import p193hd.C5414c;
import p610zc.C13109m;
import p610zc.C13112p;
import p610zc.C13113q;
import p610zc.C13115s;
import p610zc.EnumC13122z;

/* JADX INFO: renamed from: cd.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1688w extends C5414c {

    /* JADX INFO: renamed from: j2 */
    public static final C1686v f6707j2 = new C1686v();

    /* JADX INFO: renamed from: k2 */
    public static final C13115s f6708k2 = new C13115s("closed");

    /* JADX INFO: renamed from: V1 */
    public final ArrayList f6709V1;

    /* JADX INFO: renamed from: h2 */
    public String f6710h2;

    /* JADX INFO: renamed from: i2 */
    public JsonElement f6711i2;

    public C1688w() {
        super(f6707j2);
        this.f6709V1 = new ArrayList();
        this.f6711i2 = C13112p.f48317a;
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: J */
    public final void mo3523J(double d11) {
        if (this.f25095H == EnumC13122z.LENIENT || (!Double.isNaN(d11) && !Double.isInfinite(d11))) {
            m3530a0(new C13115s(Double.valueOf(d11)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d11);
        }
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: L */
    public final void mo3524L(long j11) {
        m3530a0(new C13115s(Long.valueOf(j11)));
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: M */
    public final void mo3525M(Boolean bool) {
        if (bool == null) {
            m3530a0(C13112p.f48317a);
        } else {
            m3530a0(new C13115s(bool));
        }
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: P */
    public final void mo3526P(Number number) {
        if (number == null) {
            m3530a0(C13112p.f48317a);
            return;
        }
        if (this.f25095H != EnumC13122z.LENIENT) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m3530a0(new C13115s(number));
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: T */
    public final void mo3527T(String str) {
        if (str == null) {
            m3530a0(C13112p.f48317a);
        } else {
            m3530a0(new C13115s(str));
        }
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: U */
    public final void mo3528U(boolean z9) {
        m3530a0(new C13115s(Boolean.valueOf(z9)));
    }

    /* JADX INFO: renamed from: X */
    public final JsonElement m3529X() {
        return (JsonElement) AbstractC2834b.m8491h(1, this.f6709V1);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m3530a0(JsonElement jsonElement) {
        if (this.f6710h2 != null) {
            if (!(jsonElement instanceof C13112p) || this.f25098Q) {
                ((C13113q) m3529X()).m22590v(this.f6710h2, jsonElement);
            }
            this.f6710h2 = null;
            return;
        }
        if (this.f6709V1.isEmpty()) {
            this.f6711i2 = jsonElement;
            return;
        }
        JsonElement jsonElementM3529X = m3529X();
        if (!(jsonElementM3529X instanceof C13109m)) {
            throw new IllegalStateException();
        }
        ((C13109m) jsonElementM3529X).m22584v(jsonElement);
    }

    @Override // p193hd.C5414c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.f6709V1;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(f6708k2);
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: d */
    public final void mo3531d() {
        C13109m c13109m = new C13109m();
        m3530a0(c13109m);
        this.f6709V1.add(c13109m);
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: e */
    public final void mo3532e() {
        C13113q c13113q = new C13113q();
        m3530a0(c13113q);
        this.f6709V1.add(c13113q);
    }

    @Override // p193hd.C5414c, java.io.Flushable
    public final void flush() {
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: j */
    public final void mo3533j() {
        ArrayList arrayList = this.f6709V1;
        if (arrayList.isEmpty() || this.f6710h2 != null) {
            throw new IllegalStateException();
        }
        if (!(m3529X() instanceof C13109m)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: l */
    public final void mo3534l() {
        ArrayList arrayList = this.f6709V1;
        if (arrayList.isEmpty() || this.f6710h2 != null) {
            throw new IllegalStateException();
        }
        if (!(m3529X() instanceof C13113q)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: r */
    public final void mo3535r(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f6709V1.isEmpty() || this.f6710h2 != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if (!(m3529X() instanceof C13113q)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f6710h2 = str;
    }

    @Override // p193hd.C5414c
    /* JADX INFO: renamed from: t */
    public final C5414c mo3536t() {
        m3530a0(C13112p.f48317a);
        return this;
    }
}

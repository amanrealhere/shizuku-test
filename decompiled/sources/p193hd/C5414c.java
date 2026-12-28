package p193hd;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import p610zc.C13105i;
import p610zc.EnumC13122z;

/* JADX INFO: renamed from: hd.c */
/* JADX INFO: loaded from: classes.dex */
public class C5414c implements Closeable, Flushable {

    /* JADX INFO: renamed from: X */
    public static final Pattern f25092X = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: Y */
    public static final String[] f25093Y = new String[128];

    /* JADX INFO: renamed from: Z */
    public static final String[] f25094Z;

    /* JADX INFO: renamed from: H */
    public EnumC13122z f25095H;

    /* JADX INFO: renamed from: L */
    public boolean f25096L;

    /* JADX INFO: renamed from: M */
    public String f25097M;

    /* JADX INFO: renamed from: Q */
    public boolean f25098Q;

    /* JADX INFO: renamed from: a */
    public final Writer f25099a;

    /* JADX INFO: renamed from: b */
    public int[] f25100b;

    /* JADX INFO: renamed from: c */
    public int f25101c;

    /* JADX INFO: renamed from: d */
    public C13105i f25102d;

    /* JADX INFO: renamed from: e */
    public String f25103e;

    /* JADX INFO: renamed from: f */
    public String f25104f;

    /* JADX INFO: renamed from: s */
    public boolean f25105s;

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            f25093Y[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = f25093Y;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f25094Z = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C5414c(Writer writer) {
        int[] iArr = new int[32];
        this.f25100b = iArr;
        this.f25101c = 0;
        if (iArr.length == 0) {
            this.f25100b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f25100b;
        int i11 = this.f25101c;
        this.f25101c = i11 + 1;
        iArr2[i11] = 6;
        this.f25095H = EnumC13122z.LEGACY_STRICT;
        this.f25098Q = true;
        Objects.requireNonNull(writer, "out == null");
        this.f25099a = writer;
        m12958y(C13105i.f48274d);
    }

    /* JADX INFO: renamed from: D */
    public final void m12951D(EnumC13122z enumC13122z) {
        Objects.requireNonNull(enumC13122z);
        this.f25095H = enumC13122z;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    /* JADX INFO: renamed from: F */
    public final void m12952F(String str) throws IOException {
        String str2;
        String[] strArr = this.f25096L ? f25094Z : f25093Y;
        Writer writer = this.f25099a;
        writer.write(34);
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i11 < i12) {
                        writer.write(str, i11, i12 - i11);
                    }
                    writer.write(str2);
                    i11 = i12 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i11 < i12) {
                    writer.write(str, i11, i12 - i11);
                }
                writer.write(str2);
                i11 = i12 + 1;
            }
        }
        if (i11 < length) {
            writer.write(str, i11, length - i11);
        }
        writer.write(34);
    }

    /* JADX INFO: renamed from: J */
    public void mo3523J(double d11) throws IOException {
        m12953W();
        if (this.f25095H == EnumC13122z.LENIENT || !(Double.isNaN(d11) || Double.isInfinite(d11))) {
            m12954a();
            this.f25099a.append((CharSequence) Double.toString(d11));
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d11);
        }
    }

    /* JADX INFO: renamed from: L */
    public void mo3524L(long j11) throws IOException {
        m12953W();
        m12954a();
        this.f25099a.write(Long.toString(j11));
    }

    /* JADX INFO: renamed from: M */
    public void mo3525M(Boolean bool) throws IOException {
        if (bool == null) {
            mo3536t();
            return;
        }
        m12953W();
        m12954a();
        this.f25099a.write(bool.booleanValue() ? "true" : "false");
    }

    /* JADX INFO: renamed from: P */
    public void mo3526P(Number number) throws IOException {
        if (number == null) {
            mo3536t();
            return;
        }
        m12953W();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.f25095H != EnumC13122z.LENIENT) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
                }
            } else if (cls != Float.class && cls != Double.class && !f25092X.matcher(string).matches()) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + string);
            }
        }
        m12954a();
        this.f25099a.append((CharSequence) string);
    }

    /* JADX INFO: renamed from: T */
    public void mo3527T(String str) throws IOException {
        if (str == null) {
            mo3536t();
            return;
        }
        m12953W();
        m12954a();
        m12952F(str);
    }

    /* JADX INFO: renamed from: U */
    public void mo3528U(boolean z9) throws IOException {
        m12953W();
        m12954a();
        this.f25099a.write(z9 ? "true" : "false");
    }

    /* JADX INFO: renamed from: W */
    public final void m12953W() throws IOException {
        if (this.f25097M != null) {
            int iM12957x = m12957x();
            if (iM12957x == 5) {
                this.f25099a.write(this.f25104f);
            } else if (iM12957x != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            m12956s();
            this.f25100b[this.f25101c - 1] = 4;
            m12952F(this.f25097M);
            this.f25097M = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12954a() throws IOException {
        int iM12957x = m12957x();
        if (iM12957x == 1) {
            this.f25100b[this.f25101c - 1] = 2;
            m12956s();
            return;
        }
        Writer writer = this.f25099a;
        if (iM12957x == 2) {
            writer.append((CharSequence) this.f25104f);
            m12956s();
        } else {
            if (iM12957x == 4) {
                writer.append((CharSequence) this.f25103e);
                this.f25100b[this.f25101c - 1] = 5;
                return;
            }
            if (iM12957x != 6) {
                if (iM12957x != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.f25095H != EnumC13122z.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            this.f25100b[this.f25101c - 1] = 7;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25099a.close();
        int i11 = this.f25101c;
        if (i11 > 1 || (i11 == 1 && this.f25100b[i11 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f25101c = 0;
    }

    /* JADX INFO: renamed from: d */
    public void mo3531d() throws IOException {
        m12953W();
        m12954a();
        int i11 = this.f25101c;
        int[] iArr = this.f25100b;
        if (i11 == iArr.length) {
            this.f25100b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f25100b;
        int i12 = this.f25101c;
        this.f25101c = i12 + 1;
        iArr2[i12] = 1;
        this.f25099a.write(91);
    }

    /* JADX INFO: renamed from: e */
    public void mo3532e() throws IOException {
        m12953W();
        m12954a();
        int i11 = this.f25101c;
        int[] iArr = this.f25100b;
        if (i11 == iArr.length) {
            this.f25100b = Arrays.copyOf(iArr, i11 * 2);
        }
        int[] iArr2 = this.f25100b;
        int i12 = this.f25101c;
        this.f25101c = i12 + 1;
        iArr2[i12] = 3;
        this.f25099a.write(123);
    }

    public void flush() throws IOException {
        if (this.f25101c == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.f25099a.flush();
    }

    /* JADX INFO: renamed from: h */
    public final void m12955h(int i11, int i12, char c11) throws IOException {
        int iM12957x = m12957x();
        if (iM12957x != i12 && iM12957x != i11) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.f25097M != null) {
            throw new IllegalStateException("Dangling name: " + this.f25097M);
        }
        this.f25101c--;
        if (iM12957x == i12) {
            m12956s();
        }
        this.f25099a.write(c11);
    }

    /* JADX INFO: renamed from: j */
    public void mo3533j() throws IOException {
        m12955h(1, 2, ']');
    }

    /* JADX INFO: renamed from: l */
    public void mo3534l() throws IOException {
        m12955h(3, 5, '}');
    }

    /* JADX INFO: renamed from: r */
    public void mo3535r(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f25097M != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iM12957x = m12957x();
        if (iM12957x != 3 && iM12957x != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.f25097M = str;
    }

    /* JADX INFO: renamed from: s */
    public final void m12956s() throws IOException {
        if (this.f25105s) {
            return;
        }
        String str = this.f25102d.f48276a;
        Writer writer = this.f25099a;
        writer.write(str);
        int i11 = this.f25101c;
        for (int i12 = 1; i12 < i11; i12++) {
            writer.write(this.f25102d.f48277b);
        }
    }

    /* JADX INFO: renamed from: t */
    public C5414c mo3536t() throws IOException {
        if (this.f25097M != null) {
            if (!this.f25098Q) {
                this.f25097M = null;
                return this;
            }
            m12953W();
        }
        m12954a();
        this.f25099a.write("null");
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final int m12957x() {
        int i11 = this.f25101c;
        if (i11 != 0) {
            return this.f25100b[i11 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX INFO: renamed from: y */
    public final void m12958y(C13105i c13105i) {
        Objects.requireNonNull(c13105i);
        this.f25102d = c13105i;
        this.f25104f = ",";
        if (c13105i.f48278c) {
            this.f25103e = ": ";
            if (c13105i.f48276a.isEmpty()) {
                this.f25104f = ArcCommonLog.TAG_COMMA;
            }
        } else {
            this.f25103e = ":";
        }
        this.f25105s = this.f25102d.f48276a.isEmpty() && this.f25102d.f48277b.isEmpty();
    }
}

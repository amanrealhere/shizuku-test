package androidx.fragment.app;

import android.util.Log;
import bd.C1123s;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.fragment.app.a2 */
/* JADX INFO: loaded from: classes.dex */
public final class C0422a2 extends Writer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1799a;

    /* JADX INFO: renamed from: b */
    public final Object f1800b;

    /* JADX INFO: renamed from: c */
    public final CharSequence f1801c;

    public C0422a2(int i11) {
        this.f1799a = i11;
        switch (i11) {
            case 1:
                this.f1801c = new StringBuilder(128);
                this.f1800b = "FragmentManager";
                break;
            default:
                this.f1801c = new StringBuilder(128);
                this.f1800b = "FragmentManager";
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1262a() {
        switch (this.f1799a) {
            case 0:
                StringBuilder sb2 = (StringBuilder) this.f1801c;
                if (sb2.length() > 0) {
                    Log.d((String) this.f1800b, sb2.toString());
                    sb2.delete(0, sb2.length());
                }
                break;
            default:
                StringBuilder sb3 = (StringBuilder) this.f1801c;
                if (sb3.length() > 0) {
                    Log.d((String) this.f1800b, sb3.toString());
                    sb3.delete(0, sb3.length());
                }
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        switch (this.f1799a) {
            case 2:
                ((Appendable) this.f1800b).append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f1799a) {
            case 0:
                m1262a();
                break;
            case 1:
                m1262a();
                break;
            default:
                Appendable appendable = (Appendable) this.f1800b;
                if (appendable instanceof Closeable) {
                    ((Closeable) appendable).close();
                }
                break;
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f1799a) {
            case 0:
                m1262a();
                break;
            case 1:
                m1262a();
                break;
            default:
                Appendable appendable = (Appendable) this.f1800b;
                if (appendable instanceof Flushable) {
                    ((Flushable) appendable).flush();
                }
                break;
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i11, int i12) throws IOException {
        switch (this.f1799a) {
            case 0:
                for (int i13 = 0; i13 < i12; i13++) {
                    char c11 = cArr[i11 + i13];
                    if (c11 == '\n') {
                        m1262a();
                    } else {
                        ((StringBuilder) this.f1801c).append(c11);
                    }
                }
                break;
            case 1:
                for (int i14 = 0; i14 < i12; i14++) {
                    char c12 = cArr[i11 + i14];
                    if (c12 == '\n') {
                        m1262a();
                    } else {
                        ((StringBuilder) this.f1801c).append(c12);
                    }
                }
                break;
            default:
                C1123s c1123s = (C1123s) this.f1801c;
                c1123s.f4983a = cArr;
                c1123s.f4984b = null;
                ((Appendable) this.f1800b).append(c1123s, i11, i12 + i11);
                break;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence) throws IOException {
        switch (this.f1799a) {
            case 2:
                ((Appendable) this.f1800b).append(charSequence);
                return this;
            default:
                return super.append(charSequence);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i11, int i12) throws IOException {
        switch (this.f1799a) {
            case 2:
                ((Appendable) this.f1800b).append(charSequence, i11, i12);
                return this;
            default:
                return super.append(charSequence, i11, i12);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i11, int i12) throws IOException {
        switch (this.f1799a) {
            case 2:
                ((Appendable) this.f1800b).append(charSequence, i11, i12);
                return this;
            default:
                return super.append(charSequence, i11, i12);
        }
    }

    public C0422a2(Appendable appendable) {
        this.f1799a = 2;
        this.f1801c = new C1123s();
        this.f1800b = appendable;
    }

    @Override // java.io.Writer
    public void write(int i11) throws IOException {
        switch (this.f1799a) {
            case 2:
                ((Appendable) this.f1800b).append((char) i11);
                break;
            default:
                super.write(i11);
                break;
        }
    }

    @Override // java.io.Writer
    public void write(String str, int i11, int i12) throws IOException {
        switch (this.f1799a) {
            case 2:
                Objects.requireNonNull(str);
                ((Appendable) this.f1800b).append(str, i11, i12 + i11);
                break;
            default:
                super.write(str, i11, i12);
                break;
        }
    }
}

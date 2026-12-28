package a20;

import b50.AbstractC1064d;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;
import kotlin.jvm.internal.AbstractC6405j;
import l00.C6515z;
import p227iz.C5906g;
import p430rr.C9039j3;
import x00.C11592b;

/* JADX INFO: renamed from: a20.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0072c extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f159a;

    /* JADX INFO: renamed from: b */
    public Object f160b;

    /* JADX INFO: renamed from: a */
    private final void m142a() {
    }

    /* JADX INFO: renamed from: d */
    private final void m143d() {
    }

    /* JADX INFO: renamed from: e */
    private final void m144e() {
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        switch (this.f159a) {
            case 1:
            case 2:
                break;
            default:
                super.close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        switch (this.f159a) {
            case 1:
                break;
            case 2:
                ((FileOutputStream) this.f160b).flush();
                break;
            default:
                super.flush();
                break;
        }
    }

    public String toString() {
        switch (this.f159a) {
            case 1:
                return ((C5906g) this.f160b) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i11) throws IOException {
        switch (this.f159a) {
            case 0:
                try {
                    ((Signature) this.f160b).update((byte) i11);
                    return;
                } catch (SignatureException e2) {
                    throw AbstractC1064d.m2620H(e2, e2.getMessage());
                }
            case 1:
                ((C5906g) this.f160b).m13524a0(i11);
                return;
            case 2:
                ((FileOutputStream) this.f160b).write(i11);
                return;
            case 3:
                write(new byte[]{(byte) i11}, 0, 1);
                return;
            case 4:
                ((C6515z) this.f160b).mo11226d((byte) i11);
                return;
            default:
                ((C11592b) this.f160b).mo310d((byte) i11);
                return;
        }
    }

    public /* synthetic */ C0072c(int i11, Object obj) {
        this.f159a = i11;
        this.f160b = obj;
    }

    public /* synthetic */ C0072c(Object obj, int i11, boolean z9) {
        this.f159a = i11;
        this.f160b = obj;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] data, int i11, int i12) throws IOException {
        switch (this.f159a) {
            case 0:
                try {
                    ((Signature) this.f160b).update(data, i11, i12);
                    return;
                } catch (SignatureException e2) {
                    throw AbstractC1064d.m2620H(e2, e2.getMessage());
                }
            case 1:
                AbstractC6405j.m14278f(data, "data");
                ((C5906g) this.f160b).write(data, i11, i12);
                return;
            case 2:
                AbstractC6405j.m14278f(data, "bytes");
                ((FileOutputStream) this.f160b).write(data, i11, i12);
                return;
            case 3:
                ((C9039j3) this.f160b).m18373e(i11, i12, data);
                return;
            case 4:
                ((C6515z) this.f160b).mo11227e(i11, i12, data);
                return;
            default:
                ((C11592b) this.f160b).mo311e(i11, i12, data);
                return;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] b9) throws IOException {
        switch (this.f159a) {
            case 0:
                try {
                    ((Signature) this.f160b).update(b9);
                    return;
                } catch (SignatureException e2) {
                    throw AbstractC1064d.m2620H(e2, e2.getMessage());
                }
            case 1:
            default:
                super.write(b9);
                return;
            case 2:
                AbstractC6405j.m14278f(b9, "b");
                ((FileOutputStream) this.f160b).write(b9);
                return;
        }
    }
}

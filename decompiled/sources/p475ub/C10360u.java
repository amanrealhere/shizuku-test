package p475ub;

import java.io.ByteArrayOutputStream;
import java.text.NumberFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: ub.u */
/* JADX INFO: loaded from: classes.dex */
public final class C10360u extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: a */
    public int f41532a;

    /* JADX INFO: renamed from: b */
    public final int f41533b;

    /* JADX INFO: renamed from: c */
    public boolean f41534c;

    /* JADX INFO: renamed from: d */
    public final Level f41535d;

    /* JADX INFO: renamed from: e */
    public final Logger f41536e;

    public C10360u(Logger logger, int i11) {
        Level level = Level.CONFIG;
        logger.getClass();
        this.f41536e = logger;
        level.getClass();
        this.f41535d = level;
        AbstractC12580pf.m22107d(i11 >= 0);
        this.f41533b = i11;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!this.f41534c) {
                if (this.f41532a != 0) {
                    StringBuilder sb2 = new StringBuilder("Total: ");
                    int i11 = this.f41532a;
                    if (i11 == 1) {
                        sb2.append("1 byte");
                    } else {
                        sb2.append(NumberFormat.getInstance().format(i11));
                        sb2.append(" bytes");
                    }
                    int i12 = ((ByteArrayOutputStream) this).count;
                    if (i12 != 0 && i12 < this.f41532a) {
                        sb2.append(" (logging first ");
                        int i13 = ((ByteArrayOutputStream) this).count;
                        if (i13 == 1) {
                            sb2.append("1 byte");
                        } else {
                            sb2.append(NumberFormat.getInstance().format(i13));
                            sb2.append(" bytes");
                        }
                        sb2.append(")");
                    }
                    this.f41536e.config(sb2.toString());
                    if (((ByteArrayOutputStream) this).count != 0) {
                        this.f41536e.log(this.f41535d, toString("UTF-8").replaceAll("[\\x00-\\x09\\x0B\\x0C\\x0E-\\x1F\\x7F]", " "));
                    }
                }
                this.f41534c = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i11) {
        AbstractC12580pf.m22107d(!this.f41534c);
        this.f41532a++;
        if (((ByteArrayOutputStream) this).count < this.f41533b) {
            super.write(i11);
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i11, int i12) {
        AbstractC12580pf.m22107d(!this.f41534c);
        this.f41532a += i12;
        int i13 = ((ByteArrayOutputStream) this).count;
        int i14 = this.f41533b;
        if (i13 < i14) {
            int i15 = i13 + i12;
            if (i15 > i14) {
                i12 += i14 - i15;
            }
            super.write(bArr, i11, i12);
        }
    }
}

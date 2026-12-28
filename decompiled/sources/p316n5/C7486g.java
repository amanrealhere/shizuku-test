package p316n5;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: renamed from: n5.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7486g {

    /* JADX INFO: renamed from: a */
    public final int f31322a;

    /* JADX INFO: renamed from: b */
    public final int f31323b;

    /* JADX INFO: renamed from: c */
    public final long f31324c;

    /* JADX INFO: renamed from: d */
    public final long f31325d;

    public C7486g(long j11, long j12, int i11, int i12) {
        this.f31322a = i11;
        this.f31323b = i12;
        this.f31324c = j11;
        this.f31325d = j12;
    }

    /* JADX INFO: renamed from: a */
    public static C7486g m16031a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            C7486g c7486g = new C7486g(dataInputStream.readLong(), dataInputStream.readLong(), dataInputStream.readInt(), dataInputStream.readInt());
            dataInputStream.close();
            return c7486g;
        } catch (Throwable th2) {
            try {
                dataInputStream.close();
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16032b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f31322a);
            dataOutputStream.writeInt(this.f31323b);
            dataOutputStream.writeLong(this.f31324c);
            dataOutputStream.writeLong(this.f31325d);
            dataOutputStream.close();
        } catch (Throwable th2) {
            try {
                dataOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C7486g)) {
            C7486g c7486g = (C7486g) obj;
            if (this.f31323b == c7486g.f31323b && this.f31324c == c7486g.f31324c && this.f31322a == c7486g.f31322a && this.f31325d == c7486g.f31325d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f31323b), Long.valueOf(this.f31324c), Integer.valueOf(this.f31322a), Long.valueOf(this.f31325d));
    }
}

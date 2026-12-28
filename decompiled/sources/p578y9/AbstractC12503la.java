package p578y9;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import v30.C10682w;

/* JADX INFO: renamed from: y9.la */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12503la {
    /* JADX INFO: renamed from: a */
    public static long m22009a(int i11, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("in == null");
        }
        long j11 = 0;
        for (int i12 = 0; i12 < i11; i12++) {
            j11 = (j11 << 8) | ((long) (bArr[i12] & 255));
        }
        return j11;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m22010b(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("in == null");
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: c */
    public static byte[][] m22011c(byte[][] bArr) {
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                if (bArr2 != null) {
                }
            }
            byte[][] bArr3 = new byte[bArr.length][];
            for (int i11 = 0; i11 < bArr.length; i11++) {
                byte[] bArr4 = new byte[bArr[i11].length];
                bArr3[i11] = bArr4;
                byte[] bArr5 = bArr[i11];
                System.arraycopy(bArr5, 0, bArr4, 0, bArr5.length);
            }
            return bArr3;
        }
        throw new NullPointerException("in has null pointers");
    }

    /* JADX INFO: renamed from: d */
    public static void m22012d(int i11, byte[] bArr, byte[] bArr2) {
        if (bArr2 == null) {
            throw new NullPointerException("src == null");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        }
        if (bArr2.length + i11 > bArr.length) {
            throw new IllegalArgumentException("src length + offset must not be greater than size of destination");
        }
        for (int i12 = 0; i12 < bArr2.length; i12++) {
            bArr[i11 + i12] = bArr2[i12];
        }
    }

    /* JADX INFO: renamed from: e */
    public static Object m22013e(byte[] bArr, Class cls) throws ClassNotFoundException, IOException {
        C10682w c10682w = new C10682w(cls, new ByteArrayInputStream(bArr));
        Object object = c10682w.readObject();
        if (c10682w.available() != 0) {
            throw new IOException("unexpected data found at end of ObjectInputStream");
        }
        if (cls.isInstance(object)) {
            return object;
        }
        throw new IOException("unexpected class found in ObjectInputStream");
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m22014f(int i11, int i12, byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("src == null");
        }
        if (i11 < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        }
        if (i12 < 0) {
            throw new IllegalArgumentException("length hast to be >= 0");
        }
        if (i11 + i12 > bArr.length) {
            throw new IllegalArgumentException("offset + length must not be greater then size of source array");
        }
        byte[] bArr2 = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr2[i13] = bArr[i11 + i13];
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m22015g(int i11, long j11) {
        if (j11 >= 0) {
            return j11 < (1 << i11);
        }
        throw new IllegalStateException("index must not be negative");
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m22016h(int i11, long j11) {
        byte[] bArr = new byte[i11];
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            bArr[i12] = (byte) j11;
            j11 >>>= 8;
        }
        return bArr;
    }
}

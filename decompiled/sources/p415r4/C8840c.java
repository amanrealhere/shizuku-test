package p415r4;

import android.util.Log;
import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: r4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8840c {

    /* JADX INFO: renamed from: a */
    public final int f36854a;

    /* JADX INFO: renamed from: b */
    public final int f36855b;

    /* JADX INFO: renamed from: c */
    public final long f36856c;

    /* JADX INFO: renamed from: d */
    public final byte[] f36857d;

    public C8840c(int i11, int i12, byte[] bArr) {
        this(-1L, bArr, i11, i12);
    }

    /* JADX INFO: renamed from: a */
    public static C8840c m18080a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(C8844g.f36889Z);
        return new C8840c(2, bytes.length, bytes);
    }

    /* JADX INFO: renamed from: b */
    public static C8840c m18081b(long j11, ByteOrder byteOrder) {
        return m18082c(new long[]{j11}, byteOrder);
    }

    /* JADX INFO: renamed from: c */
    public static C8840c m18082c(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C8844g.f36880Q[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j11 : jArr) {
            byteBufferWrap.putInt((int) j11);
        }
        return new C8840c(4, jArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: d */
    public static C8840c m18083d(C8842e[] c8842eArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C8844g.f36880Q[5] * c8842eArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C8842e c8842e : c8842eArr) {
            byteBufferWrap.putInt((int) c8842e.f36862a);
            byteBufferWrap.putInt((int) c8842e.f36863b);
        }
        return new C8840c(5, c8842eArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: e */
    public static C8840c m18084e(int i11, ByteOrder byteOrder) {
        return m18085f(new int[]{i11}, byteOrder);
    }

    /* JADX INFO: renamed from: f */
    public static C8840c m18085f(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[C8844g.f36880Q[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i11 : iArr) {
            byteBufferWrap.putShort((short) i11);
        }
        return new C8840c(3, iArr.length, byteBufferWrap.array());
    }

    /* JADX INFO: renamed from: g */
    public final double m18086g(ByteOrder byteOrder) throws Throwable {
        Object objM18089j = m18089j(byteOrder);
        if (objM18089j == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objM18089j instanceof String) {
            return Double.parseDouble((String) objM18089j);
        }
        if (objM18089j instanceof long[]) {
            long[] jArr = (long[]) objM18089j;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM18089j instanceof int[]) {
            int[] iArr = (int[]) objM18089j;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objM18089j instanceof double[]) {
            double[] dArr = (double[]) objM18089j;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM18089j instanceof C8842e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C8842e[] c8842eArr = (C8842e[]) objM18089j;
        if (c8842eArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C8842e c8842e = c8842eArr[0];
        return c8842e.f36862a / c8842e.f36863b;
    }

    /* JADX INFO: renamed from: h */
    public final int m18087h(ByteOrder byteOrder) {
        Object objM18089j = m18089j(byteOrder);
        if (objM18089j == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objM18089j instanceof String) {
            return Integer.parseInt((String) objM18089j);
        }
        if (objM18089j instanceof long[]) {
            long[] jArr = (long[]) objM18089j;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objM18089j instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objM18089j;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    /* JADX INFO: renamed from: i */
    public final String m18088i(ByteOrder byteOrder) throws Throwable {
        Object objM18089j = m18089j(byteOrder);
        if (objM18089j == null) {
            return null;
        }
        if (objM18089j instanceof String) {
            return (String) objM18089j;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        if (objM18089j instanceof long[]) {
            long[] jArr = (long[]) objM18089j;
            while (i11 < jArr.length) {
                sb2.append(jArr[i11]);
                i11++;
                if (i11 != jArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (objM18089j instanceof int[]) {
            int[] iArr = (int[]) objM18089j;
            while (i11 < iArr.length) {
                sb2.append(iArr[i11]);
                i11++;
                if (i11 != iArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (objM18089j instanceof double[]) {
            double[] dArr = (double[]) objM18089j;
            while (i11 < dArr.length) {
                sb2.append(dArr[i11]);
                i11++;
                if (i11 != dArr.length) {
                    sb2.append(",");
                }
            }
            return sb2.toString();
        }
        if (!(objM18089j instanceof C8842e[])) {
            return null;
        }
        C8842e[] c8842eArr = (C8842e[]) objM18089j;
        while (i11 < c8842eArr.length) {
            sb2.append(c8842eArr[i11].f36862a);
            sb2.append('/');
            sb2.append(c8842eArr[i11].f36863b);
            i11++;
            if (i11 != c8842eArr.length) {
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:17:0x0032 */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [r4.e[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [r4.e[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    /* JADX INFO: renamed from: j */
    public final Serializable m18089j(ByteOrder byteOrder) throws Throwable {
        C8839b c8839b;
        InputStream inputStream;
        String str;
        byte b9;
        ?? r13;
        byte[] bArr = this.f36857d;
        InputStream inputStream2 = null;
        try {
            try {
                c8839b = new C8839b(bArr);
                try {
                    c8839b.f36851b = byteOrder;
                    int i11 = this.f36854a;
                    int length = 0;
                    int i12 = this.f36855b;
                    switch (i11) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b9 = bArr[0]) < 0 || b9 > 1) {
                                str = new String(bArr, C8844g.f36889Z);
                                try {
                                    c8839b.close();
                                    return str;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b9 + 48)});
                            try {
                                c8839b.close();
                                return str2;
                            } catch (IOException e11) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                return str2;
                            }
                        case 2:
                        case 7:
                            if (i12 >= C8844g.f36881R.length) {
                                int i13 = 0;
                                while (true) {
                                    byte[] bArr2 = C8844g.f36881R;
                                    if (i13 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i13] == bArr2[i13]) {
                                        i13++;
                                    }
                                }
                            }
                            StringBuilder sb2 = new StringBuilder();
                            while (length < i12) {
                                byte b11 = bArr[length];
                                if (b11 == 0) {
                                    str = sb2.toString();
                                    c8839b.close();
                                    return str;
                                }
                                if (b11 >= 32) {
                                    sb2.append((char) b11);
                                } else {
                                    sb2.append('?');
                                }
                                length++;
                            }
                            str = sb2.toString();
                            c8839b.close();
                            return str;
                        case 3:
                            r13 = new int[i12];
                            while (length < i12) {
                                r13[length] = c8839b.readUnsignedShort();
                                length++;
                            }
                            try {
                                c8839b.close();
                                return r13;
                            } catch (IOException e12) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                return r13;
                            }
                        case 4:
                            r13 = new long[i12];
                            while (length < i12) {
                                r13[length] = ((long) c8839b.readInt()) & SeslTokenColorPrimitives.basic_token_gray_white;
                                length++;
                            }
                            c8839b.close();
                            return r13;
                        case 5:
                            r13 = new C8842e[i12];
                            while (length < i12) {
                                r13[length] = new C8842e(((long) c8839b.readInt()) & SeslTokenColorPrimitives.basic_token_gray_white, ((long) c8839b.readInt()) & SeslTokenColorPrimitives.basic_token_gray_white);
                                length++;
                            }
                            c8839b.close();
                            return r13;
                        case 8:
                            r13 = new int[i12];
                            while (length < i12) {
                                r13[length] = c8839b.readShort();
                                length++;
                            }
                            c8839b.close();
                            return r13;
                        case 9:
                            r13 = new int[i12];
                            while (length < i12) {
                                r13[length] = c8839b.readInt();
                                length++;
                            }
                            c8839b.close();
                            return r13;
                        case 10:
                            r13 = new C8842e[i12];
                            while (length < i12) {
                                r13[length] = new C8842e(c8839b.readInt(), c8839b.readInt());
                                length++;
                            }
                            c8839b.close();
                            return r13;
                        case 11:
                            r13 = new double[i12];
                            while (length < i12) {
                                r13[length] = c8839b.readFloat();
                                length++;
                            }
                            c8839b.close();
                            return r13;
                        case 12:
                            r13 = new double[i12];
                            while (length < i12) {
                                r13[length] = c8839b.readDouble();
                                length++;
                            }
                            c8839b.close();
                            return r13;
                        default:
                            try {
                                c8839b.close();
                                return null;
                            } catch (IOException e13) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                return null;
                            }
                    }
                } catch (IOException e14) {
                    e = e14;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (c8839b != null) {
                        try {
                            c8839b.close();
                        } catch (IOException e15) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e15);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e16) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                    }
                }
                throw th;
            }
        } catch (IOException e17) {
            e = e17;
            c8839b = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream2 != null) {
                inputStream2.close();
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(C8844g.f36879P[this.f36854a]);
        sb2.append(", data length:");
        return AbstractC6317a.m14169m(sb2, this.f36857d.length, ")");
    }

    public C8840c(long j11, byte[] bArr, int i11, int i12) {
        this.f36854a = i11;
        this.f36855b = i12;
        this.f36856c = j11;
        this.f36857d = bArr;
    }
}

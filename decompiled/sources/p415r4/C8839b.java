package p415r4;

import android.util.Log;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: r4.b */
/* JADX INFO: loaded from: classes.dex */
public class C8839b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: e */
    public static final ByteOrder f36848e = ByteOrder.LITTLE_ENDIAN;

    /* JADX INFO: renamed from: f */
    public static final ByteOrder f36849f = ByteOrder.BIG_ENDIAN;

    /* JADX INFO: renamed from: a */
    public final DataInputStream f36850a;

    /* JADX INFO: renamed from: b */
    public ByteOrder f36851b;

    /* JADX INFO: renamed from: c */
    public int f36852c;

    /* JADX INFO: renamed from: d */
    public byte[] f36853d;

    public C8839b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }

    /* JADX INFO: renamed from: a */
    public final void m18079a(int i11) throws IOException {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i11 - i12;
            DataInputStream dataInputStream = this.f36850a;
            int iSkip = (int) dataInputStream.skip(i13);
            if (iSkip <= 0) {
                if (this.f36853d == null) {
                    this.f36853d = new byte[SpenSettingSelectionInfo.FIND_TYPE_PAINTING];
                }
                iSkip = dataInputStream.read(this.f36853d, 0, Math.min(SpenSettingSelectionInfo.FIND_TYPE_PAINTING, i13));
                if (iSkip == -1) {
                    throw new EOFException(AbstractC8471a.m17546g(i11, "Reached EOF while skipping ", " bytes."));
                }
            }
            i12 += iSkip;
        }
        this.f36852c += i12;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f36850a.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i11) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.f36852c++;
        return this.f36850a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.f36852c++;
        return this.f36850a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.f36852c++;
        int i11 = this.f36850a.read();
        if (i11 >= 0) {
            return (byte) i11;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.f36852c += 2;
        return this.f36850a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i11, int i12) throws IOException {
        this.f36852c += i12;
        this.f36850a.readFully(bArr, i11, i12);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.f36852c += 4;
        DataInputStream dataInputStream = this.f36850a;
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        int i14 = dataInputStream.read();
        if ((i11 | i12 | i13 | i14) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36851b;
        if (byteOrder == f36848e) {
            return (i14 << 24) + (i13 << 16) + (i12 << 8) + i11;
        }
        if (byteOrder == f36849f) {
            return (i11 << 24) + (i12 << 16) + (i13 << 8) + i14;
        }
        throw new IOException("Invalid byte order: " + this.f36851b);
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        this.f36852c += 8;
        DataInputStream dataInputStream = this.f36850a;
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        int i14 = dataInputStream.read();
        int i15 = dataInputStream.read();
        int i16 = dataInputStream.read();
        int i17 = dataInputStream.read();
        int i18 = dataInputStream.read();
        if ((i11 | i12 | i13 | i14 | i15 | i16 | i17 | i18) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36851b;
        if (byteOrder == f36848e) {
            return (((long) i18) << 56) + (((long) i17) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + (((long) i13) << 16) + (((long) i12) << 8) + ((long) i11);
        }
        if (byteOrder == f36849f) {
            return (((long) i11) << 56) + (((long) i12) << 48) + (((long) i13) << 40) + (((long) i14) << 32) + (((long) i15) << 24) + (((long) i16) << 16) + (((long) i17) << 8) + ((long) i18);
        }
        throw new IOException("Invalid byte order: " + this.f36851b);
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        int i11;
        this.f36852c += 2;
        DataInputStream dataInputStream = this.f36850a;
        int i12 = dataInputStream.read();
        int i13 = dataInputStream.read();
        if ((i12 | i13) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36851b;
        if (byteOrder == f36848e) {
            i11 = (i13 << 8) + i12;
        } else {
            if (byteOrder != f36849f) {
                throw new IOException("Invalid byte order: " + this.f36851b);
            }
            i11 = (i12 << 8) + i13;
        }
        return (short) i11;
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.f36852c += 2;
        return this.f36850a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.f36852c++;
        return this.f36850a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.f36852c += 2;
        DataInputStream dataInputStream = this.f36850a;
        int i11 = dataInputStream.read();
        int i12 = dataInputStream.read();
        if ((i11 | i12) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f36851b;
        if (byteOrder == f36848e) {
            return (i12 << 8) + i11;
        }
        if (byteOrder == f36849f) {
            return (i11 << 8) + i12;
        }
        throw new IOException("Invalid byte order: " + this.f36851b);
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i11) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public C8839b(BufferedInputStream bufferedInputStream) {
        this(bufferedInputStream, ByteOrder.BIG_ENDIAN);
    }

    public C8839b(InputStream inputStream, ByteOrder byteOrder) {
        this.f36851b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f36850a = dataInputStream;
        dataInputStream.mark(0);
        this.f36852c = 0;
        this.f36851b = byteOrder;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        int i13 = this.f36850a.read(bArr, i11, i12);
        this.f36852c += i13;
        return i13;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.f36852c += bArr.length;
        this.f36850a.readFully(bArr);
    }
}

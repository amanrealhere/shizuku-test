package com.samsung.android.motionphoto.utils.p066ex;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0002\b\u000b\b\u0002\u0018\u0000 32\u00020\u00012\u00020\u0002:\u00013B\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\tH\u0016J\u0006\u0010\u0013\u001a\u00020\tJ\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004H\u0016J \u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010#\u001a\u00020\tH\u0016J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020%H\u0016J\b\u0010+\u001a\u00020\tH\u0016J\u0006\u0010,\u001a\u00020'J\b\u0010-\u001a\u00020\tH\u0016J\u000e\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020'J\u000e\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020\rJ\u0010\u00102\u001a\u00020\t2\u0006\u0010/\u001a\u00020\tH\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, m14256d2 = {"Lcom/samsung/android/motionphoto/utils/ex/ByteOrderedDataInputStream;", "Ljava/io/InputStream;", "Ljava/io/DataInput;", "bytes", "", "([B)V", "mInputStream", "(Ljava/io/InputStream;)V", "length", "", "getLength", "()I", "mByteOrder", "Ljava/nio/ByteOrder;", "kotlin.jvm.PlatformType", "mDataInputStream", "Ljava/io/DataInputStream;", "mPosition", "available", "peek", "read", "readBoolean", "", "readByte", "", "readChar", "", "readDouble", "", "readFloat", "", "readFully", "", "buffer", "offset", "readInt", "readLine", "", "readLong", "", "readShort", "", "readUTF", "readUnsignedByte", "readUnsignedInt", "readUnsignedShort", "seek", "byteCount", "setByteOrder", "byteOrder", "skipBytes", "Companion", "motionphoto_utils_ex_v1.3.20_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
final class ByteOrderedDataInputStream extends InputStream implements DataInput {
    public static final String TAG = "ByteOrderedDataInputStream";
    private final int length;
    private ByteOrder mByteOrder;
    private final DataInputStream mDataInputStream;
    private final InputStream mInputStream;
    private int mPosition;
    private static final ByteOrder LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
    private static final ByteOrder BIG_ENDIAN = ByteOrder.BIG_ENDIAN;

    public ByteOrderedDataInputStream(InputStream mInputStream) throws IOException {
        AbstractC6405j.m14278f(mInputStream, "mInputStream");
        this.mInputStream = mInputStream;
        this.mByteOrder = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(mInputStream);
        this.mDataInputStream = dataInputStream;
        int iAvailable = dataInputStream.available();
        this.length = iAvailable;
        this.mPosition = 0;
        dataInputStream.mark(iAvailable);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.mDataInputStream.available();
    }

    public final int getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: peek, reason: from getter */
    public final int getMPosition() {
        return this.mPosition;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        this.mPosition++;
        return this.mDataInputStream.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        this.mPosition++;
        return this.mDataInputStream.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i11 = this.mPosition + 1;
        this.mPosition = i11;
        if (i11 > this.length) {
            throw new EOFException();
        }
        int i12 = this.mDataInputStream.read();
        if (i12 >= 0) {
            return (byte) i12;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        this.mPosition += 2;
        return this.mDataInputStream.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] buffer, int offset, int length) throws IOException {
        AbstractC6405j.m14278f(buffer, "buffer");
        int i11 = this.mPosition + length;
        this.mPosition = i11;
        if (i11 > this.length) {
            throw new EOFException();
        }
        if (this.mDataInputStream.read(buffer, offset, length) != length) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        int i11 = this.mPosition + 4;
        this.mPosition = i11;
        if (i11 > this.length) {
            throw new EOFException();
        }
        int i12 = this.mDataInputStream.read();
        int i13 = this.mDataInputStream.read();
        int i14 = this.mDataInputStream.read();
        int i15 = this.mDataInputStream.read();
        if ((i12 | i13 | i14 | i15) < 0) {
            throw new EOFException();
        }
        if (AbstractC6405j.m14274b(this.mByteOrder, LITTLE_ENDIAN)) {
            return (i15 << 24) + (i14 << 16) + (i13 << 8) + i12;
        }
        if (AbstractC6405j.m14274b(this.mByteOrder, BIG_ENDIAN)) {
            return (i12 << 24) + (i13 << 16) + (i14 << 8) + i15;
        }
        throw new IOException("Invalid byte order: " + this.mByteOrder);
    }

    @Override // java.io.DataInput
    public String readLine() throws IOException {
        Log.d(TAG, "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        int i11 = this.mPosition + 8;
        this.mPosition = i11;
        if (i11 > this.length) {
            throw new EOFException();
        }
        int i12 = this.mDataInputStream.read();
        int i13 = this.mDataInputStream.read();
        int i14 = this.mDataInputStream.read();
        int i15 = this.mDataInputStream.read();
        int i16 = this.mDataInputStream.read();
        int i17 = this.mDataInputStream.read();
        int i18 = this.mDataInputStream.read();
        int i19 = this.mDataInputStream.read();
        if ((i12 | i13 | i14 | i15 | i16 | i17 | i18 | i19) < 0) {
            throw new EOFException();
        }
        if (AbstractC6405j.m14274b(this.mByteOrder, LITTLE_ENDIAN)) {
            return (((long) i19) << 56) + (((long) i18) << 48) + (((long) i17) << 40) + (((long) i16) << 32) + (((long) i15) << 24) + (((long) i14) << 16) + (((long) i13) << 8) + ((long) i12);
        }
        if (AbstractC6405j.m14274b(this.mByteOrder, BIG_ENDIAN)) {
            return (((long) i12) << 56) + (((long) i13) << 48) + (((long) i14) << 40) + (((long) i15) << 32) + (((long) i16) << 24) + (((long) i17) << 16) + (((long) i18) << 8) + ((long) i19);
        }
        throw new IOException("Invalid byte order: " + this.mByteOrder);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i11;
        int i12 = this.mPosition + 2;
        this.mPosition = i12;
        if (i12 > this.length) {
            throw new EOFException();
        }
        int i13 = this.mDataInputStream.read();
        int i14 = this.mDataInputStream.read();
        if ((i13 | i14) < 0) {
            throw new EOFException();
        }
        if (AbstractC6405j.m14274b(this.mByteOrder, LITTLE_ENDIAN)) {
            i11 = (i14 << 8) + i13;
        } else {
            if (!AbstractC6405j.m14274b(this.mByteOrder, BIG_ENDIAN)) {
                throw new IOException("Invalid byte order: " + this.mByteOrder);
            }
            i11 = (i13 << 8) + i14;
        }
        return (short) i11;
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        this.mPosition += 2;
        String utf = this.mDataInputStream.readUTF();
        AbstractC6405j.m14277e(utf, "mDataInputStream.readUTF()");
        return utf;
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        this.mPosition++;
        return this.mDataInputStream.readUnsignedByte();
    }

    public final long readUnsignedInt() throws IOException {
        return readInt();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        int i11 = this.mPosition + 2;
        this.mPosition = i11;
        if (i11 > this.length) {
            throw new EOFException();
        }
        int i12 = this.mDataInputStream.read();
        int i13 = this.mDataInputStream.read();
        if ((i12 | i13) < 0) {
            throw new EOFException();
        }
        if (AbstractC6405j.m14274b(this.mByteOrder, LITTLE_ENDIAN)) {
            return (i13 << 8) + i12;
        }
        if (AbstractC6405j.m14274b(this.mByteOrder, BIG_ENDIAN)) {
            return (i12 << 8) + i13;
        }
        throw new IOException("Invalid byte order: " + this.mByteOrder);
    }

    public final void seek(long byteCount) throws IOException {
        int i11 = this.mPosition;
        if (i11 > byteCount) {
            this.mPosition = 0;
            this.mDataInputStream.reset();
            this.mDataInputStream.mark(this.length);
        } else {
            byteCount -= (long) i11;
        }
        int i12 = (int) byteCount;
        if (skipBytes(i12) != i12) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    public final void setByteOrder(ByteOrder byteOrder) {
        AbstractC6405j.m14278f(byteOrder, "byteOrder");
        this.mByteOrder = byteOrder;
    }

    @Override // java.io.DataInput
    public int skipBytes(int byteCount) throws IOException {
        int iMin = Math.min(byteCount, this.length - this.mPosition);
        int iSkipBytes = 0;
        while (iSkipBytes < iMin) {
            iSkipBytes += this.mDataInputStream.skipBytes(iMin - iSkipBytes);
        }
        this.mPosition += iSkipBytes;
        return iSkipBytes;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] buffer) throws IOException {
        AbstractC6405j.m14278f(buffer, "buffer");
        int length = this.mPosition + buffer.length;
        this.mPosition = length;
        if (length <= this.length) {
            if (this.mDataInputStream.read(buffer, 0, buffer.length) != buffer.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    public ByteOrderedDataInputStream(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }
}

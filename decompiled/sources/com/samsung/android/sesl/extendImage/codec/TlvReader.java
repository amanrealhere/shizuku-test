package com.samsung.android.sesl.extendImage.codec;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class TlvReader {
    private static final int BYTE_MASK = 255;
    private static final int FIELD_HEADER_BYTES = 3;

    private TlvReader() {
    }

    public static byte[] findFirstValue(ByteBuffer byteBuffer, int i11) {
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        while (byteBufferSlice.hasRemaining()) {
            TlvField nextField = readNextField(byteBufferSlice);
            if (nextField.tag() == i11) {
                return nextField.value();
            }
        }
        return null;
    }

    public static List<TlvField> readAll(byte[] bArr) {
        return readAll(ByteBuffer.wrap(bArr));
    }

    private static TlvField readNextField(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() < 3) {
            throw new IllegalArgumentException("TLV field header truncated");
        }
        int i11 = byteBuffer.get() & 255;
        int i12 = ((byteBuffer.get() & 255) << 8) | (byteBuffer.get() & 255);
        if (i12 > byteBuffer.remaining()) {
            throw new IllegalArgumentException("TLV field payload truncated");
        }
        byte[] bArr = new byte[i12];
        byteBuffer.get(bArr);
        return new TlvField(i11, bArr);
    }

    public static List<TlvField> readAll(ByteBuffer byteBuffer) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        while (byteBufferSlice.hasRemaining()) {
            arrayList.add(readNextField(byteBufferSlice));
        }
        return arrayList;
    }
}

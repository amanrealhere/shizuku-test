package com.samsung.android.sesl.extendImage.codec;

import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.List;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public final class TlvWriter {
    private static final int MAX_LENGTH = 65535;
    private static final int TAG_MASK = 255;
    private final ByteArrayOutputStream out = new ByteArrayOutputStream();

    public static byte[] encodeAll(List<TlvField> list) {
        TlvWriter tlvWriter = new TlvWriter();
        Iterator<TlvField> it = list.iterator();
        while (it.hasNext()) {
            tlvWriter.writeField(it.next());
        }
        return tlvWriter.toByteArray();
    }

    public byte[] toByteArray() {
        return this.out.toByteArray();
    }

    public void writeField(int i11, byte[] bArr) {
        if (i11 < 0 || i11 > 255) {
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "TLV tag out of range: "));
        }
        if (bArr.length > MAX_LENGTH) {
            throw new IllegalArgumentException("TLV value too large: " + bArr.length);
        }
        this.out.write(i11 & 255);
        this.out.write((bArr.length >>> 8) & 255);
        this.out.write(255 & bArr.length);
        this.out.write(bArr, 0, bArr.length);
    }

    public void writeField(TlvField tlvField) {
        writeField(tlvField.tag(), tlvField.value());
    }
}

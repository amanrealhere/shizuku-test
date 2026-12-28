package com.samsung.android.sesl.extendImage.codec;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class TlvField extends Record {
    private final int tag;
    private final byte[] value;

    public TlvField(int tag, byte[] value) {
        this.tag = tag;
        this.value = value;
    }

    @Override // java.lang.Record
    public final boolean equals(Object obj) {
        if (!(obj instanceof TlvField)) {
            return false;
        }
        TlvField tlvField = (TlvField) obj;
        return this.tag == tlvField.tag && Objects.equals(this.value, tlvField.value);
    }

    @Override // java.lang.Record
    public final int hashCode() {
        int i11 = this.tag;
        return Objects.hashCode(this.value) + (i11 * 31);
    }

    public int tag() {
        return this.tag;
    }

    @Override // java.lang.Record
    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.tag), this.value};
        String[] strArrSplit = "tag;value".length() == 0 ? new String[0] : "tag;value".split(";");
        StringBuilder sb2 = new StringBuilder("TlvField[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(ArcCommonLog.TAG_COMMA);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public byte[] value() {
        return this.value;
    }
}

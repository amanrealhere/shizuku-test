package com.samsung.android.sdk.scs.p071ai.language;

/* JADX INFO: loaded from: classes2.dex */
public class SafetyCheckInputParams {
    private byte[] data;
    private String dataMimeType;
    private final String inputText;

    public SafetyCheckInputParams(String str) {
        this.inputText = str;
        this.dataMimeType = "";
    }

    public byte[] getData() {
        return this.data;
    }

    public String getDataMimeType() {
        return this.dataMimeType;
    }

    public String getInputText() {
        return this.inputText;
    }

    public void setData(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.data = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public void setDataMimeType(String str) {
        this.dataMimeType = str;
    }

    public SafetyCheckInputParams(String str, byte[] bArr, String str2) {
        this.inputText = str;
        this.data = bArr;
        this.dataMimeType = str2;
    }
}

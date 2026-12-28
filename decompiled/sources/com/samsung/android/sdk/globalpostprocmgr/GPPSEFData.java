package com.samsung.android.sdk.globalpostprocmgr;

/* JADX INFO: loaded from: classes2.dex */
public class GPPSEFData {
    private boolean isFileInsert;
    private byte[] mData;
    private String mDataFileName;
    private int mDataType;
    private String mFileName;
    private String mKeyName;
    private int mOption;

    public GPPSEFData() {
    }

    public byte[] getData() {
        return this.mData;
    }

    public String getDataFileName() {
        return this.mDataFileName;
    }

    public int getDataType() {
        return this.mDataType;
    }

    public String getFileName() {
        return this.mFileName;
    }

    public String getKeyName() {
        return this.mKeyName;
    }

    public int getOption() {
        return this.mOption;
    }

    public boolean isFileInsert() {
        return this.isFileInsert;
    }

    public void setData(byte[] bArr) {
        this.mData = bArr;
    }

    public void setDataFileName(String str) {
        this.mDataFileName = str;
    }

    public void setDataType(int i11) {
        this.mDataType = i11;
    }

    public void setFileInsert(boolean z9) {
        this.isFileInsert = z9;
    }

    public void setFileName(String str) {
        this.mFileName = str;
    }

    public void setKeyName(String str) {
        this.mKeyName = str;
    }

    public void setOption(int i11) {
        this.mOption = i11;
    }

    public GPPSEFData(String str, String str2, String str3, byte[] bArr, int i11, int i12, boolean z9) {
        this.mFileName = str;
        this.mKeyName = str2;
        this.mDataFileName = str3;
        this.mData = bArr;
        this.mDataType = i11;
        this.mOption = i12;
        this.isFileInsert = z9;
    }
}

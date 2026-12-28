package com.samsung.android.qrengine;

import android.graphics.Bitmap;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;

/* JADX INFO: loaded from: classes2.dex */
public class BarcodeData {
    private Bitmap mCodeImage;
    private Position mCurrentPosition;
    private String mData;
    private long mId;
    private Position mPreviousPosition;
    private byte[] mRawData;
    private Symbology mSymbology;

    public BarcodeData() {
        this.mId = 0L;
        this.mData = "";
        this.mRawData = null;
        this.mPreviousPosition = null;
        this.mCurrentPosition = null;
    }

    public Bitmap getCodeImage() {
        return this.mCodeImage;
    }

    public Position getCurrentPosition() {
        return this.mCurrentPosition;
    }

    public String getData() {
        return this.mData;
    }

    public long getId() {
        return this.mId;
    }

    public Position getPreviousPosition() {
        return this.mPreviousPosition;
    }

    public byte[] getRawData() {
        return this.mRawData;
    }

    public Symbology getSymbology() {
        return this.mSymbology;
    }

    public void setCodeImage(Bitmap bitmap) {
        this.mCodeImage = bitmap;
    }

    public void setCurrentPosition(Position position) {
        this.mCurrentPosition = position;
    }

    public void setData(String str) {
        this.mData = str;
    }

    public void setId(long j11) {
        this.mId = j11;
    }

    public void setPreviousPosition(Position position) {
        this.mPreviousPosition = position;
    }

    public void setRawData(byte[] bArr) {
        this.mRawData = bArr;
    }

    public void setSymbology(Symbology symbology) {
        this.mSymbology = symbology;
    }

    public void setValue(long j11, String str, byte[] bArr, String str2, Position position, Position position2) {
        this.mId = j11;
        this.mData = str;
        this.mRawData = bArr;
        this.mPreviousPosition = position;
        this.mCurrentPosition = position2;
        try {
            if ("MSI".equals(str2) || "PLESSY".equals(str2)) {
                this.mSymbology = Symbology.valueOf("MSI_PLESSEY");
            } else {
                this.mSymbology = Symbology.valueOf(str2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            Log.i("BarcodeData", "Symbology is invalid value: " + str2);
        }
        Log.i("BarcodeData", "setValue points: " + this.mCurrentPosition.getTopLeft().x + ArcCommonLog.TAG_COMMA + this.mCurrentPosition.getTopLeft().y);
    }

    public BarcodeData(long j11, String str, byte[] bArr, Symbology symbology, Position position, Position position2) {
        this.mId = j11;
        this.mData = str;
        this.mRawData = bArr;
        this.mSymbology = symbology;
        this.mPreviousPosition = position;
        this.mCurrentPosition = position2;
    }
}

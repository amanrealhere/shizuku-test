package net.zetetic.database;

import android.database.CharArrayBuffer;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import net.zetetic.database.sqlcipher.SQLiteClosable;

/* JADX INFO: loaded from: classes2.dex */
public class CursorWindow extends SQLiteClosable {
    public static final int DEFAULT_CURSOR_WINDOW_SIZE = 16384;
    public static int PREFERRED_CURSOR_WINDOW_SIZE = 16384;
    private static final int WINDOW_SIZE_KB = 16;
    private final String mName;
    private int mStartPos;
    public long mWindowPtr;
    private final int mWindowSizeBytes;

    public CursorWindow(String str) {
        this(str, 16384);
    }

    private void dispose() {
        long j11 = this.mWindowPtr;
        if (j11 != 0) {
            nativeDispose(j11);
            this.mWindowPtr = 0L;
        }
    }

    private static native boolean nativeAllocRow(long j11);

    private static native void nativeClear(long j11);

    private static native long nativeCreate(String str, int i11);

    private static native void nativeDispose(long j11);

    private static native void nativeFreeLastRow(long j11);

    private static native byte[] nativeGetBlob(long j11, int i11, int i12);

    private static native double nativeGetDouble(long j11, int i11, int i12);

    private static native long nativeGetLong(long j11, int i11, int i12);

    private static native String nativeGetName(long j11);

    private static native int nativeGetNumRows(long j11);

    private static native String nativeGetString(long j11, int i11, int i12);

    private static native int nativeGetType(long j11, int i11, int i12);

    private static native boolean nativePutBlob(long j11, byte[] bArr, int i11, int i12);

    private static native boolean nativePutDouble(long j11, double d11, int i11, int i12);

    private static native boolean nativePutLong(long j11, long j12, int i11, int i12);

    private static native boolean nativePutNull(long j11, int i11, int i12);

    private static native boolean nativePutString(long j11, String str, int i11, int i12);

    private static native boolean nativeSetNumColumns(long j11, int i11);

    public boolean allocRow() {
        return nativeAllocRow(this.mWindowPtr);
    }

    public void clear() {
        this.mStartPos = 0;
        nativeClear(this.mWindowPtr);
    }

    public void copyStringToBuffer(int i11, int i12, CharArrayBuffer charArrayBuffer) {
        if (charArrayBuffer == null) {
            throw new IllegalArgumentException("CharArrayBuffer should not be null");
        }
        char[] charArray = getString(i11, i12).toCharArray();
        charArrayBuffer.data = charArray;
        charArrayBuffer.sizeCopied = charArray.length;
    }

    public void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }

    public void freeLastRow() {
        nativeFreeLastRow(this.mWindowPtr);
    }

    public byte[] getBlob(int i11, int i12) {
        return nativeGetBlob(this.mWindowPtr, i11 - this.mStartPos, i12);
    }

    public double getDouble(int i11, int i12) {
        return nativeGetDouble(this.mWindowPtr, i11 - this.mStartPos, i12);
    }

    public float getFloat(int i11, int i12) {
        return (float) getDouble(i11, i12);
    }

    public int getInt(int i11, int i12) {
        return (int) getLong(i11, i12);
    }

    public long getLong(int i11, int i12) {
        return nativeGetLong(this.mWindowPtr, i11 - this.mStartPos, i12);
    }

    public String getName() {
        return this.mName;
    }

    public int getNumRows() {
        return nativeGetNumRows(this.mWindowPtr);
    }

    public short getShort(int i11, int i12) {
        return (short) getLong(i11, i12);
    }

    public int getStartPosition() {
        return this.mStartPos;
    }

    public String getString(int i11, int i12) {
        return nativeGetString(this.mWindowPtr, i11 - this.mStartPos, i12);
    }

    public int getType(int i11, int i12) {
        return nativeGetType(this.mWindowPtr, i11 - this.mStartPos, i12);
    }

    public int getWindowSizeBytes() {
        return this.mWindowSizeBytes;
    }

    public boolean isBlob(int i11, int i12) {
        int type = getType(i11, i12);
        return type == 4 || type == 0;
    }

    public boolean isNull(int i11, int i12) {
        return getType(i11, i12) == 0;
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteClosable
    public void onAllReferencesReleased() {
        dispose();
    }

    public boolean putBlob(byte[] bArr, int i11, int i12) {
        return nativePutBlob(this.mWindowPtr, bArr, i11 - this.mStartPos, i12);
    }

    public boolean putDouble(double d11, int i11, int i12) {
        return nativePutDouble(this.mWindowPtr, d11, i11 - this.mStartPos, i12);
    }

    public boolean putLong(long j11, int i11, int i12) {
        return nativePutLong(this.mWindowPtr, j11, i11 - this.mStartPos, i12);
    }

    public boolean putNull(int i11, int i12) {
        return nativePutNull(this.mWindowPtr, i11 - this.mStartPos, i12);
    }

    public boolean putString(String str, int i11, int i12) {
        return nativePutString(this.mWindowPtr, str, i11 - this.mStartPos, i12);
    }

    public boolean setNumColumns(int i11) {
        return nativeSetNumColumns(this.mWindowPtr, i11);
    }

    public void setStartPosition(int i11) {
        this.mStartPos = i11;
    }

    public String toString() {
        return getName() + " {" + Long.toHexString(this.mWindowPtr) + ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT;
    }

    public CursorWindow(String str, int i11) {
        this.mStartPos = 0;
        this.mWindowSizeBytes = i11;
        str = (str == null || str.length() == 0) ? "<unnamed>" : str;
        this.mName = str;
        long jNativeCreate = nativeCreate(str, i11);
        this.mWindowPtr = jNativeCreate;
        if (jNativeCreate != 0) {
            return;
        }
        throw new CursorWindowAllocationException("Cursor window allocation of " + (i11 / SpenSettingSelectionInfo.FIND_TYPE_FORMULA) + " kb failed. ");
    }
}

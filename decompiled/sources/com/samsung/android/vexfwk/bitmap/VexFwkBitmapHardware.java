package com.samsung.android.vexfwk.bitmap;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00060\u0002j\u0002`\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0016\u001a\u00020\bJ.\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\u001fH\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006 "}, m14256d2 = {"Lcom/samsung/android/vexfwk/bitmap/VexFwkBitmapHardware;", "Lkotlin/AutoCloseable;", "Ljava/lang/AutoCloseable;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "format", "pixels", "", "<init>", "(III[I)V", "hardwareBuffer", "Landroid/hardware/HardwareBuffer;", "getHardwareBuffer", "()Landroid/hardware/HardwareBuffer;", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "getWidth", "()I", "getHeight", "toIntArray", "toBitmapCropped", "left", "top", "right", "bottom", "config", "Landroid/graphics/Bitmap$Config;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkBitmapHardware implements AutoCloseable {
    private final Bitmap bitmap;
    private final HardwareBuffer hardwareBuffer;
    private final int height;
    private final int width;

    public VexFwkBitmapHardware(int i11, int i12, int i13, int[] iArr) {
        HardwareBuffer hardwareBufferCreate = HardwareBuffer.create(i11, i12, i13, 1, 307L);
        AbstractC6405j.m14277e(hardwareBufferCreate, "create(...)");
        this.hardwareBuffer = hardwareBufferCreate;
        Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBufferCreate, null);
        AbstractC6405j.m14275c(bitmapWrapHardwareBuffer);
        this.bitmap = bitmapWrapHardwareBuffer;
        this.width = bitmapWrapHardwareBuffer.getWidth();
        this.height = bitmapWrapHardwareBuffer.getHeight();
        if (iArr != null) {
            VexFwkBitmap.INSTANCE.copyBitmap(iArr, bitmapWrapHardwareBuffer);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.bitmap.recycle();
        this.hardwareBuffer.close();
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final HardwareBuffer getHardwareBuffer() {
        return this.hardwareBuffer;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final Bitmap toBitmapCropped(int left, int top, int right, int bottom, Bitmap.Config config) {
        AbstractC6405j.m14278f(config, "config");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(right - left, bottom - top, config);
        VexFwkBitmap.Companion companion = VexFwkBitmap.INSTANCE;
        Bitmap bitmap = this.bitmap;
        AbstractC6405j.m14275c(bitmapCreateBitmap);
        companion.copyBitmap(bitmap, bitmapCreateBitmap, left, top, right, bottom);
        return bitmapCreateBitmap;
    }

    public final int[] toIntArray() {
        int[] iArr = new int[this.width * this.height];
        VexFwkBitmap.INSTANCE.copyBitmap(this.bitmap, iArr);
        return iArr;
    }
}

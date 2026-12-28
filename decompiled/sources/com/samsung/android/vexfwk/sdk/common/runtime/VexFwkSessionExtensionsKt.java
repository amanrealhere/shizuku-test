package com.samsung.android.vexfwk.sdk.common.runtime;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.vexfwk.hardware.VexFwkHardwareBufferNative;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7337t;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a,\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007¨\u0006\f"}, m14256d2 = {"getOutputBuffer", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkBuffer;", "Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionTotalResult;", "streamId", "", "getOutputBufferOrThrow", "toBitmapCropped", "Landroid/graphics/Bitmap;", "left", "top", "right", "bottom", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSessionExtensionsKt {
    public static final VexFwkBuffer getOutputBuffer(VexFwkSessionTotalResult vexFwkSessionTotalResult, int i11) {
        AbstractC6405j.m14278f(vexFwkSessionTotalResult, "<this>");
        List<VexFwkSessionPartialResult> partialResults = vexFwkSessionTotalResult.getPartialResults();
        ArrayList<VexFwkBuffer> arrayList = new ArrayList();
        Iterator<T> it = partialResults.iterator();
        while (it.hasNext()) {
            AbstractC7337t.m15788r(arrayList, ((VexFwkSessionPartialResult) it.next()).getOutputBuffers());
        }
        for (VexFwkBuffer vexFwkBuffer : arrayList) {
            if (vexFwkBuffer.getStreamId() == i11) {
                return vexFwkBuffer;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final VexFwkBuffer getOutputBufferOrThrow(VexFwkSessionTotalResult vexFwkSessionTotalResult, int i11) {
        AbstractC6405j.m14278f(vexFwkSessionTotalResult, "<this>");
        VexFwkBuffer outputBuffer = getOutputBuffer(vexFwkSessionTotalResult, i11);
        if (outputBuffer != null) {
            return outputBuffer;
        }
        throw new IllegalStateException(AbstractC8471a.m17546g(i11, "No output buffer found for stream id ", ".").toString());
    }

    public static final Bitmap toBitmapCropped(VexFwkBuffer vexFwkBuffer, int i11, int i12, int i13, int i14) {
        AbstractC6405j.m14278f(vexFwkBuffer, "<this>");
        if (new Rect(i11, i12, i13, i14).isEmpty()) {
            StringBuilder sbM8502s = AbstractC2834b.m8502s("Crop rect cannot be empty or negative. Given: (", ArcCommonLog.TAG_COMMA, ArcCommonLog.TAG_COMMA, i11, i12);
            sbM8502s.append(i13);
            sbM8502s.append(ArcCommonLog.TAG_COMMA);
            sbM8502s.append(i14);
            sbM8502s.append(")");
            throw new IllegalStateException(sbM8502s.toString().toString());
        }
        if (i11 < 0 || i11 >= vexFwkBuffer.getHardwareBuffer().getWidth()) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(vexFwkBuffer.getHardwareBuffer().getWidth(), i11, "left is out of bounds, expected to be in range [0, ", ") but was ").toString());
        }
        if (i12 < 0 || i12 >= vexFwkBuffer.getHardwareBuffer().getHeight()) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(vexFwkBuffer.getHardwareBuffer().getHeight(), i12, "top is out of bounds, expected to be in range [0, ", ") but was ").toString());
        }
        if (i13 < 0 || i13 >= vexFwkBuffer.getHardwareBuffer().getWidth()) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(vexFwkBuffer.getHardwareBuffer().getWidth(), i13, "right is out of bounds, expected to be in range [0, ", ") but was ").toString());
        }
        if (i14 < 0 || i14 >= vexFwkBuffer.getHardwareBuffer().getHeight()) {
            throw new IllegalArgumentException(AbstractC6317a.m14163g(vexFwkBuffer.getHardwareBuffer().getHeight(), i14, "bottom is out of bounds, expected to be in range [0, ", ") but was ").toString());
        }
        return VexFwkHardwareBufferNative.INSTANCE.convertToBitmap(vexFwkBuffer.getHardwareBuffer(), i11, i12, i13, i14);
    }
}

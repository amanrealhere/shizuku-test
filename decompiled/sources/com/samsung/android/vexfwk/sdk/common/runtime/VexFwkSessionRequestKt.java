package com.samsung.android.vexfwk.sdk.common.runtime;

import android.graphics.Bitmap;
import android.media.Image;
import com.samsung.android.sdk.command.CommandContract;
import com.samsung.android.vexfwk.metadata.VexFwkMetadataNative;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n\u001a+\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\r\u001a#\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u000e\u001a1\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0002*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u000f\u0010\u0007\u001a+\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\n\u001a+\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\r\u001a#\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a/\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00028\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "T", "B", "", "streamId", "buffer", "addInputBuffer", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;ILjava/lang/Object;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "Landroid/media/Image;", "image", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;ILandroid/media/Image;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "Landroid/graphics/Bitmap;", "bitmap", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;ILandroid/graphics/Bitmap;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;I)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "addOutputBuffer", "Lkotlin/Function1;", "Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataNative;", "", CommandContract.KEY_ACTION, "setSettingMetadata", "(Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;Lkotlin/jvm/functions/Function1;)Lcom/samsung/android/vexfwk/sdk/common/runtime/VexFwkSessionRequest$Builder;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkSessionRequestKt {
    public static final <T extends VexFwkSessionRequest.Builder, B> T addInputBuffer(T t5, int i11, B b9) {
        AbstractC6405j.m14278f(t5, "<this>");
        t5.getInputBuffers().add(VexFwkBuffer.INSTANCE.from(i11, b9));
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder, B> T addOutputBuffer(T t5, int i11, B b9) {
        AbstractC6405j.m14278f(t5, "<this>");
        t5.getOutputBuffers().add(VexFwkBuffer.INSTANCE.from(i11, b9));
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder> T setSettingMetadata(T t5, Function1 action) {
        AbstractC6405j.m14278f(t5, "<this>");
        AbstractC6405j.m14278f(action, "action");
        VexFwkMetadataNative vexFwkMetadataNative = new VexFwkMetadataNative();
        action.invoke(vexFwkMetadataNative);
        t5.setSettingMetadata(vexFwkMetadataNative);
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder> T addInputBuffer(T t5, int i11, Image image) {
        AbstractC6405j.m14278f(t5, "<this>");
        AbstractC6405j.m14278f(image, "image");
        t5.getInputBuffers().add(VexFwkBuffer.INSTANCE.from(i11, image));
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder> T addOutputBuffer(T t5, int i11, Image image) {
        AbstractC6405j.m14278f(t5, "<this>");
        AbstractC6405j.m14278f(image, "image");
        t5.getOutputBuffers().add(VexFwkBuffer.INSTANCE.from(i11, image));
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder> T addInputBuffer(T t5, int i11, Bitmap bitmap) {
        AbstractC6405j.m14278f(t5, "<this>");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        t5.getInputBuffers().add(VexFwkBuffer.INSTANCE.from(i11, bitmap));
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder> T addOutputBuffer(T t5, int i11, Bitmap bitmap) {
        AbstractC6405j.m14278f(t5, "<this>");
        AbstractC6405j.m14278f(bitmap, "bitmap");
        t5.getOutputBuffers().add(VexFwkBuffer.INSTANCE.from(i11, bitmap));
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder> T addInputBuffer(T t5, int i11) {
        AbstractC6405j.m14278f(t5, "<this>");
        t5.getInputBuffers().add(VexFwkBuffer.INSTANCE.from(i11));
        return t5;
    }

    public static final <T extends VexFwkSessionRequest.Builder> T addOutputBuffer(T t5, int i11) {
        AbstractC6405j.m14278f(t5, "<this>");
        t5.getOutputBuffers().add(VexFwkBuffer.INSTANCE.from(i11));
        return t5;
    }
}

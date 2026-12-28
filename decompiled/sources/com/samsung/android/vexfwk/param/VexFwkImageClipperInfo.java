package com.samsung.android.vexfwk.param;

import android.graphics.Rect;
import com.samsung.android.vexfwk.imageclipper.VexFwkImageClipperResultCode;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageClipperInfo;", "", "objectsRect", "", "Landroid/graphics/Rect;", "singleRect", "resultCode", "Lcom/samsung/android/vexfwk/imageclipper/VexFwkImageClipperResultCode;", "<init>", "([Landroid/graphics/Rect;Landroid/graphics/Rect;Lcom/samsung/android/vexfwk/imageclipper/VexFwkImageClipperResultCode;)V", "getObjectsRect", "()[Landroid/graphics/Rect;", "[Landroid/graphics/Rect;", "getSingleRect", "()Landroid/graphics/Rect;", "getResultCode", "()Lcom/samsung/android/vexfwk/imageclipper/VexFwkImageClipperResultCode;", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkImageClipperInfo {
    private static final int CLIPPER_INFO_OBJ_SIZE = 4;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int RECT_SIZE = 16;
    private final Rect[] objectsRect;
    private final VexFwkImageClipperResultCode resultCode;
    private final Rect singleRect;

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0002H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkImageClipperInfo$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkImageClipperInfo;", "<init>", "()V", "RECT_SIZE", "", "CLIPPER_INFO_OBJ_SIZE", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "calculateSize", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkImageClipperInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int calculateSize(VexFwkImageClipperInfo value) {
            Rect[] objectsRect = value.getObjectsRect();
            int length = objectsRect != null ? (objectsRect.length * 16) + 4 : 4;
            if (value.getSingleRect() != null) {
                length += 16;
            }
            return length + 4;
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkImageClipperInfo fromBuffer(ByteBuffer buffer) {
            Rect[] rectArr;
            Rect rect;
            AbstractC6405j.m14278f(buffer, "buffer");
            int i11 = buffer.getInt();
            if (i11 != buffer.remaining()) {
                throw new IllegalStateException(AbstractC6317a.m14163g(i11, buffer.remaining(), "buffer capacity must be ", ". buffer capacity is ").toString());
            }
            int i12 = buffer.getInt();
            if (i12 > 0) {
                LinkedList linkedList = new LinkedList();
                for (int i13 = 0; i13 < i12; i13++) {
                    linkedList.add(new Rect(buffer.getInt(), buffer.getInt(), buffer.getInt(), buffer.getInt()));
                }
                rectArr = (Rect[]) linkedList.toArray(new Rect[0]);
                rect = new Rect(buffer.getInt(), buffer.getInt(), buffer.getInt(), buffer.getInt());
            } else {
                rectArr = null;
                rect = null;
            }
            return new VexFwkImageClipperInfo(rectArr, rect, VexFwkImageClipperResultCode.INSTANCE.fromInt(buffer.getInt()));
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkImageClipperInfo value) {
            AbstractC6405j.m14278f(value, "value");
            int iCalculateSize = calculateSize(value);
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer(iCalculateSize + 4);
            byteBufferAllocateBuffer.putInt(iCalculateSize);
            Rect[] objectsRect = value.getObjectsRect();
            if (objectsRect != null) {
                byteBufferAllocateBuffer.putInt(objectsRect.length);
                for (Rect rect : objectsRect) {
                    byteBufferAllocateBuffer.putInt(rect.left);
                    byteBufferAllocateBuffer.putInt(rect.top);
                    byteBufferAllocateBuffer.putInt(rect.right);
                    byteBufferAllocateBuffer.putInt(rect.bottom);
                }
            } else {
                byteBufferAllocateBuffer.putInt(0);
            }
            Rect singleRect = value.getSingleRect();
            if (singleRect != null) {
                byteBufferAllocateBuffer.putInt(singleRect.left);
                byteBufferAllocateBuffer.putInt(singleRect.top);
                byteBufferAllocateBuffer.putInt(singleRect.right);
                byteBufferAllocateBuffer.putInt(singleRect.bottom);
            }
            byteBufferAllocateBuffer.putInt(value.getResultCode().getValue());
            return byteBufferAllocateBuffer;
        }
    }

    public VexFwkImageClipperInfo(Rect[] rectArr, Rect rect, VexFwkImageClipperResultCode resultCode) {
        AbstractC6405j.m14278f(resultCode, "resultCode");
        this.objectsRect = rectArr;
        this.singleRect = rect;
        this.resultCode = resultCode;
    }

    public final Rect[] getObjectsRect() {
        return this.objectsRect;
    }

    public final VexFwkImageClipperResultCode getResultCode() {
        return this.resultCode;
    }

    public final Rect getSingleRect() {
        return this.singleRect;
    }
}

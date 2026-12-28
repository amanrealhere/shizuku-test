package com.samsung.android.vexfwk.param;

import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentDetectionType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CAMERA_PREVIEW", "STILL_CAPTURE", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkDocumentDetectionType {
    CAMERA_PREVIEW(1),
    STILL_CAPTURE(2);

    private static final int BUFFER_SIZE = 4;
    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkDocumentDetectionType$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkDocumentDetectionType;", "<init>", "()V", "BUFFER_SIZE", "", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkDocumentDetectionType> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkDocumentDetectionType fromBuffer(ByteBuffer buffer) {
            Object next;
            AbstractC6405j.m14278f(buffer, "buffer");
            if (buffer.capacity() != 4) {
                throw new IllegalStateException(AbstractC8471a.m17545f(buffer.capacity(), "buffer capacity must be 4. buffer capacity is ").toString());
            }
            int i11 = buffer.getInt();
            Iterator<E> it = VexFwkDocumentDetectionType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((VexFwkDocumentDetectionType) next).getValue() != i11);
            VexFwkDocumentDetectionType vexFwkDocumentDetectionType = (VexFwkDocumentDetectionType) next;
            if (vexFwkDocumentDetectionType != null) {
                return vexFwkDocumentDetectionType;
            }
            throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Unknown value "));
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkDocumentDetectionType value) {
            AbstractC6405j.m14278f(value, "value");
            ByteBuffer byteBufferPutInt = allocateBuffer(4).putInt(value.getValue());
            AbstractC6405j.m14277e(byteBufferPutInt, "putInt(...)");
            return byteBufferPutInt;
        }
    }

    VexFwkDocumentDetectionType(int i11) {
        this.value = i11;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}

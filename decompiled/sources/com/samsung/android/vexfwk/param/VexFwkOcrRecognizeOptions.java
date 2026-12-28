package com.samsung.android.vexfwk.param;

import android.graphics.Rect;
import androidx.fragment.app.C0436e0;
import com.samsung.android.sdk.ocr.service.OCRServiceConstant;
import com.samsung.android.vexfwk.ocr.VexFwkImageOcrOptionVersion;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p566xx.AbstractC12151a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00062\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;", "", "<init>", "()V", "V1", "V2", "Companion", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions$V1;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions$V2;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class VexFwkOcrRecognizeOptions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkOcrRecognizeOptions> {

        @Metadata(m14257k = 3, m14258mv = {2, 0, 0}, m14260xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VexFwkImageOcrOptionVersion.values().length];
                try {
                    iArr[VexFwkImageOcrOptionVersion.V1.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VexFwkImageOcrOptionVersion.V2.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkOcrRecognizeOptions fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            int i11 = WhenMappings.$EnumSwitchMapping$0[((VexFwkImageOcrOptionVersion) VexFwkImageOcrOptionVersion.getEntries().get(buffer.getInt())).ordinal()];
            if (i11 == 1) {
                return new C3198V1(buffer.getInt() == 1 ? new Rect(buffer.getInt(), buffer.getInt(), buffer.getInt(), buffer.getInt()) : null);
            }
            if (i11 != 2) {
                throw new C0436e0(7);
            }
            Rect rect = buffer.getInt() == 1 ? new Rect(buffer.getInt(), buffer.getInt(), buffer.getInt(), buffer.getInt()) : null;
            int i12 = buffer.getInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i13 = 0; i13 < i12; i13++) {
                byte[] bArr = new byte[buffer.getInt()];
                buffer.get(bArr);
                Charset charset = AbstractC12151a.f46090a;
                String str = new String(bArr, charset);
                byte[] bArr2 = new byte[buffer.getInt()];
                buffer.get(bArr2);
                linkedHashMap.put(str, new String(bArr2, charset));
            }
            return new C3199V2(linkedHashMap, rect);
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkOcrRecognizeOptions value) {
            AbstractC6405j.m14278f(value, "value");
            if (value instanceof C3198V1) {
                C3198V1 c3198v1 = (C3198V1) value;
                ByteBuffer byteBufferAllocateBuffer = allocateBuffer((c3198v1.getRoiRect() == null ? 0 : 16) + 8);
                byteBufferAllocateBuffer.putInt(VexFwkImageOcrOptionVersion.V1.ordinal());
                if (c3198v1.getRoiRect() == null) {
                    byteBufferAllocateBuffer.putInt(0);
                    return byteBufferAllocateBuffer;
                }
                byteBufferAllocateBuffer.putInt(1);
                byteBufferAllocateBuffer.putInt(c3198v1.getRoiRect().left);
                byteBufferAllocateBuffer.putInt(c3198v1.getRoiRect().top);
                byteBufferAllocateBuffer.putInt(c3198v1.getRoiRect().right);
                byteBufferAllocateBuffer.putInt(c3198v1.getRoiRect().bottom);
                return byteBufferAllocateBuffer;
            }
            if (!(value instanceof C3199V2)) {
                throw new C0436e0(7);
            }
            ArrayList<Pair> arrayList = new ArrayList();
            C3199V2 c3199v2 = (C3199V2) value;
            int length = (c3199v2.getRoiRect() == null ? 0 : 16) + 12;
            for (Map.Entry<String, String> entry : c3199v2.getRunOptions().entrySet()) {
                String key = entry.getKey();
                String value2 = entry.getValue();
                Charset charset = AbstractC12151a.f46090a;
                byte[] bytes = key.getBytes(charset);
                AbstractC6405j.m14277e(bytes, "getBytes(...)");
                byte[] bytes2 = value2.getBytes(charset);
                AbstractC6405j.m14277e(bytes2, "getBytes(...)");
                arrayList.add(new Pair(bytes, bytes2));
                length += bytes.length + 8 + bytes2.length;
            }
            ByteBuffer byteBufferAllocateBuffer2 = allocateBuffer(length);
            byteBufferAllocateBuffer2.putInt(VexFwkImageOcrOptionVersion.V2.ordinal());
            if (c3199v2.getRoiRect() != null) {
                byteBufferAllocateBuffer2.putInt(1);
                byteBufferAllocateBuffer2.putInt(c3199v2.getRoiRect().left);
                byteBufferAllocateBuffer2.putInt(c3199v2.getRoiRect().top);
                byteBufferAllocateBuffer2.putInt(c3199v2.getRoiRect().right);
                byteBufferAllocateBuffer2.putInt(c3199v2.getRoiRect().bottom);
            } else {
                byteBufferAllocateBuffer2.putInt(0);
            }
            byteBufferAllocateBuffer2.putInt(c3199v2.getRunOptions().size());
            for (Pair pair : arrayList) {
                byte[] bArr = (byte[]) pair.f28131a;
                byte[] bArr2 = (byte[]) pair.f28132b;
                byteBufferAllocateBuffer2.putInt(bArr.length);
                byteBufferAllocateBuffer2.put(bArr);
                byteBufferAllocateBuffer2.putInt(bArr2.length);
                byteBufferAllocateBuffer2.put(bArr2);
            }
            return byteBufferAllocateBuffer2;
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.param.VexFwkOcrRecognizeOptions$V1 */
    @Metadata(m14255d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions$V1;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;", "roiRect", "Landroid/graphics/Rect;", "<init>", "(Landroid/graphics/Rect;)V", "getRoiRect", "()Landroid/graphics/Rect;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class C3198V1 extends VexFwkOcrRecognizeOptions {
        private final Rect roiRect;

        public C3198V1(Rect rect) {
            super(null);
            this.roiRect = rect;
        }

        public static /* synthetic */ C3198V1 copy$default(C3198V1 c3198v1, Rect rect, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                rect = c3198v1.roiRect;
            }
            return c3198v1.copy(rect);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Rect getRoiRect() {
            return this.roiRect;
        }

        public final C3198V1 copy(Rect roiRect) {
            return new C3198V1(roiRect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof C3198V1) && AbstractC6405j.m14274b(this.roiRect, ((C3198V1) other).roiRect);
        }

        public final Rect getRoiRect() {
            return this.roiRect;
        }

        public int hashCode() {
            Rect rect = this.roiRect;
            if (rect == null) {
                return 0;
            }
            return rect.hashCode();
        }

        public String toString() {
            return "V1(roiRect=" + this.roiRect + ")";
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.vexfwk.param.VexFwkOcrRecognizeOptions$V2 */
    @Metadata(m14255d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions$V2;", "Lcom/samsung/android/vexfwk/param/VexFwkOcrRecognizeOptions;", OCRServiceConstant.KEY_PARAM_RUN_OPTIONS, "", "", "roiRect", "Landroid/graphics/Rect;", "<init>", "(Ljava/util/Map;Landroid/graphics/Rect;)V", "getRunOptions", "()Ljava/util/Map;", "getRoiRect", "()Landroid/graphics/Rect;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final /* data */ class C3199V2 extends VexFwkOcrRecognizeOptions {
        private final Rect roiRect;
        private final Map<String, String> runOptions;

        public /* synthetic */ C3199V2(Map map, Rect rect, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(map, (i11 & 2) != 0 ? null : rect);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ C3199V2 copy$default(C3199V2 c3199v2, Map map, Rect rect, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                map = c3199v2.runOptions;
            }
            if ((i11 & 2) != 0) {
                rect = c3199v2.roiRect;
            }
            return c3199v2.copy(map, rect);
        }

        public final Map<String, String> component1() {
            return this.runOptions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Rect getRoiRect() {
            return this.roiRect;
        }

        public final C3199V2 copy(Map<String, String> runOptions, Rect roiRect) {
            AbstractC6405j.m14278f(runOptions, "runOptions");
            return new C3199V2(runOptions, roiRect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof C3199V2)) {
                return false;
            }
            C3199V2 c3199v2 = (C3199V2) other;
            return AbstractC6405j.m14274b(this.runOptions, c3199v2.runOptions) && AbstractC6405j.m14274b(this.roiRect, c3199v2.roiRect);
        }

        public final Rect getRoiRect() {
            return this.roiRect;
        }

        public final Map<String, String> getRunOptions() {
            return this.runOptions;
        }

        public int hashCode() {
            int iHashCode = this.runOptions.hashCode() * 31;
            Rect rect = this.roiRect;
            return iHashCode + (rect == null ? 0 : rect.hashCode());
        }

        public String toString() {
            return "V2(runOptions=" + this.runOptions + ", roiRect=" + this.roiRect + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3199V2(Map<String, String> runOptions, Rect rect) {
            super(null);
            AbstractC6405j.m14278f(runOptions, "runOptions");
            this.runOptions = runOptions;
            this.roiRect = rect;
        }
    }

    public /* synthetic */ VexFwkOcrRecognizeOptions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private VexFwkOcrRecognizeOptions() {
    }
}

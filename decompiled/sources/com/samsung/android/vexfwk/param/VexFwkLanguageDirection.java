package com.samsung.android.vexfwk.param;

import com.samsung.android.ocr.AbstractC2834b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection;", "", "from", "", "to", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFrom", "()Ljava/lang/String;", "getTo", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final /* data */ class VexFwkLanguageDirection {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String from;
    private final String to;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0017¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "Lcom/samsung/android/vexfwk/param/VexFwkLanguageDirection;", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "toBuffer", "value", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<VexFwkLanguageDirection> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public VexFwkLanguageDirection fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            byte[] bArr = new byte[buffer.getInt()];
            buffer.get(bArr);
            Charset UTF_8 = StandardCharsets.UTF_8;
            AbstractC6405j.m14277e(UTF_8, "UTF_8");
            String str = new String(bArr, UTF_8);
            byte[] bArr2 = new byte[buffer.getInt()];
            buffer.get(bArr2);
            AbstractC6405j.m14277e(UTF_8, "UTF_8");
            return new VexFwkLanguageDirection(str, new String(bArr2, UTF_8));
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(VexFwkLanguageDirection value) {
            AbstractC6405j.m14278f(value, "value");
            String from = value.getFrom();
            Charset UTF_8 = StandardCharsets.UTF_8;
            int length = AbstractC8471a.m17564y(UTF_8, "UTF_8", from, UTF_8, "getBytes(...)").length + 8;
            String to = value.getTo();
            AbstractC6405j.m14277e(UTF_8, "UTF_8");
            byte[] bytes = to.getBytes(UTF_8);
            AbstractC6405j.m14277e(bytes, "getBytes(...)");
            ByteBuffer byteBufferOrder = allocateBuffer(length + bytes.length).order(ByteOrder.nativeOrder());
            byteBufferOrder.putInt(value.getFrom().length());
            String from2 = value.getFrom();
            AbstractC6405j.m14277e(UTF_8, "UTF_8");
            byte[] bytes2 = from2.getBytes(UTF_8);
            AbstractC6405j.m14277e(bytes2, "getBytes(...)");
            byteBufferOrder.put(bytes2);
            byteBufferOrder.putInt(value.getTo().length());
            byteBufferOrder.put(AbstractC8471a.m17564y(UTF_8, "UTF_8", value.getTo(), UTF_8, "getBytes(...)"));
            return byteBufferOrder;
        }
    }

    public VexFwkLanguageDirection(String from, String to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        this.from = from;
        this.to = to;
    }

    public static /* synthetic */ VexFwkLanguageDirection copy$default(VexFwkLanguageDirection vexFwkLanguageDirection, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vexFwkLanguageDirection.from;
        }
        if ((i11 & 2) != 0) {
            str2 = vexFwkLanguageDirection.to;
        }
        return vexFwkLanguageDirection.copy(str, str2);
    }

    public static VexFwkLanguageDirection fromBuffer(ByteBuffer byteBuffer) {
        return INSTANCE.fromBuffer(byteBuffer);
    }

    public static ByteBuffer toBuffer(VexFwkLanguageDirection vexFwkLanguageDirection) {
        return INSTANCE.toBuffer(vexFwkLanguageDirection);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    public final VexFwkLanguageDirection copy(String from, String to) {
        AbstractC6405j.m14278f(from, "from");
        AbstractC6405j.m14278f(to, "to");
        return new VexFwkLanguageDirection(from, to);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VexFwkLanguageDirection)) {
            return false;
        }
        VexFwkLanguageDirection vexFwkLanguageDirection = (VexFwkLanguageDirection) other;
        return AbstractC6405j.m14274b(this.from, vexFwkLanguageDirection.from) && AbstractC6405j.m14274b(this.to, vexFwkLanguageDirection.to);
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getTo() {
        return this.to;
    }

    public int hashCode() {
        return this.to.hashCode() + (this.from.hashCode() * 31);
    }

    public String toString() {
        return AbstractC2834b.m8494k("VexFwkLanguageDirection(from=", this.from, ", to=", this.to, ")");
    }
}

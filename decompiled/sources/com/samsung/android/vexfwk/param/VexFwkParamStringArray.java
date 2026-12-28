package com.samsung.android.vexfwk.param;

import com.samsung.android.ocr.AbstractC2834b;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkParamStringArray;", "", "<init>", "()V", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkParamStringArray {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0002\u0010\tJ\u001b\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/vexfwk/param/VexFwkParamStringArray$Companion;", "Lcom/samsung/android/vexfwk/param/VexFwkParamBaseBuffer;", "", "", "<init>", "()V", "fromBuffer", "buffer", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)[Ljava/lang/String;", "toBuffer", "value", "([Ljava/lang/String;)Ljava/nio/ByteBuffer;", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion extends VexFwkParamBaseBuffer<String[]> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public String[] fromBuffer(ByteBuffer buffer) {
            AbstractC6405j.m14278f(buffer, "buffer");
            if (buffer.remaining() < 4) {
                throw new IllegalStateException(AbstractC8471a.m17546g(buffer.remaining(), "Buffer underflow: not enough bytes for array size (need 4, have ", ")").toString());
            }
            int i11 = buffer.getInt();
            String[] strArr = new String[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                if (buffer.remaining() < 4) {
                    throw new IllegalStateException(AbstractC6317a.m14167k("Buffer underflow: not enough bytes for string length at index ", " (need 4, have ", ")", i12, buffer.remaining()).toString());
                }
                int i13 = buffer.getInt();
                if (i13 < 0) {
                    throw new IllegalStateException(AbstractC6317a.m14163g(i13, i12, "Invalid string length: ", " at index ").toString());
                }
                if (buffer.remaining() < i13) {
                    throw new IllegalStateException(AbstractC6317a.m14169m(AbstractC2834b.m8502s("Buffer underflow: not enough bytes for string data at index ", " (need ", ", have ", i12, i13), buffer.remaining(), ")").toString());
                }
                byte[] bArr = new byte[i13];
                buffer.get(bArr);
                Charset UTF_8 = StandardCharsets.UTF_8;
                AbstractC6405j.m14277e(UTF_8, "UTF_8");
                strArr[i12] = new String(bArr, UTF_8);
            }
            return strArr;
        }

        @Override // com.samsung.android.vexfwk.param.VexFwkParamBaseBuffer
        public ByteBuffer toBuffer(String[] value) {
            AbstractC6405j.m14278f(value, "value");
            ArrayList<byte[]> arrayList = new ArrayList(value.length);
            int length = 0;
            for (String str : value) {
                Charset charset = StandardCharsets.UTF_8;
                arrayList.add(AbstractC8471a.m17564y(charset, "UTF_8", str, charset, "getBytes(...)"));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                length += ((byte[]) it.next()).length + 4;
            }
            ByteBuffer byteBufferAllocateBuffer = allocateBuffer(4 + length);
            byteBufferAllocateBuffer.putInt(value.length);
            for (byte[] bArr : arrayList) {
                byteBufferAllocateBuffer.putInt(bArr.length);
                byteBufferAllocateBuffer.put(bArr);
            }
            return byteBufferAllocateBuffer;
        }
    }
}

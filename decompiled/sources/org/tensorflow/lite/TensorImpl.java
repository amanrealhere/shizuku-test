package org.tensorflow.lite;

import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import p004a3.AbstractC0073a;
import p545x9.AbstractC11893u;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
final class TensorImpl implements InterfaceC7967f {

    /* JADX INFO: renamed from: a */
    public long f33821a;

    /* JADX INFO: renamed from: b */
    public final EnumC7962a f33822b;

    /* JADX INFO: renamed from: c */
    public int[] f33823c;

    public TensorImpl(long j11) {
        EnumC7962a enumC7962a;
        this.f33821a = j11;
        int iDtype = dtype(j11);
        switch (iDtype) {
            case 1:
                enumC7962a = EnumC7962a.FLOAT32;
                break;
            case 2:
                enumC7962a = EnumC7962a.INT32;
                break;
            case 3:
                enumC7962a = EnumC7962a.UINT8;
                break;
            case 4:
                enumC7962a = EnumC7962a.INT64;
                break;
            case 5:
                enumC7962a = EnumC7962a.STRING;
                break;
            case 6:
                enumC7962a = EnumC7962a.BOOL;
                break;
            case 7:
                enumC7962a = EnumC7962a.INT16;
                break;
            case 8:
            default:
                throw new IllegalArgumentException(AbstractC8471a.m17546g(iDtype, "DataType error: DataType ", " is not recognized in Java."));
            case 9:
                enumC7962a = EnumC7962a.INT8;
                break;
        }
        this.f33822b = enumC7962a;
        this.f33823c = shape(j11);
        shapeSignature(j11);
        quantizationScale(j11);
        quantizationZeroPoint(j11);
    }

    private static native ByteBuffer buffer(long handle);

    private static native long create(long interpreterHandle, int tensorIndex, int subgraphIndex);

    private static native long createSignatureInputTensor(long signatureRunnerHandle, String inputName);

    private static native long createSignatureOutputTensor(long signatureRunnerHandle, String outputName);

    /* JADX INFO: renamed from: d */
    public static int m17020d(Object obj) {
        if (obj == null || !obj.getClass().isArray()) {
            return 0;
        }
        if (Array.getLength(obj) != 0) {
            return m17020d(Array.get(obj, 0)) + 1;
        }
        throw new IllegalArgumentException("Array lengths cannot be 0.");
    }

    private static native void delete(long handle);

    private static native int dtype(long handle);

    /* JADX INFO: renamed from: g */
    public static void m17021g(Object obj, int i11, int[] iArr) {
        if (i11 == iArr.length) {
            return;
        }
        int length = Array.getLength(obj);
        int i12 = iArr[i11];
        if (i12 == 0) {
            iArr[i11] = length;
        } else if (i12 != length) {
            throw new IllegalArgumentException(String.format("Mismatched lengths (%d and %d) in dimension %d", Integer.valueOf(iArr[i11]), Integer.valueOf(length), Integer.valueOf(i11)));
        }
        int i13 = i11 + 1;
        if (i13 == iArr.length) {
            return;
        }
        for (int i14 = 0; i14 < length; i14++) {
            m17021g(Array.get(obj, i14), i13, iArr);
        }
    }

    /* JADX INFO: renamed from: h */
    public static TensorImpl m17022h(int i11, long j11) {
        return new TensorImpl(create(j11, i11, 0));
    }

    private static native boolean hasDelegateBufferHandle(long handle);

    private static native int index(long handle);

    private static native String name(long handle);

    private static native int numBytes(long handle);

    private static native float quantizationScale(long handle);

    private static native int quantizationZeroPoint(long handle);

    private static native void readMultiDimensionalArray(long handle, Object dst);

    private static native int[] shape(long handle);

    private static native int[] shapeSignature(long handle);

    private static native void writeDirectBuffer(long handle, Buffer src);

    private static native void writeMultiDimensionalArray(long handle, Object src);

    private static native void writeScalar(long handle, Object src);

    @Override // org.tensorflow.lite.InterfaceC7967f
    /* JADX INFO: renamed from: a */
    public final int[] mo17023a() {
        return this.f33823c;
    }

    /* JADX INFO: renamed from: b */
    public final ByteBuffer m17024b() {
        return buffer(this.f33821a).order(ByteOrder.nativeOrder());
    }

    /* JADX INFO: renamed from: c */
    public final void m17025c() {
        delete(this.f33821a);
        this.f33821a = 0L;
    }

    /* JADX INFO: renamed from: e */
    public final int[] m17026e(Object obj) {
        int iM17020d = m17020d(obj);
        if (this.f33822b == EnumC7962a.STRING) {
            Class<?> componentType = obj.getClass();
            if (componentType.isArray()) {
                while (componentType.isArray()) {
                    componentType = componentType.getComponentType();
                }
                if (Byte.TYPE.equals(componentType)) {
                    iM17020d--;
                }
            }
        }
        int[] iArr = new int[iM17020d];
        m17021g(obj, 0, iArr);
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public final void m17027f(Object obj) {
        if (obj == null) {
            if (!hasDelegateBufferHandle(this.f33821a)) {
                throw new IllegalArgumentException("Null outputs are allowed only if the Tensor is bound to a buffer handle.");
            }
            return;
        }
        m17030k(obj);
        boolean z9 = obj instanceof Buffer;
        if (z9) {
            int iNumBytes = numBytes(this.f33821a);
            boolean z11 = obj instanceof ByteBuffer;
            int iCapacity = ((Buffer) obj).capacity();
            if (!z11) {
                iCapacity *= this.f33822b.m17031a();
            }
            if (iNumBytes > iCapacity) {
                throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with %d bytes to a Java Buffer with %d bytes.", name(this.f33821a), Integer.valueOf(iNumBytes), Integer.valueOf(iCapacity)));
            }
        } else {
            int[] iArrM17026e = m17026e(obj);
            if (!Arrays.equals(iArrM17026e, this.f33823c)) {
                throw new IllegalArgumentException(AbstractC0073a.m167s(AbstractC8471a.m17555p("Cannot copy from a TensorFlowLite tensor (", name(this.f33821a), ") with shape ", Arrays.toString(this.f33823c), " to a Java object with shape "), Arrays.toString(iArrM17026e), "."));
            }
        }
        if (!z9) {
            readMultiDimensionalArray(this.f33821a, obj);
            return;
        }
        Buffer buffer = (Buffer) obj;
        if (buffer instanceof ByteBuffer) {
            ((ByteBuffer) buffer).put(m17024b());
            return;
        }
        if (buffer instanceof FloatBuffer) {
            ((FloatBuffer) buffer).put(m17024b().asFloatBuffer());
            return;
        }
        if (buffer instanceof LongBuffer) {
            ((LongBuffer) buffer).put(m17024b().asLongBuffer());
            return;
        }
        if (buffer instanceof IntBuffer) {
            ((IntBuffer) buffer).put(m17024b().asIntBuffer());
        } else if (buffer instanceof ShortBuffer) {
            ((ShortBuffer) buffer).put(m17024b().asShortBuffer());
        } else {
            throw new IllegalArgumentException("Unexpected output buffer type: " + buffer);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m17028i() {
        this.f33823c = shape(this.f33821a);
    }

    /* JADX INFO: renamed from: j */
    public final void m17029j(Object obj) {
        if (obj == null) {
            if (!hasDelegateBufferHandle(this.f33821a)) {
                throw new IllegalArgumentException("Null inputs are allowed only if the Tensor is bound to a buffer handle.");
            }
            return;
        }
        m17030k(obj);
        boolean z9 = obj instanceof Buffer;
        EnumC7962a enumC7962a = this.f33822b;
        if (z9) {
            int iNumBytes = numBytes(this.f33821a);
            boolean z11 = obj instanceof ByteBuffer;
            int iCapacity = ((Buffer) obj).capacity();
            if (!z11) {
                iCapacity *= enumC7962a.m17031a();
            }
            if (iNumBytes != iCapacity) {
                throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with %d bytes from a Java Buffer with %d bytes.", name(this.f33821a), Integer.valueOf(iNumBytes), Integer.valueOf(iCapacity)));
            }
        } else {
            int[] iArrM17026e = m17026e(obj);
            if (!Arrays.equals(iArrM17026e, this.f33823c)) {
                throw new IllegalArgumentException(AbstractC0073a.m167s(AbstractC8471a.m17555p("Cannot copy to a TensorFlowLite tensor (", name(this.f33821a), ") with shape ", Arrays.toString(this.f33823c), " from a Java object with shape "), Arrays.toString(iArrM17026e), "."));
            }
        }
        if (!z9) {
            if (enumC7962a == EnumC7962a.STRING && this.f33823c.length == 0) {
                writeScalar(this.f33821a, obj);
                return;
            } else if (obj.getClass().isArray()) {
                writeMultiDimensionalArray(this.f33821a, obj);
                return;
            } else {
                writeScalar(this.f33821a, obj);
                return;
            }
        }
        Buffer buffer = (Buffer) obj;
        if (buffer instanceof ByteBuffer) {
            ByteBuffer byteBuffer = (ByteBuffer) buffer;
            if (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.f33821a, buffer);
                return;
            } else {
                m17024b().put(byteBuffer);
                return;
            }
        }
        if (buffer instanceof LongBuffer) {
            LongBuffer longBuffer = (LongBuffer) buffer;
            if (longBuffer.isDirect() && longBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.f33821a, buffer);
                return;
            } else {
                m17024b().asLongBuffer().put(longBuffer);
                return;
            }
        }
        if (buffer instanceof FloatBuffer) {
            FloatBuffer floatBuffer = (FloatBuffer) buffer;
            if (floatBuffer.isDirect() && floatBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.f33821a, buffer);
                return;
            } else {
                m17024b().asFloatBuffer().put(floatBuffer);
                return;
            }
        }
        if (buffer instanceof IntBuffer) {
            IntBuffer intBuffer = (IntBuffer) buffer;
            if (intBuffer.isDirect() && intBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.f33821a, buffer);
                return;
            } else {
                m17024b().asIntBuffer().put(intBuffer);
                return;
            }
        }
        if (!(buffer instanceof ShortBuffer)) {
            throw new IllegalArgumentException("Unexpected input buffer type: " + buffer);
        }
        ShortBuffer shortBuffer = (ShortBuffer) buffer;
        if (shortBuffer.isDirect() && shortBuffer.order() == ByteOrder.nativeOrder()) {
            writeDirectBuffer(this.f33821a, buffer);
        } else {
            m17024b().asShortBuffer().put(shortBuffer);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m17030k(Object obj) {
        EnumC7962a enumC7962a;
        if (obj instanceof ByteBuffer) {
            return;
        }
        Class<?> componentType = obj.getClass();
        boolean zIsArray = componentType.isArray();
        EnumC7962a enumC7962a2 = this.f33822b;
        if (!zIsArray) {
            if (Float.class.equals(componentType) || (obj instanceof FloatBuffer)) {
                enumC7962a = EnumC7962a.FLOAT32;
            } else if (Integer.class.equals(componentType) || (obj instanceof IntBuffer)) {
                enumC7962a = EnumC7962a.INT32;
            } else if (Short.class.equals(componentType) || (obj instanceof ShortBuffer)) {
                enumC7962a = EnumC7962a.INT16;
            } else if (Byte.class.equals(componentType)) {
                enumC7962a = EnumC7962a.UINT8;
            } else if (Long.class.equals(componentType) || (obj instanceof LongBuffer)) {
                enumC7962a = EnumC7962a.INT64;
            } else {
                if (!Boolean.class.equals(componentType)) {
                    if (String.class.equals(componentType)) {
                        enumC7962a = EnumC7962a.STRING;
                    }
                    throw new IllegalArgumentException("DataType error: cannot resolve DataType of ".concat(obj.getClass().getName()));
                }
                enumC7962a = EnumC7962a.BOOL;
            }
            if (enumC7962a != enumC7962a2) {
                return;
            } else {
                return;
            }
        }
        while (componentType.isArray()) {
            componentType = componentType.getComponentType();
        }
        if (Float.TYPE.equals(componentType)) {
            enumC7962a = EnumC7962a.FLOAT32;
        } else if (Integer.TYPE.equals(componentType)) {
            enumC7962a = EnumC7962a.INT32;
        } else if (Short.TYPE.equals(componentType)) {
            enumC7962a = EnumC7962a.INT16;
        } else if (Byte.TYPE.equals(componentType)) {
            enumC7962a = EnumC7962a.STRING;
            if (enumC7962a2 != enumC7962a) {
                enumC7962a = EnumC7962a.UINT8;
            }
        } else if (Long.TYPE.equals(componentType)) {
            enumC7962a = EnumC7962a.INT64;
        } else {
            if (!Boolean.TYPE.equals(componentType)) {
                if (String.class.equals(componentType)) {
                    enumC7962a = EnumC7962a.STRING;
                }
                throw new IllegalArgumentException("DataType error: cannot resolve DataType of ".concat(obj.getClass().getName()));
            }
            enumC7962a = EnumC7962a.BOOL;
        }
        if (enumC7962a != enumC7962a2 || AbstractC11893u.m21290a(enumC7962a).equals(AbstractC11893u.m21290a(enumC7962a2))) {
            return;
        }
        throw new IllegalArgumentException("Cannot convert between a TensorFlowLite tensor with type " + enumC7962a2 + " and a Java object of type " + obj.getClass().getName() + " (which is compatible with the TensorFlowLite type " + enumC7962a + ").");
    }
}

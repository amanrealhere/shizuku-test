package org.tensorflow.lite;

import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k50.C6326a;
import org.tensorflow.lite.annotations.UsedByReflection;
import org.tensorflow.lite.nnapi.NnApiDelegateImpl;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
class NativeInterpreterWrapper implements AutoCloseable {

    /* JADX INFO: renamed from: H */
    public boolean f33807H;

    /* JADX INFO: renamed from: L */
    public final ArrayList f33808L;

    /* JADX INFO: renamed from: M */
    public final ArrayList f33809M;

    /* JADX INFO: renamed from: a */
    public long f33810a;

    /* JADX INFO: renamed from: b */
    public long f33811b;

    /* JADX INFO: renamed from: c */
    public long f33812c;

    /* JADX INFO: renamed from: d */
    public long f33813d;

    /* JADX INFO: renamed from: e */
    public MappedByteBuffer f33814e;

    /* JADX INFO: renamed from: f */
    public final TensorImpl[] f33815f;

    @UsedByReflection
    private long inferenceDurationNanoseconds = -1;

    /* JADX INFO: renamed from: s */
    public final TensorImpl[] f33816s;

    public NativeInterpreterWrapper(MappedByteBuffer mappedByteBuffer, C7965d c7965d) {
        this.f33813d = 0L;
        this.f33807H = false;
        ArrayList<InterfaceC7964c> arrayList = new ArrayList();
        this.f33808L = arrayList;
        this.f33809M = new ArrayList();
        TensorFlowLite.m17019a();
        this.f33814e = mappedByteBuffer;
        long jCreateErrorReporter = createErrorReporter(512);
        long jCreateModelWithBuffer = createModelWithBuffer(this.f33814e, jCreateErrorReporter);
        ArrayList arrayList2 = (ArrayList) c7965d.f33829e;
        this.f33810a = jCreateErrorReporter;
        this.f33812c = jCreateModelWithBuffer;
        ArrayList arrayList3 = new ArrayList();
        int i11 = c7965d.f33825a;
        Boolean bool = (Boolean) c7965d.f33827c;
        long jCreateInterpreter = createInterpreter(jCreateModelWithBuffer, jCreateErrorReporter, i11, bool == null || bool.booleanValue(), arrayList3);
        this.f33811b = jCreateInterpreter;
        if (hasUnresolvedFlexOp(jCreateInterpreter)) {
            List listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            InterfaceC7964c interfaceC7964c = null;
            try {
                Class<?> cls = Class.forName("org.tensorflow.lite.flex.FlexDelegate");
                Iterator it = listUnmodifiableList.iterator();
                do {
                    if (!it.hasNext()) {
                        interfaceC7964c = (InterfaceC7964c) cls.getConstructor(null).newInstance(null);
                        break;
                    }
                } while (!cls.isInstance((InterfaceC7964c) it.next()));
            } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            }
            if (interfaceC7964c != null) {
                this.f33809M.add(interfaceC7964c);
                arrayList.add(interfaceC7964c);
            }
        }
        for (InterfaceC7964c interfaceC7964c2 : Collections.unmodifiableList(arrayList2)) {
            if (((EnumC7966e) c7965d.f33826b) != EnumC7966e.FROM_APPLICATION_ONLY && !(interfaceC7964c2 instanceof C6326a)) {
                throw new IllegalArgumentException("Instantiated delegates (other than NnApiDelegate) are not allowed when using TF Lite from Google Play Services. Please use InterpreterApi.Options.addDelegateFactory() with an appropriate DelegateFactory instead.");
            }
            arrayList.add(interfaceC7964c2);
        }
        Iterator it2 = Collections.unmodifiableList((ArrayList) c7965d.f33830f).iterator();
        if (it2.hasNext()) {
            throw AbstractC2834b.m8490g(it2);
        }
        new InterpreterFactoryImpl();
        for (InterfaceC7964c interfaceC7964c3 : arrayList) {
            if (interfaceC7964c3 instanceof C6326a) {
                C6326a c6326a = (C6326a) interfaceC7964c3;
                c6326a.f27948b = new NnApiDelegateImpl(c6326a.f27947a);
                c6326a.f27949c = true;
            }
        }
        arrayList3.ensureCapacity(arrayList.size());
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Long.valueOf(((InterfaceC7964c) it3.next()).getNativeHandle()));
        }
        if (!arrayList3.isEmpty()) {
            delete(0L, 0L, this.f33811b);
            int i12 = c7965d.f33825a;
            Boolean bool2 = (Boolean) c7965d.f33827c;
            this.f33811b = createInterpreter(jCreateModelWithBuffer, jCreateErrorReporter, i12, bool2 == null || bool2.booleanValue(), arrayList3);
        }
        Boolean bool3 = (Boolean) c7965d.f33828d;
        if (bool3 != null && bool3.booleanValue()) {
            this.f33813d = createCancellationFlag(this.f33811b);
        }
        this.f33815f = new TensorImpl[getInputCount(this.f33811b)];
        this.f33816s = new TensorImpl[getOutputCount(this.f33811b)];
        allocateTensors(this.f33811b, jCreateErrorReporter);
        this.f33807H = true;
    }

    private static native long allocateTensors(long interpreterHandle, long errorHandle);

    private static native void allowBufferHandleOutput(long interpreterHandle, boolean allow);

    private static native void allowFp16PrecisionForFp32(long interpreterHandle, boolean allow);

    private static native long createCancellationFlag(long interpreterHandle);

    private static native long createErrorReporter(int size);

    private static native long createInterpreter(long modelHandle, long errorHandle, int numThreads, boolean useXnnpack, List<Long> delegateHandles);

    private static native long createModel(String modelPathOrBuffer, long errorHandle);

    private static native long createModelWithBuffer(ByteBuffer modelBuffer, long errorHandle);

    private static native void delete(long errorHandle, long modelHandle, long interpreterHandle);

    private static native long deleteCancellationFlag(long cancellationFlagHandle);

    private static native int getExecutionPlanLength(long interpreterHandle);

    private static native int getInputCount(long interpreterHandle);

    private static native String[] getInputNames(long interpreterHandle);

    private static native int getInputTensorIndex(long interpreterHandle, int inputIdx);

    private static native int getOutputCount(long interpreterHandle);

    private static native String[] getOutputNames(long interpreterHandle);

    private static native int getOutputTensorIndex(long interpreterHandle, int outputIdx);

    private static native String[] getSignatureKeys(long interpreterHandle);

    private static native boolean hasUnresolvedFlexOp(long interpreterHandle);

    private static native boolean resizeInput(long interpreterHandle, long errorHandle, int inputIdx, int[] dims, boolean strict);

    private static native void run(long interpreterHandle, long errorHandle);

    private static native void setCancelled(long interpreterHandle, long cancellationFlagHandle, boolean value);

    /* JADX INFO: renamed from: a */
    public final TensorImpl m17014a(int i11) {
        if (i11 >= 0) {
            TensorImpl[] tensorImplArr = this.f33815f;
            if (i11 < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i11];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j11 = this.f33811b;
                TensorImpl tensorImplM17022h = TensorImpl.m17022h(getInputTensorIndex(j11, i11), j11);
                tensorImplArr[i11] = tensorImplM17022h;
                return tensorImplM17022h;
            }
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid input Tensor index: "));
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        int i11 = 0;
        while (true) {
            TensorImpl[] tensorImplArr = this.f33815f;
            if (i11 >= tensorImplArr.length) {
                break;
            }
            TensorImpl tensorImpl = tensorImplArr[i11];
            if (tensorImpl != null) {
                tensorImpl.m17025c();
                this.f33815f[i11] = null;
            }
            i11++;
        }
        int i12 = 0;
        while (true) {
            TensorImpl[] tensorImplArr2 = this.f33816s;
            if (i12 >= tensorImplArr2.length) {
                break;
            }
            TensorImpl tensorImpl2 = tensorImplArr2[i12];
            if (tensorImpl2 != null) {
                tensorImpl2.m17025c();
                this.f33816s[i12] = null;
            }
            i12++;
        }
        delete(this.f33810a, this.f33812c, this.f33811b);
        deleteCancellationFlag(this.f33813d);
        this.f33810a = 0L;
        this.f33812c = 0L;
        this.f33811b = 0L;
        this.f33813d = 0L;
        this.f33814e = null;
        this.f33807H = false;
        this.f33808L.clear();
        ArrayList arrayList = this.f33809M;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC7964c) it.next()).close();
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: d */
    public final TensorImpl m17015d(int i11) {
        if (i11 >= 0) {
            TensorImpl[] tensorImplArr = this.f33816s;
            if (i11 < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i11];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j11 = this.f33811b;
                TensorImpl tensorImplM17022h = TensorImpl.m17022h(getOutputTensorIndex(j11, i11), j11);
                tensorImplArr[i11] = tensorImplM17022h;
                return tensorImplM17022h;
            }
        }
        throw new IllegalArgumentException(AbstractC8471a.m17545f(i11, "Invalid output Tensor index: "));
    }

    /* JADX INFO: renamed from: e */
    public final String[] m17016e() {
        return getSignatureKeys(this.f33811b);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    /* JADX INFO: renamed from: h */
    public final void m17017h(Object[] objArr, HashMap map) {
        boolean z9;
        int[] iArr;
        this.inferenceDurationNanoseconds = -1L;
        if (objArr.length == 0) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        for (int i11 = 0; i11 < objArr.length; i11++) {
            TensorImpl tensorImplM17014a = m17014a(i11);
            Object obj = objArr[i11];
            if (obj == null || (obj instanceof Buffer)) {
                iArr = null;
            } else {
                tensorImplM17014a.m17030k(obj);
                int[] iArrM17026e = tensorImplM17014a.m17026e(obj);
                if (Arrays.equals(tensorImplM17014a.f33823c, iArrM17026e)) {
                    iArr = null;
                } else {
                    iArr = iArrM17026e;
                }
            }
            if (iArr != null && resizeInput(this.f33811b, this.f33810a, i11, iArr, false)) {
                this.f33807H = false;
                TensorImpl tensorImpl = this.f33815f[i11];
                if (tensorImpl != null) {
                    tensorImpl.m17028i();
                }
            }
        }
        if (this.f33807H) {
            z9 = false;
        } else {
            z9 = true;
            this.f33807H = true;
            allocateTensors(this.f33811b, this.f33810a);
            for (TensorImpl tensorImpl2 : this.f33816s) {
                if (tensorImpl2 != null) {
                    tensorImpl2.m17028i();
                }
            }
        }
        for (int i12 = 0; i12 < objArr.length; i12++) {
            m17014a(i12).m17029j(objArr[i12]);
        }
        long jNanoTime = System.nanoTime();
        run(this.f33811b, this.f33810a);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (z9) {
            for (TensorImpl tensorImpl3 : this.f33816s) {
                if (tensorImpl3 != null) {
                    tensorImpl3.m17028i();
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                m17015d(((Integer) entry.getKey()).intValue()).m17027f(entry.getValue());
            }
        }
        this.inferenceDurationNanoseconds = jNanoTime2;
    }

    /* JADX INFO: renamed from: j */
    public final void m17018j() {
        long j11 = this.f33813d;
        if (j11 == 0) {
            throw new IllegalStateException("Cannot cancel the inference. Have you called InterpreterApi.Options.setCancellable?");
        }
        setCancelled(this.f33811b, j11, true);
    }
}

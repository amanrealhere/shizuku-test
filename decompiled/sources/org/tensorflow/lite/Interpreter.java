package org.tensorflow.lite;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Interpreter implements AutoCloseable {

    /* JADX INFO: renamed from: a */
    public NativeInterpreterWrapperExperimental f33806a;

    public Interpreter(MappedByteBuffer mappedByteBuffer, C7965d c7965d) {
        NativeInterpreterWrapperExperimental nativeInterpreterWrapperExperimental = new NativeInterpreterWrapperExperimental(mappedByteBuffer, c7965d);
        this.f33806a = nativeInterpreterWrapperExperimental;
        nativeInterpreterWrapperExperimental.m17016e();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC7967f m17009a() {
        NativeInterpreterWrapperExperimental nativeInterpreterWrapperExperimental = this.f33806a;
        if (nativeInterpreterWrapperExperimental != null) {
            return nativeInterpreterWrapperExperimental.m17014a(0);
        }
        throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        NativeInterpreterWrapperExperimental nativeInterpreterWrapperExperimental = this.f33806a;
        if (nativeInterpreterWrapperExperimental != null) {
            nativeInterpreterWrapperExperimental.close();
            this.f33806a = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC7967f m17010d() {
        NativeInterpreterWrapperExperimental nativeInterpreterWrapperExperimental = this.f33806a;
        if (nativeInterpreterWrapperExperimental != null) {
            return nativeInterpreterWrapperExperimental.m17015d(0);
        }
        throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
    }

    /* JADX INFO: renamed from: e */
    public final void m17011e(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        HashMap map = new HashMap();
        map.put(0, byteBuffer2);
        m17012h(new Object[]{byteBuffer}, map);
    }

    public final void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m17012h(Object[] objArr, HashMap map) {
        NativeInterpreterWrapperExperimental nativeInterpreterWrapperExperimental = this.f33806a;
        if (nativeInterpreterWrapperExperimental == null) {
            throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
        }
        nativeInterpreterWrapperExperimental.m17017h(objArr, map);
    }

    /* JADX INFO: renamed from: j */
    public final void m17013j() {
        this.f33806a.m17018j();
    }
}

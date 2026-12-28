package p233j4;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: j4.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C6040a0 implements InterfaceC6039a {

    /* JADX INFO: renamed from: a */
    public final File f26982a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6088v0 f26983b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f26984c;

    public C6040a0(File file, InterfaceC6088v0 serializer) {
        AbstractC6405j.m14278f(serializer, "serializer");
        this.f26982a = file;
        this.f26983b = serializer;
        this.f26984c = new AtomicBoolean(false);
    }

    @Override // p233j4.InterfaceC6039a
    public final void close() {
        this.f26984c.set(true);
    }
}

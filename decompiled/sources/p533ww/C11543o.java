package p533ww;

import kotlin.jvm.internal.AbstractC6405j;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: ww.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C11543o implements ReadWriteProperty {

    /* JADX INFO: renamed from: a */
    public Object f44600a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11544p f44601b;

    public C11543o(Object obj, C11544p c11544p) {
        this.f44601b = c11544p;
        this.f44600a = obj;
    }

    @Override // kotlin.properties.ReadWriteProperty
    /* JADX INFO: renamed from: c */
    public final void mo11622c(Object obj, KProperty property) {
        AbstractC6405j.m14278f(property, "property");
        AbstractC6405j.m14278f(property, "property");
        if (this.f44601b.f44627a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
        this.f44600a = obj;
        AbstractC6405j.m14278f(property, "property");
    }

    @Override // p128ev.InterfaceC4306a
    /* JADX INFO: renamed from: g */
    public final Object mo11628g(Object obj, KProperty property) {
        AbstractC6405j.m14278f(property, "property");
        return this.f44600a;
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.f44600a + ')';
    }
}

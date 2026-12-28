package mr;

import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.InterfaceC0528d1;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import java.util.Map;
import p191hb.C5374f;
import p541x4.C11613c;

/* JADX INFO: renamed from: mr.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C7301f implements InterfaceC0528d1 {

    /* JADX INFO: renamed from: d */
    public static final C5374f f30864d = new C5374f(12);

    /* JADX INFO: renamed from: a */
    public final Map f30865a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0528d1 f30866b;

    /* JADX INFO: renamed from: c */
    public final C7298c f30867c;

    public C7301f(Map map, InterfaceC0528d1 interfaceC0528d1, ViewModelComponentBuilder viewModelComponentBuilder) {
        this.f30865a = map;
        this.f30866b = interfaceC0528d1;
        this.f30867c = new C7298c(0, viewModelComponentBuilder);
    }

    @Override // androidx.lifecycle.InterfaceC0528d1
    /* JADX INFO: renamed from: a */
    public final AbstractC0522b1 mo1337a(Class cls) {
        if (this.f30865a.containsKey(cls)) {
            throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
        }
        return this.f30866b.mo1337a(cls);
    }

    @Override // androidx.lifecycle.InterfaceC0528d1
    /* JADX INFO: renamed from: c */
    public final AbstractC0522b1 mo1491c(Class cls, C11613c c11613c) {
        return this.f30865a.containsKey(cls) ? this.f30867c.mo1491c(cls, c11613c) : this.f30866b.mo1491c(cls, c11613c);
    }
}

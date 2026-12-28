package s50;

import gd.C5130a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import p504vm.C10762a;
import p610zc.C13107k;
import q00.C8473c;
import r50.AbstractC8868j;
import r50.InterfaceC8870k;

/* JADX INFO: renamed from: s50.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9412a extends AbstractC8868j {

    /* JADX INFO: renamed from: a */
    public final C13107k f38772a;

    public C9412a(C13107k c13107k) {
        this.f38772a = c13107k;
    }

    @Override // r50.AbstractC8868j
    /* JADX INFO: renamed from: a */
    public final InterfaceC8870k mo18135a(Type type) {
        C5130a<?> c5130a = C5130a.get(type);
        C13107k c13107k = this.f38772a;
        return new C9413b(c13107k, c13107k.m22573f(c5130a));
    }

    @Override // r50.AbstractC8868j
    /* JADX INFO: renamed from: b */
    public final InterfaceC8870k mo18136b(Type type, Annotation[] annotationArr, C10762a c10762a) {
        C5130a<?> c5130a = C5130a.get(type);
        C13107k c13107k = this.f38772a;
        return new C8473c(26, c13107k, c13107k.m22573f(c5130a));
    }
}

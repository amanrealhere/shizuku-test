package cd;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p193hd.C5412a;
import p193hd.C5414c;
import p193hd.EnumC5413b;
import p610zc.AbstractC13102g0;
import p610zc.C13107k;

/* JADX INFO: renamed from: cd.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1629b extends AbstractC13102g0 {

    /* JADX INFO: renamed from: c */
    public static final C1626a f6577c = new C1626a();

    /* JADX INFO: renamed from: a */
    public final Class f6578a;

    /* JADX INFO: renamed from: b */
    public final C1662m f6579b;

    public C1629b(C13107k c13107k, AbstractC13102g0 abstractC13102g0, Class cls) {
        this.f6579b = new C1662m(c13107k, abstractC13102g0, cls, 2);
        this.f6578a = cls;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: b */
    public final Object mo2771b(C5412a c5412a) throws IOException {
        if (c5412a.mo3509g0() == EnumC5413b.NULL) {
            c5412a.mo3505W();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c5412a.mo3506a();
        while (c5412a.mo3522y()) {
            arrayList.add(this.f6579b.f6653c.mo2771b(c5412a));
        }
        c5412a.mo3510j();
        int size = arrayList.size();
        Class cls = this.f6578a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i11 = 0; i11 < size; i11++) {
            Array.set(objNewInstance, i11, arrayList.get(i11));
        }
        return objNewInstance;
    }

    @Override // p610zc.AbstractC13102g0
    /* JADX INFO: renamed from: c */
    public final void mo2772c(C5414c c5414c, Object obj) throws IOException {
        if (obj == null) {
            c5414c.mo3536t();
            return;
        }
        c5414c.mo3531d();
        int length = Array.getLength(obj);
        for (int i11 = 0; i11 < length; i11++) {
            this.f6579b.mo2772c(c5414c, Array.get(obj, i11));
        }
        c5414c.mo3533j();
    }
}

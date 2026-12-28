package kotlin.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.KClass;
import p081d2.C3778o;
import p180h0.C5210j;
import p224iv.InterfaceC5838e;
import p224iv.InterfaceC5840f;
import p224iv.InterfaceC5845i;
import p224iv.InterfaceC5847k;
import p224iv.InterfaceC5854r;
import p224iv.InterfaceC5856t;
import p224iv.InterfaceC5857u;

/* JADX INFO: renamed from: kotlin.jvm.internal.v */
/* JADX INFO: loaded from: classes2.dex */
public class C6417v {
    /* JADX INFO: renamed from: a */
    public InterfaceC5840f mo14286a(AbstractC6402g abstractC6402g) {
        return abstractC6402g;
    }

    /* JADX INFO: renamed from: b */
    public KClass mo14287b(Class cls) {
        return new C6400e(cls);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC5838e mo14288c(Class cls) {
        return new C6409n(cls);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC5845i mo14289d(C3778o c3778o) {
        return c3778o;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC5847k mo14290e(C6407l c6407l) {
        return c6407l;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC5854r mo14291f(C5210j c5210j) {
        return c5210j;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC5856t mo14292g(C6410o c6410o) {
        return c6410o;
    }

    /* JADX INFO: renamed from: h */
    public String mo14293h(InterfaceC6401f interfaceC6401f) {
        String string = interfaceC6401f.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    /* JADX INFO: renamed from: i */
    public String mo14294i(AbstractC6406k abstractC6406k) {
        return mo14293h(abstractC6406k);
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC5857u mo14295j(KClass kClass) {
        List list = Collections.EMPTY_LIST;
        return new C6396a0(kClass);
    }
}

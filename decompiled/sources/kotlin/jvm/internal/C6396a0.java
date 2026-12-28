package kotlin.jvm.internal;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.KClass;
import mu.AbstractC7332o;
import p195hi.C5422b;
import p224iv.InterfaceC5836d;
import p224iv.InterfaceC5857u;
import p474u9.AbstractC10177l0;
import p578y9.AbstractC12670uf;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: kotlin.jvm.internal.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6396a0 implements InterfaceC5857u {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5836d f28143a;

    /* JADX INFO: renamed from: b */
    public final List f28144b;

    public C6396a0(InterfaceC5836d classifier) {
        List arguments = Collections.EMPTY_LIST;
        AbstractC6405j.m14278f(classifier, "classifier");
        AbstractC6405j.m14278f(arguments, "arguments");
        this.f28143a = classifier;
        this.f28144b = arguments;
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: a */
    public final boolean mo13404a() {
        return false;
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: d */
    public final List mo13405d() {
        return this.f28144b;
    }

    @Override // p224iv.InterfaceC5857u
    /* JADX INFO: renamed from: e */
    public final InterfaceC5836d mo13406e() {
        return this.f28143a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6396a0)) {
            return false;
        }
        if (!AbstractC6405j.m14274b(this.f28143a, ((C6396a0) obj).f28143a)) {
            return false;
        }
        List list = Collections.EMPTY_LIST;
        return AbstractC6405j.m14274b(list, list);
    }

    /* JADX INFO: renamed from: f */
    public final String m14263f(boolean z9) {
        String name;
        InterfaceC5836d interfaceC5836d = this.f28143a;
        KClass kClass = interfaceC5836d instanceof KClass ? (KClass) interfaceC5836d : null;
        Class clsM22192b = kClass != null ? AbstractC12670uf.m22192b(kClass) : null;
        if (clsM22192b == null) {
            name = interfaceC5836d.toString();
        } else if (clsM22192b.isArray()) {
            if (clsM22192b.equals(boolean[].class)) {
                name = "kotlin.BooleanArray";
            } else if (clsM22192b.equals(char[].class)) {
                name = "kotlin.CharArray";
            } else if (clsM22192b.equals(byte[].class)) {
                name = "kotlin.ByteArray";
            } else if (clsM22192b.equals(short[].class)) {
                name = "kotlin.ShortArray";
            } else if (clsM22192b.equals(int[].class)) {
                name = "kotlin.IntArray";
            } else if (clsM22192b.equals(float[].class)) {
                name = "kotlin.FloatArray";
            } else if (clsM22192b.equals(long[].class)) {
                name = "kotlin.LongArray";
            } else {
                name = clsM22192b.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
            }
        } else if (z9 && clsM22192b.isPrimitive()) {
            AbstractC6405j.m14276d(interfaceC5836d, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = AbstractC12670uf.m22193c((KClass) interfaceC5836d).getName();
        } else {
            name = clsM22192b.getName();
        }
        List list = Collections.EMPTY_LIST;
        return AbstractC10177l0.m19442h(name, list.isEmpty() ? "" : AbstractC7332o.m15727O(list, ArcCommonLog.TAG_COMMA, "<", ">", new C5422b(8, this), 24), "");
    }

    public final int hashCode() {
        return Integer.hashCode(0) + AbstractC8471a.m17541b(this.f28143a.hashCode() * 31, 31, Collections.EMPTY_LIST);
    }

    public final String toString() {
        return m14263f(false) + " (Kotlin reflection is not available)";
    }
}

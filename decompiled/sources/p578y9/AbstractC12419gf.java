package p578y9;

import androidx.lifecycle.C0533f0;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p034bl.C1140a;
import p606z6.C13035f0;
import p606z6.C13042j;

/* JADX INFO: renamed from: y9.gf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12419gf {
    /* JADX INFO: renamed from: a */
    public static final C13035f0 m21939a(C13042j tracer, String label, Executor executor, Function0 function0) {
        AbstractC6405j.m14278f(tracer, "tracer");
        AbstractC6405j.m14278f(label, "label");
        AbstractC6405j.m14278f(executor, "executor");
        C0533f0 c0533f0 = new C0533f0(C13035f0.f48175c);
        return new C13035f0(c0533f0, AbstractC12723xe.m22240a(new C1140a(executor, tracer, label, function0, c0533f0)));
    }
}

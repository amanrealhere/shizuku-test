package gt;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import p522w9.AbstractC10951a1;

/* JADX INFO: renamed from: gt.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5161c {

    /* JADX INFO: renamed from: e */
    public static final ArrayList f24149e = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final C5165g f24150a;

    /* JADX INFO: renamed from: b */
    public final AbstractC10951a1 f24151b;

    /* JADX INFO: renamed from: c */
    public List f24152c;

    /* JADX INFO: renamed from: d */
    public boolean f24153d;

    public C5161c(C5165g phase, AbstractC10951a1 abstractC10951a1) {
        AbstractC6405j.m14278f(phase, "phase");
        ArrayList arrayList = f24149e;
        AbstractC6405j.m14276d(arrayList, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Function3<io.ktor.util.pipeline.PipelineContext<TSubject of io.ktor.util.pipeline.PhaseContent, Call of io.ktor.util.pipeline.PhaseContent>, TSubject of io.ktor.util.pipeline.PhaseContent, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>{ io.ktor.util.pipeline.PipelineKt.PipelineInterceptorFunction<TSubject of io.ktor.util.pipeline.PhaseContent, Call of io.ktor.util.pipeline.PhaseContent> }>");
        List interceptors = AbstractC6419x.m14297b(arrayList);
        AbstractC6405j.m14278f(interceptors, "interceptors");
        this.f24150a = phase;
        this.f24151b = abstractC10951a1;
        this.f24152c = interceptors;
        this.f24153d = true;
        if (!arrayList.isEmpty()) {
            throw new IllegalStateException("The shared empty array list has been modified");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12623a(Function3 function3) {
        if (this.f24153d) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f24152c);
            this.f24152c = arrayList;
            this.f24153d = false;
        }
        this.f24152c.add(function3);
    }

    public final String toString() {
        return "Phase `" + this.f24150a.f24161b + "`, " + this.f24152c.size() + " handlers";
    }
}

package p395qg;

import android.graphics.Rect;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.app.smartcapture.solution.model.BoundaryEntity;
import com.samsung.android.app.smartcapture.solution.model.BoundaryType;
import com.samsung.android.app.smartcapture.solution.solutionadapter.embedding.SemanticScreenEngine;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: qg.i */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8580i implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36216a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f36217b;

    public /* synthetic */ C8580i(float f11, int i11) {
        this.f36216a = i11;
        this.f36217b = f11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f36216a;
        float f11 = this.f36217b;
        switch (i11) {
            case 0:
                Configuration.AiSelectConfiguration.Builder builder = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder, "builder");
                builder.m6825M(f11);
                return builder;
            case 1:
                Configuration.AiSelectConfiguration.Builder builder2 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder2, "builder");
                builder2.m6823K(f11);
                return builder2;
            case 2:
                Configuration.AiSelectConfiguration.Builder builder3 = (Configuration.AiSelectConfiguration.Builder) obj;
                AbstractC6405j.m14278f(builder3, "builder");
                builder3.m6817E(f11);
                return builder3;
            default:
                BoundaryEntity it = (BoundaryEntity) obj;
                SemanticScreenEngine.Companion companion = SemanticScreenEngine.f17007e;
                AbstractC6405j.m14278f(it, "it");
                Rect rect = it.f16660a;
                return Boolean.valueOf(it.f16662c == BoundaryType.IMAGE && ((float) (rect.height() * rect.width())) > f11);
        }
    }
}

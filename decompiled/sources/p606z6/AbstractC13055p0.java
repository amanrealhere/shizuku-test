package p606z6;

import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.AbstractC6405j;
import p187h7.C5349r;

/* JADX INFO: renamed from: z6.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13055p0 {

    /* JADX INFO: renamed from: a */
    public final UUID f48212a;

    /* JADX INFO: renamed from: b */
    public final C5349r f48213b;

    /* JADX INFO: renamed from: c */
    public final Set f48214c;

    public AbstractC13055p0(UUID id2, C5349r workSpec, Set tags) {
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(workSpec, "workSpec");
        AbstractC6405j.m14278f(tags, "tags");
        this.f48212a = id2;
        this.f48213b = workSpec;
        this.f48214c = tags;
    }

    /* JADX INFO: renamed from: a */
    public final String m22543a() {
        String string = this.f48212a.toString();
        AbstractC6405j.m14277e(string, "toString(...)");
        return string;
    }
}

package p578y9;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10470c;
import p564xv.AbstractC12109d;
import p564xv.C12111e;

/* JADX INFO: renamed from: y9.ld */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12506ld {
    /* JADX WARN: Code duplicated, block: B:11:0x002e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[RETURN] */
    /* JADX INFO: renamed from: a */
    public static final C12111e m22021a(Annotation[] annotationArr, C10470c fqName) {
        AbstractC6405j.m14278f(annotationArr, "<this>");
        AbstractC6405j.m14278f(fqName, "fqName");
        for (Annotation annotation : annotationArr) {
            if (AbstractC6405j.m14274b(AbstractC12109d.m21542a(AbstractC12670uf.m22192b(AbstractC12670uf.m22191a(annotation))).m19754a(), fqName)) {
                if (annotation != null) {
                    return new C12111e(annotation);
                }
                return null;
            }
        }
        annotation = null;
        if (annotation != null) {
            return new C12111e(annotation);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final ArrayList m22022b(Annotation[] annotationArr) {
        AbstractC6405j.m14278f(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C12111e(annotation));
        }
        return arrayList;
    }
}

package p226ix;

import kotlin.jvm.internal.AbstractC6405j;
import p178gx.AbstractC5198a;
import p407qw.AbstractC8725b;
import p489uw.C10470c;
import p489uw.C10471d;
import p511vw.C10823g;
import p511vw.C10838o;
import p566xx.AbstractC12172v;

/* JADX INFO: renamed from: ix.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5895a extends AbstractC5198a {

    /* JADX INFO: renamed from: m */
    public static final C5895a f26483m;

    static {
        C10823g c10823g = new C10823g();
        AbstractC8725b.m17877a(c10823g);
        C10838o packageFqName = AbstractC8725b.f36594a;
        AbstractC6405j.m14277e(packageFqName, "packageFqName");
        C10838o constructorAnnotation = AbstractC8725b.f36596c;
        AbstractC6405j.m14277e(constructorAnnotation, "constructorAnnotation");
        C10838o classAnnotation = AbstractC8725b.f36595b;
        AbstractC6405j.m14277e(classAnnotation, "classAnnotation");
        C10838o functionAnnotation = AbstractC8725b.f36597d;
        AbstractC6405j.m14277e(functionAnnotation, "functionAnnotation");
        C10838o propertyAnnotation = AbstractC8725b.f36598e;
        AbstractC6405j.m14277e(propertyAnnotation, "propertyAnnotation");
        C10838o propertyGetterAnnotation = AbstractC8725b.f36599f;
        AbstractC6405j.m14277e(propertyGetterAnnotation, "propertyGetterAnnotation");
        C10838o propertySetterAnnotation = AbstractC8725b.f36600g;
        AbstractC6405j.m14277e(propertySetterAnnotation, "propertySetterAnnotation");
        C10838o enumEntryAnnotation = AbstractC8725b.f36602i;
        AbstractC6405j.m14277e(enumEntryAnnotation, "enumEntryAnnotation");
        C10838o compileTimeValue = AbstractC8725b.f36601h;
        AbstractC6405j.m14277e(compileTimeValue, "compileTimeValue");
        C10838o parameterAnnotation = AbstractC8725b.f36603j;
        AbstractC6405j.m14277e(parameterAnnotation, "parameterAnnotation");
        C10838o typeAnnotation = AbstractC8725b.f36604k;
        AbstractC6405j.m14277e(typeAnnotation, "typeAnnotation");
        C10838o typeParameterAnnotation = AbstractC8725b.f36605l;
        AbstractC6405j.m14277e(typeParameterAnnotation, "typeParameterAnnotation");
        f26483m = new C5895a(c10823g, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    /* JADX INFO: renamed from: a */
    public static String m13481a(C10470c fqName) {
        String strM19776b;
        AbstractC6405j.m14278f(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        C10471d c10471d = fqName.f41884a;
        sb2.append(AbstractC12172v.m21692m(c10471d.f41887a, '.', '/'));
        sb2.append('/');
        if (c10471d.m19765c()) {
            strM19776b = "default-package";
        } else {
            strM19776b = c10471d.m19768g().m19776b();
            AbstractC6405j.m14277e(strM19776b, "asString(...)");
        }
        sb2.append(strM19776b.concat(".kotlin_builtins"));
        return sb2.toString();
    }
}

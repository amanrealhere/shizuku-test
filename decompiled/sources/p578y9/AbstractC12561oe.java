package p578y9;

import kotlin.jvm.internal.AbstractC6405j;
import p597yx.EnumC12898c;

/* JADX INFO: renamed from: y9.oe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12561oe {
    /* JADX INFO: renamed from: a */
    public static final double m22084a(double d11, EnumC12898c enumC12898c, EnumC12898c targetUnit) {
        AbstractC6405j.m14278f(targetUnit, "targetUnit");
        long jConvert = targetUnit.m22383a().convert(1L, enumC12898c.m22383a());
        return jConvert > 0 ? d11 * jConvert : d11 / enumC12898c.m22383a().convert(1L, targetUnit.m22383a());
    }

    /* JADX INFO: renamed from: b */
    public static final long m22085b(long j11, EnumC12898c sourceUnit, EnumC12898c targetUnit) {
        AbstractC6405j.m14278f(sourceUnit, "sourceUnit");
        AbstractC6405j.m14278f(targetUnit, "targetUnit");
        return targetUnit.m22383a().convert(j11, sourceUnit.m22383a());
    }
}

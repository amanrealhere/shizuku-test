package sy;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: sy.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C9572j {

    /* JADX INFO: renamed from: a */
    public final boolean f39287a;

    /* JADX INFO: renamed from: b */
    public final boolean f39288b;

    /* JADX INFO: renamed from: c */
    public final boolean f39289c;

    /* JADX INFO: renamed from: d */
    public final boolean f39290d;

    /* JADX INFO: renamed from: e */
    public final boolean f39291e;

    /* JADX INFO: renamed from: f */
    public final String f39292f;

    /* JADX INFO: renamed from: g */
    public final String f39293g;

    /* JADX INFO: renamed from: h */
    public final boolean f39294h;

    /* JADX INFO: renamed from: i */
    public final boolean f39295i;

    /* JADX INFO: renamed from: j */
    public final boolean f39296j;

    /* JADX INFO: renamed from: k */
    public final EnumC9560a f39297k;

    public C9572j(boolean z9, boolean z11, boolean z12, boolean z13, boolean z14, String prettyPrintIndent, String classDiscriminator, boolean z15, boolean z16, boolean z17, EnumC9560a classDiscriminatorMode) {
        AbstractC6405j.m14278f(prettyPrintIndent, "prettyPrintIndent");
        AbstractC6405j.m14278f(classDiscriminator, "classDiscriminator");
        AbstractC6405j.m14278f(classDiscriminatorMode, "classDiscriminatorMode");
        this.f39287a = z9;
        this.f39288b = z11;
        this.f39289c = z12;
        this.f39290d = z13;
        this.f39291e = z14;
        this.f39292f = prettyPrintIndent;
        this.f39293g = classDiscriminator;
        this.f39294h = z15;
        this.f39295i = z16;
        this.f39296j = z17;
        this.f39297k = classDiscriminatorMode;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f39287a + ", ignoreUnknownKeys=" + this.f39288b + ", isLenient=" + this.f39289c + ", allowStructuredMapKeys=false, prettyPrint=" + this.f39290d + ", explicitNulls=" + this.f39291e + ", prettyPrintIndent='" + this.f39292f + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + this.f39293g + "', allowSpecialFloatingPointValues=" + this.f39294h + ", useAlternativeNames=" + this.f39295i + ", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=" + this.f39296j + ", allowComments=false, classDiscriminatorMode=" + this.f39297k + ')';
    }
}

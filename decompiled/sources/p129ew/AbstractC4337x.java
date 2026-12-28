package p129ew;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7325h0;
import mu.AbstractC7329l;
import p358ov.AbstractC8046p;
import p489uw.C10470c;

/* JADX INFO: renamed from: ew.x */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4337x {

    /* JADX INFO: renamed from: a */
    public static final C10470c f21659a;

    /* JADX INFO: renamed from: b */
    public static final C10470c f21660b;

    /* JADX INFO: renamed from: c */
    public static final C10470c f21661c;

    /* JADX INFO: renamed from: d */
    public static final C10470c f21662d;

    /* JADX INFO: renamed from: e */
    public static final C10470c f21663e;

    /* JADX INFO: renamed from: f */
    public static final C10470c f21664f;

    /* JADX INFO: renamed from: g */
    public static final C10470c f21665g;

    /* JADX INFO: renamed from: h */
    public static final C10470c f21666h;

    /* JADX INFO: renamed from: i */
    public static final C10470c f21667i;

    /* JADX INFO: renamed from: j */
    public static final Set f21668j;

    /* JADX INFO: renamed from: k */
    public static final Set f21669k;

    /* JADX INFO: renamed from: l */
    public static final Set f21670l;

    /* JADX INFO: renamed from: m */
    public static final Set f21671m;

    /* JADX INFO: renamed from: n */
    public static final Set f21672n;

    /* JADX INFO: renamed from: o */
    public static final Set f21673o;

    /* JADX INFO: renamed from: p */
    public static final C10470c f21674p;

    static {
        C10470c c10470c = new C10470c("org.jspecify.nullness.Nullable");
        C10470c c10470c2 = new C10470c("org.jspecify.nullness.NullMarked");
        f21659a = c10470c2;
        C10470c c10470c3 = new C10470c("org.jspecify.nullness.NullnessUnspecified");
        C10470c c10470c4 = new C10470c("org.jspecify.annotations.NonNull");
        C10470c c10470c5 = new C10470c("org.jspecify.annotations.Nullable");
        C10470c c10470c6 = new C10470c("org.jspecify.annotations.NullMarked");
        f21660b = c10470c6;
        C10470c c10470c7 = new C10470c("org.jspecify.annotations.NullnessUnspecified");
        C10470c c10470c8 = new C10470c("org.jspecify.annotations.NullUnmarked");
        f21661c = c10470c8;
        f21662d = new C10470c("javax.annotation.meta.TypeQualifier");
        f21663e = new C10470c("javax.annotation.meta.TypeQualifierNickname");
        f21664f = new C10470c("javax.annotation.meta.TypeQualifierDefault");
        C10470c c10470c9 = new C10470c("javax.annotation.Nonnull");
        f21665g = c10470c9;
        C10470c c10470c10 = new C10470c("javax.annotation.Nullable");
        C10470c c10470c11 = new C10470c("javax.annotation.CheckForNull");
        f21666h = new C10470c("javax.annotation.ParametersAreNonnullByDefault");
        f21667i = new C10470c("javax.annotation.ParametersAreNullableByDefault");
        f21668j = AbstractC7329l.m15683Q(new C10470c[]{c10470c9, c10470c11});
        C10470c JETBRAINS_NOT_NULL_ANNOTATION = AbstractC4336w.f21649h;
        AbstractC6405j.m14277e(JETBRAINS_NOT_NULL_ANNOTATION, "JETBRAINS_NOT_NULL_ANNOTATION");
        Set setM15683Q = AbstractC7329l.m15683Q(new C10470c[]{JETBRAINS_NOT_NULL_ANNOTATION, c10470c4, new C10470c("android.annotation.NonNull"), new C10470c("androidx.annotation.NonNull"), new C10470c("androidx.annotation.RecentlyNonNull"), new C10470c("androidx.annotation.NonNull"), new C10470c("com.android.annotations.NonNull"), new C10470c("org.checkerframework.checker.nullness.compatqual.NonNullDecl"), new C10470c("org.checkerframework.checker.nullness.qual.NonNull"), new C10470c("edu.umd.cs.findbugs.annotations.NonNull"), new C10470c("io.reactivex.annotations.NonNull"), new C10470c("io.reactivex.rxjava3.annotations.NonNull"), new C10470c("org.eclipse.jdt.annotation.NonNull"), new C10470c("lombok.NonNull"), new C10470c("jakarta.annotation.Nonnull")});
        f21669k = setM15683Q;
        C10470c JETBRAINS_NULLABLE_ANNOTATION = AbstractC4336w.f21650i;
        AbstractC6405j.m14277e(JETBRAINS_NULLABLE_ANNOTATION, "JETBRAINS_NULLABLE_ANNOTATION");
        Set setM15683Q2 = AbstractC7329l.m15683Q(new C10470c[]{JETBRAINS_NULLABLE_ANNOTATION, c10470c, c10470c5, c10470c10, c10470c11, new C10470c("android.annotation.Nullable"), new C10470c("androidx.annotation.Nullable"), new C10470c("androidx.annotation.RecentlyNullable"), new C10470c("androidx.annotation.Nullable"), new C10470c("com.android.annotations.Nullable"), new C10470c("org.checkerframework.checker.nullness.compatqual.NullableDecl"), new C10470c("org.checkerframework.checker.nullness.qual.Nullable"), new C10470c("edu.umd.cs.findbugs.annotations.Nullable"), new C10470c("edu.umd.cs.findbugs.annotations.PossiblyNull"), new C10470c("edu.umd.cs.findbugs.annotations.CheckForNull"), new C10470c("io.reactivex.annotations.Nullable"), new C10470c("io.reactivex.rxjava3.annotations.Nullable"), new C10470c("org.eclipse.jdt.annotation.Nullable"), new C10470c("jakarta.annotation.Nullable")});
        f21670l = setM15683Q2;
        f21671m = AbstractC7329l.m15683Q(new C10470c[]{c10470c3, c10470c7});
        AbstractC7325h0.m15658f(AbstractC7325h0.m15658f(AbstractC7325h0.m15658f(AbstractC7325h0.m15658f(AbstractC7325h0.m15657e(AbstractC7325h0.m15657e(new LinkedHashSet(), setM15683Q), setM15683Q2), c10470c9), c10470c2), c10470c6), c10470c8);
        f21672n = AbstractC7329l.m15683Q(new C10470c[]{AbstractC4336w.f21652k, AbstractC4336w.f21653l});
        f21673o = AbstractC7329l.m15683Q(new C10470c[]{AbstractC4336w.f21651j, AbstractC4336w.f21654m});
        AbstractC7313b0.m15640g(new Pair(AbstractC4336w.f21644c, AbstractC8046p.f34081t), new Pair(AbstractC4336w.f21645d, AbstractC8046p.f34084w), new Pair(AbstractC4336w.f21646e, AbstractC8046p.f34074m), new Pair(AbstractC4336w.f21647f, AbstractC8046p.f34085x));
        f21674p = new C10470c("kotlin.annotations.jvm.UnderMigration");
    }
}

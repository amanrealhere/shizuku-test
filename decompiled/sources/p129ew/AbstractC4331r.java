package p129ew;

import kotlin.Pair;
import lu.C6859h;
import mu.AbstractC7313b0;
import p004a3.C0080h;
import p474u9.AbstractC10177l0;
import p489uw.C10470c;

/* JADX INFO: renamed from: ew.r */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4331r {

    /* JADX INFO: renamed from: a */
    public static final C10470c f21627a;

    /* JADX INFO: renamed from: b */
    public static final C10470c[] f21628b;

    /* JADX INFO: renamed from: c */
    public static final C0080h f21629c;

    /* JADX INFO: renamed from: d */
    public static final C4332s f21630d;

    static {
        C10470c c10470c = new C10470c("org.jspecify.nullness");
        C10470c c10470c2 = new C10470c("org.jspecify.annotations");
        f21627a = c10470c2;
        C10470c c10470c3 = new C10470c("io.reactivex.rxjava3.annotations");
        C10470c c10470c4 = new C10470c("org.checkerframework.checker.nullness.compatqual");
        String str = c10470c3.f41884a.f41887a;
        f21628b = new C10470c[]{new C10470c(AbstractC10177l0.m19441g(str, ".Nullable")), new C10470c(AbstractC10177l0.m19441g(str, ".NonNull"))};
        C10470c c10470c5 = new C10470c("org.jetbrains.annotations");
        C4332s c4332s = C4332s.f21631d;
        Pair pair = new Pair(c10470c5, c4332s);
        Pair pair2 = new Pair(new C10470c("androidx.annotation"), c4332s);
        Pair pair3 = new Pair(new C10470c("android.support.annotation"), c4332s);
        Pair pair4 = new Pair(new C10470c("android.annotation"), c4332s);
        Pair pair5 = new Pair(new C10470c("com.android.annotations"), c4332s);
        Pair pair6 = new Pair(new C10470c("org.eclipse.jdt.annotation"), c4332s);
        Pair pair7 = new Pair(new C10470c("org.checkerframework.checker.nullness.qual"), c4332s);
        Pair pair8 = new Pair(c10470c4, c4332s);
        Pair pair9 = new Pair(new C10470c("javax.annotation"), c4332s);
        Pair pair10 = new Pair(new C10470c("edu.umd.cs.findbugs.annotations"), c4332s);
        Pair pair11 = new Pair(new C10470c("io.reactivex.annotations"), c4332s);
        C10470c c10470c6 = new C10470c("androidx.annotation.RecentlyNullable");
        EnumC4310b0 enumC4310b0 = EnumC4310b0.WARN;
        Pair pair12 = new Pair(c10470c6, new C4332s(enumC4310b0, 4));
        Pair pair13 = new Pair(new C10470c("androidx.annotation.RecentlyNonNull"), new C4332s(enumC4310b0, 4));
        Pair pair14 = new Pair(new C10470c("lombok"), c4332s);
        C6859h c6859h = new C6859h(2, 1, 0);
        EnumC4310b0 enumC4310b1 = EnumC4310b0.STRICT;
        f21629c = new C0080h(AbstractC7313b0.m15640g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, new Pair(c10470c, new C4332s(enumC4310b0, c6859h, enumC4310b1)), new Pair(c10470c2, new C4332s(enumC4310b0, new C6859h(2, 1, 0), enumC4310b1)), new Pair(c10470c3, new C4332s(enumC4310b0, new C6859h(1, 8, 0), enumC4310b1)), new Pair(new C10470c("jakarta.annotation"), new C4332s(enumC4310b0, new C6859h(2, 4, 0), enumC4310b1))));
        f21630d = new C4332s(enumC4310b0, 4);
    }
}

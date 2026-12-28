package com.samsung.android.app.smartcapture.solution.util;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p434ry.AbstractC9354z0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/TokenizerConfig;", "", "Companion", "$serializer", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class TokenizerConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: renamed from: a */
    public final Token f17656a;

    /* JADX INFO: renamed from: b */
    public final Token f17657b;

    /* JADX INFO: renamed from: c */
    public final Token f17658c;

    /* JADX INFO: renamed from: d */
    public final int f17659d;

    /* JADX INFO: renamed from: e */
    public final boolean f17660e;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/TokenizerConfig$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/util/TokenizerConfig;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        public final InterfaceC7696a serializer() {
            return TokenizerConfig$$serializer.f17661a;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TokenizerConfig(int i11, Token token, Token token2, Token token3, int i12, boolean z9) {
        if (31 != (i11 & 31)) {
            AbstractC9354z0.m18522i(i11, 31, TokenizerConfig$$serializer.f17661a.getDescriptor());
            throw null;
        }
        this.f17656a = token;
        this.f17657b = token2;
        this.f17658c = token3;
        this.f17659d = i12;
        this.f17660e = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenizerConfig)) {
            return false;
        }
        TokenizerConfig tokenizerConfig = (TokenizerConfig) obj;
        return AbstractC6405j.m14274b(this.f17656a, tokenizerConfig.f17656a) && AbstractC6405j.m14274b(this.f17657b, tokenizerConfig.f17657b) && AbstractC6405j.m14274b(this.f17658c, tokenizerConfig.f17658c) && this.f17659d == tokenizerConfig.f17659d && this.f17660e == tokenizerConfig.f17660e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f17660e) + AbstractC2834b.m8485b(this.f17659d, (this.f17658c.hashCode() + ((this.f17657b.hashCode() + (this.f17656a.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "TokenizerConfig(unk_token=" + this.f17656a + ", bos_token=" + this.f17657b + ", eos_token=" + this.f17658c + ", model_max_length=" + this.f17659d + ", do_lower_case=" + this.f17660e + ")";
    }
}

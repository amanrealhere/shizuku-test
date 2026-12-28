package com.samsung.android.app.smartcapture.solution.util;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p434ry.AbstractC9354z0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/TokenizerJson;", "", "Companion", "$serializer", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class TokenizerJson {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: renamed from: a */
    public final String f17662a;

    /* JADX INFO: renamed from: b */
    public final Model f17663b;

    /* JADX INFO: renamed from: c */
    public final PreTokenizer f17664c;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/util/TokenizerJson$Companion;", "", "<init>", "()V", "Lny/a;", "Lcom/samsung/android/app/smartcapture/solution/util/TokenizerJson;", "serializer", "()Lny/a;", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        public final InterfaceC7696a serializer() {
            return TokenizerJson$$serializer.f17665a;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TokenizerJson(int i11, String str, Model model, PreTokenizer preTokenizer) {
        if (1 != (i11 & 1)) {
            AbstractC9354z0.m18522i(i11, 1, TokenizerJson$$serializer.f17665a.getDescriptor());
            throw null;
        }
        this.f17662a = str;
        if ((i11 & 2) == 0) {
            this.f17663b = null;
        } else {
            this.f17663b = model;
        }
        if ((i11 & 4) == 0) {
            this.f17664c = null;
        } else {
            this.f17664c = preTokenizer;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TokenizerJson)) {
            return false;
        }
        TokenizerJson tokenizerJson = (TokenizerJson) obj;
        return AbstractC6405j.m14274b(this.f17662a, tokenizerJson.f17662a) && AbstractC6405j.m14274b(this.f17663b, tokenizerJson.f17663b) && AbstractC6405j.m14274b(this.f17664c, tokenizerJson.f17664c);
    }

    public final int hashCode() {
        int iHashCode = this.f17662a.hashCode() * 31;
        Model model = this.f17663b;
        int iHashCode2 = (iHashCode + (model == null ? 0 : model.hashCode())) * 31;
        PreTokenizer preTokenizer = this.f17664c;
        return iHashCode2 + (preTokenizer != null ? preTokenizer.hashCode() : 0);
    }

    public final String toString() {
        return "TokenizerJson(version=" + this.f17662a + ", model=" + this.f17663b + ", pre_tokenizer=" + this.f17664c + ")";
    }
}

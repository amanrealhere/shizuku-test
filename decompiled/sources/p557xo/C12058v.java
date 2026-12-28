package p557xo;

import com.samsung.android.ocr.AbstractC2834b;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xo.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C12058v {

    /* JADX INFO: renamed from: b */
    public static final C12058v f45901b = new C12058v("qwen3-6-35b-a3b");

    /* JADX INFO: renamed from: a */
    public final String f45902a;

    public C12058v(String str) {
        this.f45902a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12058v)) {
            return false;
        }
        return AbstractC6405j.m14274b(this.f45902a, ((C12058v) obj).f45902a);
    }

    public final int hashCode() {
        return this.f45902a.hashCode();
    }

    public final String toString() {
        return AbstractC2834b.m8493j("ChatModel(value=", this.f45902a, ")");
    }
}

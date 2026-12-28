package com.samsung.android.aidrawing.imagen.token;

import android.content.Context;
import com.google.common.util.concurrent.EnumC1736k;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.ocr.AbstractC2834b;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p580yb.AbstractC12787o;
import p580yb.AbstractC12798z;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/token/GoogleAuthTokenGetter;", "", "<init>", "()V", "Companion", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class GoogleAuthTokenGetter {

    /* JADX INFO: renamed from: a */
    public final LoggerBase f9314a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imagen/token/GoogleAuthTokenGetter$Companion;", "", "<init>", "()V", "IMAGEN1_AUTH_FILE_NAME", "", "IMAGEN2_AUTH_FILE_NAME", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public GoogleAuthTokenGetter() {
        Logger.f8663a.getClass();
        this.f9314a = Logger.Companion.m4849a("GoogleAuthTokenGetter");
    }

    /* JADX INFO: renamed from: a */
    public final String m4973a(Context context) {
        AbstractC6405j.m14278f(context, "context");
        try {
            AbstractC12787o abstractC12787oMo22276k = AbstractC12787o.m22290l(context.getAssets().open("palmauth/gen-lang-test1-auth.json")).mo22276k(AbstractC7333p.m15779i("https://www.googleapis.com/auth/cloud-platform"));
            AbstractC12798z.m22295i(abstractC12787oMo22276k.m22296c(EnumC1736k.INSTANCE));
            String str = abstractC12787oMo22276k.m22297d().f47197a;
            AbstractC6405j.m14275c(str);
            return str;
        } catch (IOException e2) {
            this.f9314a.m4852c(AbstractC2834b.m8492i("credential fail : ", e2.getMessage()), new Object[0]);
            return "";
        }
    }
}

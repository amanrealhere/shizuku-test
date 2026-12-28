package p607z7;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.Map;

/* JADX INFO: renamed from: z7.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13068a {

    /* JADX INFO: renamed from: d */
    public static final Object f48233d = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f48234a;

    /* JADX INFO: renamed from: b */
    public final String f48235b;

    /* JADX INFO: renamed from: c */
    public final Map f48236c;

    public C13068a(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f48235b = str;
        } else {
            this.f48235b = str.concat("/");
        }
        this.f48236c = map;
        if (callback instanceof View) {
            this.f48234a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f48234a = null;
        }
    }
}

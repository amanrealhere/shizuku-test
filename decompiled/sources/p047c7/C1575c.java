package p047c7;

import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;
import p606z6.C13042j;
import p606z6.C13066y;

/* JADX INFO: renamed from: c7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1575c {

    /* JADX INFO: renamed from: d */
    public static final String f6438d = C13066y.m22548g("SystemJobInfoConverter");

    /* JADX INFO: renamed from: a */
    public final ComponentName f6439a;

    /* JADX INFO: renamed from: b */
    public final C13042j f6440b;

    /* JADX INFO: renamed from: c */
    public final boolean f6441c;

    public C1575c(Context context, C13042j c13042j, boolean z9) {
        this.f6440b = c13042j;
        this.f6439a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f6441c = z9;
    }
}

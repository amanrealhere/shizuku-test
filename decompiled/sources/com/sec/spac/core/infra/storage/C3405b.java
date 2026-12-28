package com.sec.spac.core.infra.storage;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p004a3.AbstractC0073a;
import p099dq.AbstractC4012c;

/* JADX INFO: renamed from: com.sec.spac.core.infra.storage.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3405b {

    /* JADX INFO: renamed from: a */
    public final Context f19079a;

    /* JADX INFO: renamed from: b */
    public final Object f19080b;

    public C3405b(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f19079a = context.getApplicationContext();
        this.f19080b = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final void m10382a() {
        Context context = this.f19079a;
        for (File file : AbstractC7333p.m15780j(new File(context.getNoBackupFilesDir(), "com.sec.spac.sdk.dummysak.cred"), new File(context.getNoBackupFilesDir(), "com.sec.spac.sdk.dummysak.cred.tmp"))) {
            try {
                if (file.exists() && !file.delete()) {
                    AbstractC4012c.m11454f("DummySakCredentialStore", "Failed to delete dummy SAK credential file: " + file.getName(), null);
                }
            } catch (Exception e2) {
                AbstractC4012c.m11454f("DummySakCredentialStore", AbstractC0073a.m162n("Failed to delete dummy SAK credential file ", file.getName(), ": ", e2.getMessage()), null);
            }
        }
    }
}

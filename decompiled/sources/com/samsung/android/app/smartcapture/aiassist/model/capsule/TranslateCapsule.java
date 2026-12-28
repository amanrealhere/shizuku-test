package com.samsung.android.app.smartcapture.aiassist.model.capsule;

import android.content.Context;
import android.net.Uri;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.sdk.scs.p071ai.language.spac.image.model.C3029a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/TranslateCapsule;", "Lcom/samsung/android/app/smartcapture/aiassist/model/capsule/BasicCapsule;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TranslateCapsule extends BasicCapsule {

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ int f12070p = 0;

    /* JADX INFO: renamed from: k */
    public final Function0 f12071k;

    /* JADX INFO: renamed from: l */
    public final Function0 f12072l;

    /* JADX INFO: renamed from: m */
    public final LoggerBase f12073m;

    /* JADX INFO: renamed from: n */
    public final C3029a f12074n;

    /* JADX INFO: renamed from: o */
    public final TranslateCapsule$toggleCapsuleListener$1 f12075o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslateCapsule(Context context, Uri uri, Function0 function0, Function0 function1, String str) {
        super(str, CapsuleType.TRANSLATE, AbstractC7333p.m15779i(CapsuleAction.TRANSLATE), uri, function0);
        AbstractC6405j.m14278f(context, "context");
        this.f12071k = function0;
        this.f12072l = function1;
        Logger.f13199a.getClass();
        this.f12073m = Logger.Companion.m6513b("TranslateCapsule");
        this.f12074n = new C3029a(6);
        this.f12075o = new TranslateCapsule$toggleCapsuleListener$1(this);
    }
}

package com.samsung.android.app.smartcapture.aiassist.controller.capsule.usage;

import android.content.Context;
import android.content.SharedPreferences;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.ActionType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p004a3.AbstractC0073a;
import p008a7.C0153r;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/usage/CapsuleUsageManager;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsuleUsageManager {

    /* JADX INFO: renamed from: a */
    public final Context f11275a;

    /* JADX INFO: renamed from: b */
    public final C6866o f11276b;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/usage/CapsuleUsageManager$Companion;", "", "<init>", "()V", "PREF_NAME", "", "KEY_USAGE_COUNT_PREFIX", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public CapsuleUsageManager(Context context) {
        AbstractC6405j.m14278f(context, "context");
        this.f11275a = context;
        this.f11276b = AbstractC11248pe.m20529b(new C0153r(26, this));
    }

    /* JADX INFO: renamed from: a */
    public final void m5808a(CapsuleType capsuleType, ActionType capsuleActionType) {
        AbstractC6405j.m14278f(capsuleType, "capsuleType");
        AbstractC6405j.m14278f(capsuleActionType, "capsuleActionType");
        String strM162n = AbstractC0073a.m162n("capsule_usage_count_", capsuleType.name(), "_", capsuleActionType.name());
        String strM162n2 = AbstractC0073a.m162n("capsule_usage_count_", capsuleType.name(), "_", capsuleActionType.name());
        C6866o c6866o = this.f11276b;
        Object value = c6866o.getValue();
        AbstractC6405j.m14277e(value, "getValue(...)");
        int i11 = ((SharedPreferences) value).getInt(strM162n2, 0) + 1;
        Object value2 = c6866o.getValue();
        AbstractC6405j.m14277e(value2, "getValue(...)");
        SharedPreferences.Editor editorEdit = ((SharedPreferences) value2).edit();
        editorEdit.putInt(strM162n, i11);
        editorEdit.apply();
    }
}

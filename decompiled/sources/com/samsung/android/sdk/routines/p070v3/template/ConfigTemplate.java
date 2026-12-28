package com.samsung.android.sdk.routines.p070v3.template;

import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplate;", "Lcom/samsung/android/sdk/routines/v3/template/UiTemplate;", "data", "Landroid/os/Bundle;", "<init>", "(Landroid/os/Bundle;)V", "Companion", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ConfigTemplate extends UiTemplate {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/template/ConfigTemplate$Companion;", "", "", "getSCHEMA_VERSION_KEY$routine_plugin_sdk_4_0_27_release", "()Ljava/lang/String;", "SCHEMA_VERSION_KEY", "getPRESENTATION_KEY$routine_plugin_sdk_4_0_27_release", "PRESENTATION_KEY", "getPARAMETER_REPRESENTATION_MODE_KEY$routine_plugin_sdk_4_0_27_release", "PARAMETER_REPRESENTATION_MODE_KEY", "getDISPLAY_KEY$routine_plugin_sdk_4_0_27_release", "DISPLAY_KEY", "getCACHE_CLASS_KEY$routine_plugin_sdk_4_0_27_release", "CACHE_CLASS_KEY", "getREVISION_KEY$routine_plugin_sdk_4_0_27_release", "REVISION_KEY", "getDEPENDENCY_SNAPSHOT_KEY$routine_plugin_sdk_4_0_27_release", "DEPENDENCY_SNAPSHOT_KEY", "getNODES_KEY$routine_plugin_sdk_4_0_27_release", "NODES_KEY", "", "getSCHEMA_VERSION_1$routine_plugin_sdk_4_0_27_release", "()I", "SCHEMA_VERSION_1", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final String getCACHE_CLASS_KEY$routine_plugin_sdk_4_0_27_release() {
            return "config_v2.cache_class";
        }

        public final String getDEPENDENCY_SNAPSHOT_KEY$routine_plugin_sdk_4_0_27_release() {
            return "config_v2.dependency_snapshot";
        }

        public final String getDISPLAY_KEY$routine_plugin_sdk_4_0_27_release() {
            return "config_v2.display";
        }

        public final String getNODES_KEY$routine_plugin_sdk_4_0_27_release() {
            return "config_v2.nodes";
        }

        /* JADX INFO: renamed from: getPARAMETER_REPRESENTATION_MODE_KEY$routine_plugin_sdk_4_0_27_release */
        public final String m8667x12e04cc2() {
            return "config_v2.parameter_representation_mode";
        }

        public final String getPRESENTATION_KEY$routine_plugin_sdk_4_0_27_release() {
            return "config_v2.presentation";
        }

        public final String getREVISION_KEY$routine_plugin_sdk_4_0_27_release() {
            return "config_v2.revision";
        }

        public final int getSCHEMA_VERSION_1$routine_plugin_sdk_4_0_27_release() {
            return 1;
        }

        public final String getSCHEMA_VERSION_KEY$routine_plugin_sdk_4_0_27_release() {
            return "config_v2.schema_version";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigTemplate(Bundle data) {
        super(data);
        AbstractC6405j.m14278f(data, "data");
    }
}

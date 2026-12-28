package com.samsung.android.app.smartcapture.baseutil.developermenu;

import a20.C0072c;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import java.io.FileInputStream;
import kotlin.Metadata;
import lu.C6866o;
import p233j4.C6042b;
import p233j4.InterfaceC6088v0;
import p344og.C7879b;
import p522w9.AbstractC11248pe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/developermenu/ConfigurationSerializer;", "Lj4/v0;", "Lcom/samsung/android/app/smartcapture/datastore/Configuration;", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ConfigurationSerializer implements InterfaceC6088v0 {

    /* JADX INFO: renamed from: a */
    public static final ConfigurationSerializer f12961a = new ConfigurationSerializer();

    /* JADX INFO: renamed from: b */
    public static final C6866o f12962b = AbstractC11248pe.m20529b(new C7879b(16));

    private ConfigurationSerializer() {
    }

    /* JADX INFO: renamed from: d */
    public static Configuration m6272d() {
        Configuration.Builder builderM6772R = Configuration.m6772R();
        builderM6772R.m6848F();
        Configuration.ScreenAiEngineConfiguration.Builder builderM6857O0 = Configuration.ScreenAiEngineConfiguration.m6857O0();
        Configuration.RuneDefined runeDefined = Configuration.RuneDefined.DEFAULT;
        builderM6857O0.m6911F(runeDefined);
        builderM6857O0.m6912G(runeDefined);
        builderM6857O0.m6909C(false);
        builderM6857O0.m6916K(runeDefined);
        builderM6857O0.m6933b0(Configuration.MultimodalInferenceSolution.SPAC_QWEN3_6_35B);
        builderM6857O0.m6920O(runeDefined);
        builderM6857O0.m6910E(runeDefined);
        builderM6857O0.m6923R(runeDefined);
        builderM6857O0.m6936e0(Configuration.SmallVisionLanguageModel.TINYVIT_MINILM);
        builderM6857O0.m6927V(runeDefined);
        builderM6857O0.m6915J(runeDefined);
        builderM6857O0.m6922Q(true);
        builderM6857O0.m6921P(true);
        builderM6857O0.m6913H(runeDefined);
        builderM6857O0.m6918M(runeDefined);
        builderM6857O0.m6928W(runeDefined);
        builderM6857O0.m6929X(runeDefined);
        builderM6857O0.m6934c0(Configuration.ObjectExtractionSolution.UNSPECIFIED);
        builderM6857O0.m6924S(runeDefined);
        builderM6857O0.m6925T(true);
        builderM6857O0.m6937f0(Configuration.TableSolution.TABLE_DEFAULT);
        builderM6857O0.m6935d0(Configuration.OcrSolution.OCR_MLKIT);
        builderM6857O0.m6926U(false);
        builderM6857O0.m6919N(true);
        builderM6857O0.m6917L(false);
        builderM6857O0.m6932a0();
        builderM6857O0.m6931Z(runeDefined);
        builderM6857O0.m6930Y(runeDefined);
        builderM6772R.m6849G((Configuration.ScreenAiEngineConfiguration) builderM6857O0.build());
        Configuration.AiSelectConfiguration.Builder builderM6797v0 = Configuration.AiSelectConfiguration.m6797v0();
        builderM6797v0.m6823K(0.0f);
        builderM6797v0.m6826N(false);
        builderM6797v0.m6831S(false);
        builderM6797v0.m6829Q(false);
        builderM6797v0.m6833U(true);
        builderM6797v0.m6818F(false);
        builderM6797v0.m6822J(false);
        builderM6797v0.m6832T(runeDefined);
        builderM6797v0.m6827O(false);
        builderM6797v0.m6828P(false);
        builderM6797v0.m6817E(50.0f);
        builderM6797v0.m6825M(10.0f);
        builderM6797v0.m6816C(100);
        builderM6797v0.m6824L(0);
        builderM6797v0.m6821I(true);
        builderM6797v0.m6820H(runeDefined);
        builderM6772R.m6846C((Configuration.AiSelectConfiguration) builderM6797v0.build());
        Configuration.AiSelectVIConfiguration.Builder builderM6839R = Configuration.AiSelectVIConfiguration.m6839R();
        builderM6839R.m6843C(false);
        builderM6839R.m6844E(150L);
        builderM6839R.m6845F(150L);
        builderM6772R.m6847E((Configuration.AiSelectVIConfiguration) builderM6839R.build());
        return (Configuration) builderM6772R.build();
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: a */
    public final Object mo6273a() {
        return (Configuration) f12962b.getValue();
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: b */
    public final Object mo6274b(FileInputStream fileInputStream) throws C6042b {
        try {
            return Configuration.m6773S(fileInputStream);
        } catch (Exception e2) {
            throw new C6042b("Cannot read proto.", e2);
        }
    }

    @Override // p233j4.InterfaceC6088v0
    /* JADX INFO: renamed from: c */
    public final void mo6275c(Object obj, C0072c c0072c) {
        ((Configuration) obj).mo3947c(c0072c);
    }
}

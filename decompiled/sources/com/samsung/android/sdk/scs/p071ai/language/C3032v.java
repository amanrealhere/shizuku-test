package com.samsung.android.sdk.scs.p071ai.language;

import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.v */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3032v implements Consumer {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18415a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppInfo f18416b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18417c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Map f18418d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f18419e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f18420f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f18421g;

    public /* synthetic */ C3032v(Suggester suggester, AppInfo.RequestType requestType, AppInfo appInfo, String str, SuggestionCategory suggestionCategory, Map map) {
        this.f18419e = suggester;
        this.f18420f = requestType;
        this.f18416b = appInfo;
        this.f18417c = str;
        this.f18421g = suggestionCategory;
        this.f18418d = map;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18415a) {
            case 0:
                ((Suggester) this.f18419e).lambda$suggestion$1((AppInfo.RequestType) this.f18420f, this.f18416b, this.f18417c, (SuggestionCategory) this.f18421g, this.f18418d, (LlmServiceObserver2) obj);
                break;
            default:
                ((Translator) this.f18419e).lambda$interpret$0(this.f18416b, this.f18417c, (String) this.f18420f, (String) this.f18421g, this.f18418d, (LlmServiceObserver2) obj);
                break;
        }
    }

    public /* synthetic */ C3032v(Translator translator, AppInfo appInfo, String str, String str2, String str3, Map map) {
        this.f18419e = translator;
        this.f18416b = appInfo;
        this.f18417c = str;
        this.f18420f = str2;
        this.f18421g = str3;
        this.f18418d = map;
    }
}

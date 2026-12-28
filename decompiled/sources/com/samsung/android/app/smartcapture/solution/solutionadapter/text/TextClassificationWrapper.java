package com.samsung.android.app.smartcapture.solution.solutionadapter.text;

import android.content.Context;
import android.os.Bundle;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLinks;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/TextClassificationWrapper;", "", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextClassificationWrapper {

    /* JADX INFO: renamed from: a */
    public final TextClassifier f17617a;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/text/TextClassificationWrapper$Companion;", "", "<init>", "()V", "TAG", "", "EXTRA_START_DATE", "EXTRA_END_DATE", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public TextClassificationWrapper(Context context) {
        AbstractC6405j.m14278f(context, "context");
        TextClassifier textClassifier = ((TextClassificationManager) context.getSystemService(TextClassificationManager.class)).getTextClassifier();
        AbstractC6405j.m14277e(textClassifier, "getTextClassifier(...)");
        this.f17617a = textClassifier;
    }

    /* JADX INFO: renamed from: a */
    public static TextLinks.Request m8269a(String str, List list) {
        TextClassifier.EntityConfig entityConfigBuild = new TextClassifier.EntityConfig.Builder().setIncludedTypes(list).includeTypesFromTextClassifier(false).build();
        AbstractC6405j.m14277e(entityConfigBuild, "build(...)");
        TextLinks.Request requestBuild = new TextLinks.Request.Builder(str).setEntityConfig(entityConfigBuild).build();
        AbstractC6405j.m14277e(requestBuild, "build(...)");
        return requestBuild;
    }

    /* JADX INFO: renamed from: b */
    public static TextClassification m8270b(TextClassificationWrapper textClassificationWrapper, String text, String str, String str2, int i11) {
        if ((i11 & 2) != 0) {
            str = "";
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        textClassificationWrapper.getClass();
        AbstractC6405j.m14278f(text, "text");
        Bundle bundle = new Bundle();
        bundle.putBoolean("is-across-multiple-lines-entity-enabled", true);
        bundle.putString("text_source_type_id", "image");
        bundle.putBoolean("is-duplicated-entity-enabled", true);
        TextClassification.Request requestBuild = new TextClassification.Request.Builder(AbstractC10177l0.m19442h(str, text, str2), str.length(), text.length() + str.length()).setExtras(bundle).build();
        AbstractC6405j.m14277e(requestBuild, "build(...)");
        TextClassification textClassificationClassifyText = textClassificationWrapper.f17617a.classifyText(requestBuild);
        AbstractC6405j.m14277e(textClassificationClassifyText, "classifyText(...)");
        return textClassificationClassifyText;
    }
}

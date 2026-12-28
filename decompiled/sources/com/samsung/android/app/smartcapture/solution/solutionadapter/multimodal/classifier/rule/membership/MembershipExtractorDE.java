package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership;

import android.content.Context;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.entropic.ENTITY_TYPE;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/membership/MembershipExtractorDE;", "Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/membership/MembershipExtractor;", "Companion", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MembershipExtractorDE extends MembershipExtractor {

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/classifier/rule/membership/MembershipExtractorDE$Companion;", "", "<init>", "()V", "DEFAULT_MEMBERSHIP_NAME", "", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractor
    /* JADX INFO: renamed from: a */
    public final String mo8216a(Context context, String str) {
        AbstractC6405j.m14278f(context, "context");
        ENTITY_TYPE entity_type = ENTITY_TYPE.MEMBERSHIP_BRAND_NAMES_DE;
        EnumSet enumSetOf = EnumSet.of(entity_type);
        AbstractC6405j.m14277e(enumSetOf, "of(...)");
        List list = (List) MembershipExtractor.m8215c(context, str, enumSetOf).get(entity_type);
        Object next = null;
        Log.m6504d("MembershipExtractor", "brandNames: " + (list != null ? Integer.valueOf(list.size()) : null));
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int length = ((String) next).length();
                do {
                    Object next2 = it.next();
                    int length2 = ((String) next2).length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
        }
        return (String) next;
    }

    @Override // com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.classifier.rule.membership.MembershipExtractor
    /* JADX INFO: renamed from: b */
    public final String mo8217b() {
        return "Mitgliedschaft";
    }
}

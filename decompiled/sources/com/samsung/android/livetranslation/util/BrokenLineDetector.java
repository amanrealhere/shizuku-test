package com.samsung.android.livetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;

/* JADX INFO: loaded from: classes.dex */
class BrokenLineDetector {
    private final boolean couldBeBrokenLineBlock;

    /* JADX INFO: renamed from: com.samsung.android.livetranslation.util.BrokenLineDetector$1 */
    public class C27981 {
        boolean isUppercaseExist = false;
        boolean isLowercaseExist = false;

        public C27981() {
        }

        public boolean isMixedCaseExist() {
            return this.isUppercaseExist && this.isLowercaseExist;
        }
    }

    public BrokenLineDetector(LttOcrResult.BlockInfo blockInfo) {
        C27981 c27981 = new C27981();
        blockInfo.getLineInfo().forEach(new C2802b(0, c27981));
        this.couldBeBrokenLineBlock = c27981.isMixedCaseExist();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(C27981 c27981, LttOcrResult.LineInfo lineInfo) {
        char cCharAt = lineInfo.getString().trim().charAt(0);
        if (!c27981.isUppercaseExist) {
            c27981.isUppercaseExist = Character.isUpperCase(cCharAt);
        }
        if (c27981.isLowercaseExist) {
            return;
        }
        c27981.isLowercaseExist = Character.isLowerCase(cCharAt);
    }

    public boolean isContinuousLine(LttOcrResult.LineInfo lineInfo) {
        return !lineInfo.getString().trim().isEmpty() && this.couldBeBrokenLineBlock && Character.isLowerCase(lineInfo.getString().trim().charAt(0));
    }
}

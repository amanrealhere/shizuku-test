package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;

/* JADX INFO: loaded from: classes.dex */
class BrokenLineDetector {
    private final boolean couldBeBrokenLineBlock;

    /* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.BrokenLineDetector$1 */
    public class C27581 {
        boolean isUppercaseExist = false;
        boolean isLowercaseExist = false;

        public C27581() {
        }

        public boolean isMixedCaseExist() {
            return this.isUppercaseExist && this.isLowercaseExist;
        }
    }

    public BrokenLineDetector(LttOcrResult.BlockInfo blockInfo) {
        C27581 c27581 = new C27581();
        blockInfo.getLineInfo().forEach(new C2764d(0, c27581));
        this.couldBeBrokenLineBlock = c27581.isMixedCaseExist();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(C27581 c27581, LttOcrResult.LineInfo lineInfo) {
        if (lineInfo.getString().trim().isEmpty()) {
            return;
        }
        char cCharAt = lineInfo.getString().trim().charAt(0);
        if (!c27581.isUppercaseExist) {
            c27581.isUppercaseExist = Character.isUpperCase(cCharAt);
        }
        if (c27581.isLowercaseExist) {
            return;
        }
        c27581.isLowercaseExist = Character.isLowerCase(cCharAt);
    }

    public boolean isContinuousLine(LttOcrResult.LineInfo lineInfo) {
        return !lineInfo.getString().trim().isEmpty() && this.couldBeBrokenLineBlock && Character.isLowerCase(lineInfo.getString().trim().charAt(0));
    }
}

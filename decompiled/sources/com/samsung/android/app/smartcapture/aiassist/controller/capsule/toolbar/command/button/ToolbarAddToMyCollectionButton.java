package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.repository.RepositoryInjector;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/BasicButton;", "MyCollectionShareData", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarAddToMyCollectionButton extends BasicButton {

    /* JADX INFO: renamed from: g */
    public static final Companion f11103g = new Companion(0);

    /* JADX INFO: renamed from: b */
    public final Context f11104b;

    /* JADX INFO: renamed from: c */
    public final int f11105c;

    /* JADX INFO: renamed from: d */
    public final int f11106d;

    /* JADX INFO: renamed from: e */
    public MyCollectionShareData f11107e;

    /* JADX INFO: renamed from: f */
    public Function0 f11108f;

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$Companion;", "", "<init>", "()V", "", "MY_COLLECTION_PACKAGE_NAME", "Ljava/lang/String;", "MY_COLLECTION_PACKAGE_NAME_CHN", "MY_COLLECTION_SHARE_ACTIVITY", "TAG", "IMAGE_MIME_TYPE", "TEXT_MIME_TYPE", "MY_COLLECTION_FILE_NAME_PREFIX", "", "ONE_MINUTE_IN_MILLIS", "J", "", "MAX_IMAGE_COUNT", "I", "MY_COLLECTION_PROVIDER_URI", "MY_COLLECTION_PROVIDER_URI_CHN", "METHOD_GET_ONBOARDING_STATUS", "KEY_ONBOARDING_COMPLETED", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$MyCollectionShareData;", "", "Images", "Text", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$MyCollectionShareData$Images;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$MyCollectionShareData$Text;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public interface MyCollectionShareData {

        @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$MyCollectionShareData$Images;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$MyCollectionShareData;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* data */ class Images implements MyCollectionShareData {

            /* JADX INFO: renamed from: a */
            public final List f11109a;

            /* JADX INFO: renamed from: b */
            public final boolean f11110b;

            public Images(List list, boolean z9) {
                this.f11109a = list;
                this.f11110b = z9;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Images)) {
                    return false;
                }
                Images images = (Images) obj;
                return this.f11109a.equals(images.f11109a) && this.f11110b == images.f11110b;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.f11110b) + (this.f11109a.hashCode() * 31);
            }

            public final String toString() {
                return "Images(bitmaps=" + this.f11109a + ", isPng=" + this.f11110b + ")";
            }
        }

        @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$MyCollectionShareData$Text;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/command/button/ToolbarAddToMyCollectionButton$MyCollectionShareData;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
        public static final /* data */ class Text implements MyCollectionShareData {

            /* JADX INFO: renamed from: a */
            public final String f11111a;

            public Text(String str) {
                this.f11111a = str;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Text) && AbstractC6405j.m14274b(this.f11111a, ((Text) obj).f11111a);
            }

            public final int hashCode() {
                return this.f11111a.hashCode();
            }

            public final String toString() {
                return AbstractC2834b.m8493j("Text(text=", this.f11111a, ")");
            }
        }
    }

    public ToolbarAddToMyCollectionButton(Context context) {
        this.f11104b = context;
        this.f11105c = FeatureUtils.m6379c() ? R.drawable.ic_add_to_my_collection_chn : R.drawable.ic_add_to_my_collection;
        this.f11106d = R.string.add_to_my_collection;
    }

    /* JADX INFO: renamed from: i */
    public static void m5791i(Intent intent) {
        if (FeatureUtils.m6379c()) {
            intent.setPackage("com.samsung.android.onetouch");
        } else {
            intent.setClassName("com.samsung.android.app.memory", "com.samsung.android.app.memory.feature.share.ShareReceiverActivity");
        }
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: a */
    public final Integer mo5783a(boolean z9) {
        return Integer.valueOf(R.color.toolbar_copy_capsule_background);
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getF11105c() {
        return this.f11105c;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getF11106d() {
        return this.f11106d;
    }

    @Override // com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.BasicButton
    /* JADX INFO: renamed from: h */
    public final void mo5790h() {
        MyCollectionShareData myCollectionShareData = this.f11107e;
        if (myCollectionShareData == null) {
            return;
        }
        Function0 function0 = this.f11108f;
        this.f11107e = null;
        this.f11108f = null;
        if (myCollectionShareData instanceof MyCollectionShareData.Images) {
            MyCollectionShareData.Images images = (MyCollectionShareData.Images) myCollectionShareData;
            List list = images.f11109a;
            if (list.isEmpty()) {
                return;
            }
            CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6491c(new ToolbarAddToMyCollectionButton$shareImages$1(list, this, images.f11110b, RepositoryInjector.m6012a(this.f11104b), null)).m6492d(new ToolbarAddToMyCollectionButton$shareImages$2(this, function0, null)), null, null, 15);
            return;
        }
        if (!(myCollectionShareData instanceof MyCollectionShareData.Text)) {
            throw new C0436e0(7);
        }
        String str = ((MyCollectionShareData.Text) myCollectionShareData).f11111a;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", str);
        m5791i(intent);
        if (!m5792j(intent) || function0 == null) {
            return;
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5792j(Intent intent) {
        try {
            this.f11104b.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e2) {
            Log.m6502b("ToolbarAddToMyCollectionButton", "Add to My Collection activity not found: " + e2);
            return false;
        }
    }
}

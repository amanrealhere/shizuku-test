package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.ParcelFileDescriptor;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public class C2paClientEmbedManifestRunnable extends TaskRunnable<C2paResult> {
    private static final String TAG = "C2paClientEmbedManifestRunnable";
    IC2paEmbedCallback mCallback = new IC2paEmbedCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.visual.c2pa.C2paClientEmbedManifestRunnable.1
        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
        public void onError(String str) {
            ((TaskRunnable) C2paClientEmbedManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(false).setError(str).build());
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
        public void onSuccess() {
            ((TaskRunnable) C2paClientEmbedManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(true).build());
        }
    };
    List<String> mIngredientPaths;
    private String mJsonStr;
    String mParentPath;
    private final C2paServiceExecutor mServiceExecutor;
    private String mTargetPath;

    public C2paClientEmbedManifestRunnable(C2paServiceExecutor c2paServiceExecutor) {
        this.mServiceExecutor = c2paServiceExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closePfds(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, List<ParcelFileDescriptor> list) {
        C2paUtils.closePfd(parcelFileDescriptor);
        C2paUtils.closePfd(parcelFileDescriptor2);
        if (list != null) {
            Iterator<ParcelFileDescriptor> it = list.iterator();
            while (it.hasNext()) {
                C2paUtils.closePfd(it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ParcelFileDescriptor lambda$execute$0(String str) {
        return C2paUtils.getParcelFileDescriptor(str, 268435456);
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public void execute() {
        final ParcelFileDescriptor parcelFileDescriptor;
        final List<ParcelFileDescriptor> list;
        Log.m9289d(TAG, "execute embedManifestToFile()");
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        List<String> list2 = null;
        try {
            String str = this.mTargetPath;
            if (str == null || this.mJsonStr == null) {
                throw new NullPointerException("Target path or JSON is NULL");
            }
            final ParcelFileDescriptor parcelFileDescriptor3 = C2paUtils.getParcelFileDescriptor(str, 805306368);
            try {
                String fileExtension = C2paUtils.getFileExtension(this.mTargetPath);
                if (parcelFileDescriptor3 == null || fileExtension == null) {
                    throw new NullPointerException("Target PFD/Extension is NULL");
                }
                String str2 = this.mParentPath;
                parcelFileDescriptor = str2 != null ? C2paUtils.getParcelFileDescriptor(str2, 268435456) : null;
                try {
                    List<String> list3 = this.mIngredientPaths;
                    list = list3 != null ? (List) list3.stream().map(new C2824b(11)).collect(Collectors.toList()) : null;
                    try {
                        C2paParam.EmbedParamBuilder parentPFD = new C2paParam.EmbedParamBuilder().setManifestJson(this.mJsonStr).setTargetPFD(parcelFileDescriptor3).setTargetExtensionType(fileExtension).setTargetPath(this.mTargetPath).setParentPFD(parcelFileDescriptor);
                        String str3 = this.mParentPath;
                        C2paParam.EmbedParamBuilder ingredientPFD = parentPFD.setParentExtensionType(str3 == null ? null : C2paUtils.getFileExtension(str3)).setParentPath(this.mParentPath).setIngredientPFD(list);
                        List<String> list4 = this.mIngredientPaths;
                        if (list4 != null) {
                            list2 = (List) list4.stream().map(new C2824b(12)).collect(Collectors.toList());
                        }
                        this.mServiceExecutor.getC2PAService().embedManifestToPfd(ingredientPFD.setIngredientExtensionTypes(list2).setIngredientPaths(this.mIngredientPaths).build(), new IC2paEmbedCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.visual.c2pa.C2paClientEmbedManifestRunnable.2
                            @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
                            public void onError(String str4) {
                                Log.m9291e(C2paClientEmbedManifestRunnable.TAG, "embedManifestToPfd onError: " + str4);
                                try {
                                    ((TaskRunnable) C2paClientEmbedManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(false).setError(str4).build());
                                } finally {
                                    Log.m9289d(C2paClientEmbedManifestRunnable.TAG, "Closing PFDs after onError");
                                    C2paClientEmbedManifestRunnable.this.closePfds(parcelFileDescriptor3, parcelFileDescriptor, list);
                                }
                            }

                            @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
                            public void onSuccess() {
                                Log.m9289d(C2paClientEmbedManifestRunnable.TAG, "embedManifestToPfd onSuccess()");
                                try {
                                    ((TaskRunnable) C2paClientEmbedManifestRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(true).build());
                                } finally {
                                    Log.m9289d(C2paClientEmbedManifestRunnable.TAG, "Closing PFDs after onSuccess");
                                    C2paClientEmbedManifestRunnable.this.closePfds(parcelFileDescriptor3, parcelFileDescriptor, list);
                                }
                            }
                        });
                    } catch (Exception e2) {
                        e = e2;
                        parcelFileDescriptor2 = parcelFileDescriptor3;
                        e.printStackTrace();
                        this.mSource.setException(e);
                        closePfds(parcelFileDescriptor2, parcelFileDescriptor, list);
                    }
                } catch (Exception e11) {
                    e = e11;
                    list = null;
                }
            } catch (Exception e12) {
                e = e12;
                parcelFileDescriptor = null;
                list = null;
            }
        } catch (Exception e13) {
            e = e13;
            parcelFileDescriptor = null;
            list = null;
        }
    }

    @Override // com.samsung.android.sdk.scs.base.tasks.TaskRunnable
    public String getFeatureName() {
        return "FEATURE_C2PA";
    }

    public void setIngredientPaths(List<String> list) {
        this.mIngredientPaths = list;
    }

    public void setJson(String str) {
        this.mJsonStr = str;
    }

    public void setParentPath(String str) {
        this.mParentPath = str;
    }

    public void setTargetPath(String str) {
        this.mTargetPath = str;
    }
}

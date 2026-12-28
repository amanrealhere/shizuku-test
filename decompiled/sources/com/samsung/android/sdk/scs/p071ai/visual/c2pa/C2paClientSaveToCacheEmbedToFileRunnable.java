package com.samsung.android.sdk.scs.p071ai.visual.c2pa;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.sdk.scs.base.tasks.TaskRunnable;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: classes2.dex */
public class C2paClientSaveToCacheEmbedToFileRunnable extends TaskRunnable<C2paResult> {
    private static final String TAG = "C2paClientSaveToCacheEmbedToFileRunnable";
    IC2paEmbedCallback mCallback = new IC2paEmbedCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.visual.c2pa.C2paClientSaveToCacheEmbedToFileRunnable.1
        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
        public void onError(String str) throws RemoteException {
            ((TaskRunnable) C2paClientSaveToCacheEmbedToFileRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(false).setError(str).build());
        }

        @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
        public void onSuccess() {
            ((TaskRunnable) C2paClientSaveToCacheEmbedToFileRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(true).build());
        }
    };
    List<String> mIngredientPaths;
    private String mJsonStr;
    String mParentPath;
    private final C2paServiceExecutor mServiceExecutor;
    private String mTargetPath;

    public C2paClientSaveToCacheEmbedToFileRunnable(C2paServiceExecutor c2paServiceExecutor) {
        this.mServiceExecutor = c2paServiceExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closePfds(ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, ParcelFileDescriptor parcelFileDescriptor3, List<ParcelFileDescriptor> list) {
        C2paUtils.closePfd(parcelFileDescriptor);
        C2paUtils.closePfd(parcelFileDescriptor2);
        C2paUtils.closePfd(parcelFileDescriptor3);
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
        final ParcelFileDescriptor parcelFileDescriptor2;
        final List<ParcelFileDescriptor> list;
        Log.m9289d(TAG, "execute embedManifestToFile()");
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        List<String> list2 = null;
        try {
            String str = this.mParentPath;
            if (str != null && this.mTargetPath != null && this.mJsonStr != null) {
                String fileExtension = C2paUtils.getFileExtension(str);
                parcelFileDescriptor = C2paUtils.getParcelFileDescriptor(this.mParentPath, 268435456);
                try {
                    final ParcelFileDescriptor parcelFileDescriptor4 = C2paUtils.getParcelFileDescriptor(this.mTargetPath, 805306368);
                    try {
                        String fileExtension2 = C2paUtils.getFileExtension(this.mTargetPath);
                        if (parcelFileDescriptor == null || parcelFileDescriptor4 == null || fileExtension == null || fileExtension2 == null) {
                            try {
                                throw new NullPointerException("Parent/Target PFD/Extension is NULL");
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } else {
                            String strSaveManifestsToCacheWithPfd = this.mServiceExecutor.getC2PAService().saveManifestsToCacheWithPfd(new C2paParam.SaveToCacheParamBuilder().setPfd(parcelFileDescriptor).setExtensionType(fileExtension).setFilePath(this.mParentPath).build());
                            parcelFileDescriptor2 = strSaveManifestsToCacheWithPfd != null ? C2paUtils.getParcelFileDescriptor(strSaveManifestsToCacheWithPfd, 268435456) : null;
                            try {
                                List<String> list3 = this.mIngredientPaths;
                                list = list3 != null ? (List) list3.stream().map(new C2824b(13)).collect(Collectors.toList()) : null;
                                try {
                                    C2paParam.EmbedParamBuilder ingredientPFD = new C2paParam.EmbedParamBuilder().setManifestJson(this.mJsonStr).setTargetPFD(parcelFileDescriptor4).setTargetExtensionType(fileExtension2).setTargetPath(this.mTargetPath).setParentPFD(parcelFileDescriptor2).setParentExtensionType(strSaveManifestsToCacheWithPfd == null ? null : C2paUtils.getFileExtension(strSaveManifestsToCacheWithPfd)).setParentPath(strSaveManifestsToCacheWithPfd).setIngredientPFD(list);
                                    List<String> list4 = this.mIngredientPaths;
                                    if (list4 != null) {
                                        list2 = (List) list4.stream().map(new C2824b(12)).collect(Collectors.toList());
                                    }
                                    this = this;
                                    try {
                                        this.mServiceExecutor.getC2PAService().embedManifestToPfd(ingredientPFD.setIngredientExtensionTypes(list2).setIngredientPaths(this.mIngredientPaths).build(), new IC2paEmbedCallback.Stub() { // from class: com.samsung.android.sdk.scs.ai.visual.c2pa.C2paClientSaveToCacheEmbedToFileRunnable.2
                                            @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
                                            public void onError(String str2) {
                                                Log.m9291e(C2paClientSaveToCacheEmbedToFileRunnable.TAG, "embedManifestToPfd onError: " + str2);
                                                try {
                                                    ((TaskRunnable) C2paClientSaveToCacheEmbedToFileRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(false).setError(str2).build());
                                                } finally {
                                                    Log.m9289d(C2paClientSaveToCacheEmbedToFileRunnable.TAG, "Closing PFDs after onError");
                                                    C2paClientSaveToCacheEmbedToFileRunnable.this.closePfds(parcelFileDescriptor4, parcelFileDescriptor, parcelFileDescriptor2, list);
                                                }
                                            }

                                            @Override // com.samsung.android.visual.p074ai.sdkcommon.IC2paEmbedCallback
                                            public void onSuccess() {
                                                Log.m9289d(C2paClientSaveToCacheEmbedToFileRunnable.TAG, "embedManifestToPfd onSuccess()");
                                                try {
                                                    ((TaskRunnable) C2paClientSaveToCacheEmbedToFileRunnable.this).mSource.setResult(new C2paResult.Builder().setSuccess(true).build());
                                                } finally {
                                                    Log.m9289d(C2paClientSaveToCacheEmbedToFileRunnable.TAG, "Closing PFDs after onSuccess");
                                                    C2paClientSaveToCacheEmbedToFileRunnable.this.closePfds(parcelFileDescriptor4, parcelFileDescriptor, parcelFileDescriptor2, list);
                                                }
                                            }
                                        });
                                        return;
                                    } catch (Exception e11) {
                                        e = e11;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    this = this;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                this = this;
                                list = null;
                            }
                        }
                    } catch (Exception e14) {
                        e = e14;
                    }
                    parcelFileDescriptor2 = null;
                    list = null;
                    parcelFileDescriptor3 = parcelFileDescriptor4;
                } catch (Exception e15) {
                    e = e15;
                    this = this;
                    parcelFileDescriptor2 = null;
                    list = parcelFileDescriptor2;
                }
                e.printStackTrace();
                this.mSource.setException(e);
                this.closePfds(parcelFileDescriptor3, parcelFileDescriptor, parcelFileDescriptor2, list);
            }
            try {
                throw new NullPointerException("Parent path, Target path or JSON is NULL");
            } catch (Exception e16) {
                e = e16;
            }
        } catch (Exception e17) {
            e = e17;
        }
        parcelFileDescriptor = null;
        parcelFileDescriptor2 = null;
        list = parcelFileDescriptor2;
        e.printStackTrace();
        this.mSource.setException(e);
        this.closePfds(parcelFileDescriptor3, parcelFileDescriptor, parcelFileDescriptor2, list);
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

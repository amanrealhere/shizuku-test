package com.samsung.android.sdk.scs.p071ai.language;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.scs.base.feature.Feature;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.AuthHeader;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutors;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceObserver2;
import com.samsung.android.sdk.scs.p071ai.language.service.LlmServiceRunnable;
import com.samsung.android.sivs.p073ai.sdkcommon.language.IExtractionService;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class Extractor {
    private static final String TAG = "Extractor";
    private final String featureName = "FEATURE_SIVS_EXTRACTION";
    private final LanguageServiceExecutor<IExtractionService> mServiceExecutor;

    public Extractor(Context context) {
        Log.m9289d(TAG, TAG);
        this.mServiceExecutor = createExecutor(context);
    }

    private File createFolder(String str) {
        File file = new File(this.mServiceExecutor.context.getFilesDir().getAbsolutePath(), str);
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        Log.m9289d(TAG, "extract_image folder creation failed");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$0(AppInfo appInfo, String str, ExtractionCategory extractionCategory, Map map, LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IExtractionService) this.mServiceExecutor.getService()).extractor3(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), str, extractionCategory.name(), llmServiceObserver2, map);
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$1(ExtractionInputParams extractionInputParams, AppInfo.RequestType requestType, AppInfo appInfo, Map map, LlmServiceObserver2 llmServiceObserver2) throws Throwable {
        RemoteException remoteException;
        Throwable th2;
        ParcelFileDescriptor parcelFileDescriptor;
        File fileCreateFolder;
        ParcelFileDescriptor parcelFileDescriptorOpen = null;
        try {
            try {
                if (extractionInputParams.getData() != null && (fileCreateFolder = createFolder("extract_image")) != null) {
                    File file = new File(fileCreateFolder, "extract_image_file");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            fileOutputStream.write(extractionInputParams.getData());
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 268435456);
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException e2) {
                        Log.m9291e(TAG, "datafile failure: " + e2.getMessage());
                    }
                }
                ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptorOpen;
                try {
                    try {
                        if (requestType == AppInfo.RequestType.CLOUD) {
                            parcelFileDescriptor = parcelFileDescriptor2;
                            ((IExtractionService) this.mServiceExecutor.getService()).extractorMultiModal(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), extractionInputParams.getInputText(), extractionInputParams.getCategory().getName(), extractionInputParams.getDataMimeType(), parcelFileDescriptor, llmServiceObserver2, map);
                        } else {
                            ((IExtractionService) this.mServiceExecutor.getService()).extractorMultiModalOnDeviceOnly(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), extractionInputParams.getInputText(), extractionInputParams.getCategory().getName(), parcelFileDescriptor2, llmServiceObserver2, map);
                            parcelFileDescriptor = parcelFileDescriptor2;
                        }
                        if (parcelFileDescriptor != null) {
                            try {
                                parcelFileDescriptor.close();
                            } catch (IOException e11) {
                                Log.m9291e(TAG, "pfd close error: " + e11.getMessage());
                            }
                        }
                    } catch (RemoteException e12) {
                        e = e12;
                        remoteException = e;
                        throw new RuntimeException(remoteException);
                    } catch (Throwable th5) {
                        th = th5;
                        th2 = th;
                        parcelFileDescriptorOpen = parcelFileDescriptor;
                        if (parcelFileDescriptorOpen == null) {
                            throw th2;
                        }
                        try {
                            parcelFileDescriptorOpen.close();
                            throw th2;
                        } catch (IOException e13) {
                            Log.m9291e(TAG, "pfd close error: " + e13.getMessage());
                            throw th2;
                        }
                    }
                } catch (RemoteException e14) {
                    e = e14;
                    parcelFileDescriptor = parcelFileDescriptor2;
                } catch (Throwable th6) {
                    th = th6;
                    parcelFileDescriptor = parcelFileDescriptor2;
                }
            } catch (Throwable th7) {
                th2 = th7;
            }
        } catch (RemoteException e15) {
            remoteException = e15;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$extract$2(ExtractionMultiInputParams extractionMultiInputParams, AppInfo.RequestType requestType, AppInfo appInfo, Map map, LlmServiceObserver2 llmServiceObserver2) {
        ArrayList<ParcelFileDescriptor> arrayList = new ArrayList();
        try {
            try {
                List<byte[]> dataList = extractionMultiInputParams.getDataList();
                File fileCreateFolder = createFolder("extract_image");
                if (fileCreateFolder != null) {
                    for (int i11 = 0; i11 < dataList.size(); i11++) {
                        File file = new File(fileCreateFolder, "extract_image_file_" + i11);
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                fileOutputStream.write(dataList.get(i11));
                                arrayList.add(ParcelFileDescriptor.open(file, 268435456));
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                try {
                                    fileOutputStream.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                                throw th2;
                            }
                        } catch (IOException e2) {
                            Log.m9291e(TAG, "datafile failure: " + e2.getMessage());
                        }
                    }
                }
                if (requestType == AppInfo.RequestType.CLOUD) {
                    ((IExtractionService) this.mServiceExecutor.getService()).extractorMultiModal2(new AuthHeader(appInfo).generateHeaderMap(this.mServiceExecutor.context), extractionMultiInputParams.getInputText(), extractionMultiInputParams.getCategory().getName(), extractionMultiInputParams.getDataMimeTypeList(), arrayList, llmServiceObserver2, map);
                } else {
                    Log.m9291e(TAG, "ExtractionMultiInput requestType: " + requestType + ", now only support CLOUD");
                }
                for (ParcelFileDescriptor parcelFileDescriptor : arrayList) {
                    if (parcelFileDescriptor != null) {
                        try {
                            parcelFileDescriptor.close();
                        } catch (IOException e11) {
                            Log.m9291e(TAG, "pfd close error: " + e11.getMessage());
                        }
                    }
                }
            } catch (RemoteException e12) {
                throw new RuntimeException(e12);
            }
        } catch (Throwable th4) {
            for (ParcelFileDescriptor parcelFileDescriptor2 : arrayList) {
                if (parcelFileDescriptor2 != null) {
                    try {
                        parcelFileDescriptor2.close();
                    } catch (IOException e13) {
                        Log.m9291e(TAG, "pfd close error: " + e13.getMessage());
                    }
                }
            }
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$3(LlmServiceObserver2 llmServiceObserver2) {
        try {
            ((IExtractionService) this.mServiceExecutor.getService()).unLoadModel();
            llmServiceObserver2.onNext(new ArrayList());
        } catch (RemoteException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$4(Task task) {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("connected: "), TAG);
        this.mServiceExecutor.deInit();
    }

    public LanguageServiceExecutor<IExtractionService> createExecutor(Context context) {
        return LanguageServiceExecutors.extraction(context);
    }

    public Task<Result> extract(AppInfo appInfo, String str, ExtractionCategory extractionCategory) {
        return extract(appInfo, str, extractionCategory, new HashMap());
    }

    public void release() {
        AbstractC2834b.m8508y(this.mServiceExecutor, new StringBuilder("release: "), TAG);
        if (Feature.checkFeature(this.mServiceExecutor.context, "FEATURE_SIVS_EXTRACTION_ONDEVICE") != 0) {
            this.mServiceExecutor.deInit();
            return;
        }
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_SIVS_EXTRACTION", false, new C3011r(6, this), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        llmServiceRunnable.getTask().addOnCompleteListener(new C3005l(3, this));
    }

    public Task<Result> extract(AppInfo appInfo, String str, ExtractionCategory extractionCategory, Map<String, String> map) {
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable("FEATURE_SIVS_EXTRACTION", appInfo.isStreamingMode(), new C2995b(this, appInfo, str, extractionCategory, map, 3), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> extract(AppInfo appInfo, ExtractionInputParams extractionInputParams) {
        return extract(appInfo, extractionInputParams, new HashMap());
    }

    public Task<Result> extract(AppInfo appInfo, ExtractionInputParams extractionInputParams, Map<String, String> map) {
        AppInfo.RequestType requestType = appInfo.getRequestType();
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(requestType == AppInfo.RequestType.CLOUD ? "FEATURE_SIVS_EXTRACTION" : "FEATURE_SIVS_EXTRACTION_ONDEVICE", appInfo.isStreamingMode(), new C2995b(this, extractionInputParams, requestType, appInfo, map, 1), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }

    public Task<Result> extract(AppInfo appInfo, ExtractionMultiInputParams extractionMultiInputParams, Map<String, String> map) {
        AppInfo.RequestType requestType = appInfo.getRequestType();
        LlmServiceRunnable llmServiceRunnable = new LlmServiceRunnable(requestType == AppInfo.RequestType.CLOUD ? "FEATURE_SIVS_EXTRACTION" : "FEATURE_SIVS_EXTRACTION_ONDEVICE", appInfo.isStreamingMode(), new C2995b(this, extractionMultiInputParams, requestType, appInfo, map, 2), new C2994a(0));
        this.mServiceExecutor.execute(llmServiceRunnable);
        return llmServiceRunnable.getTask();
    }
}

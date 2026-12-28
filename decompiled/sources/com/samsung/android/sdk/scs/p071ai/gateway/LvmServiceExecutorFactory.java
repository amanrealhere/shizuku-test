package com.samsung.android.sdk.scs.p071ai.gateway;

import android.content.Context;
import android.os.IInterface;
import com.samsung.android.sdk.pen.ocr.C2885a;
import com.samsung.android.sdk.scs.base.utils.BaseConstants;
import java.util.Objects;
import p028b5.C1029k;

/* JADX INFO: loaded from: classes2.dex */
public class LvmServiceExecutorFactory extends AiServiceExecutorFactory implements ILvmServiceExecutorFactory {

    /* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.gateway.LvmServiceExecutorFactory$1 */
    public static /* synthetic */ class C29881 {

        /* JADX INFO: renamed from: $SwitchMap$com$samsung$android$sdk$scs$ai$gateway$AiServiceExecutorFactory$ServiceType */
        static final /* synthetic */ int[] f18347x32fda04;

        static {
            int[] iArr = new int[AiServiceExecutorFactory.ServiceType.values().length];
            f18347x32fda04 = iArr;
            try {
                iArr[AiServiceExecutorFactory.ServiceType.AI_CORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public LvmServiceExecutorFactory(Context context) {
        super(context);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.ILvmServiceExecutorFactory
    public AiServiceExecutor<? extends IInterface> createImageEditor(AiServiceExecutorFactory.ServiceType serviceType, String str) {
        return createService(serviceType, str, BaseConstants.SERVICE_ACTION.ACTION_ON_DEVICE_SERVICE, new C1029k(20), BaseConstants.SERVICE_ACTION.ACTION_IMAGE_EDITOR_SERVICE, new C1029k(21));
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorFactory
    public <T extends IInterface> AiServiceExecutor<T> createService(AiServiceExecutorFactory.ServiceType serviceType, String str, String str2, AiServiceExecutorFactory.ServiceStubFactory<T> serviceStubFactory, String str3, AiServiceExecutorFactory.ServiceStubFactory<T> serviceStubFactory2) {
        String servicePackage = getServicePackage(serviceType);
        if (AiServiceExecutorFactory.ServiceType.AI_CORE.equals(serviceType)) {
            Context context = this.context;
            Objects.requireNonNull(serviceStubFactory);
            return new AiServiceExecutor<>(context, serviceType, new C2885a(1, serviceStubFactory), str2, servicePackage);
        }
        Context context2 = this.context;
        Objects.requireNonNull(serviceStubFactory2);
        return new AiServiceExecutor<>(context2, serviceType, new C2885a(1, serviceStubFactory2), str3, servicePackage);
    }

    @Override // com.samsung.android.sdk.scs.p071ai.gateway.AiServiceExecutorFactory
    public String getServicePackage(AiServiceExecutorFactory.ServiceType serviceType) {
        return C29881.f18347x32fda04[serviceType.ordinal()] != 1 ? BaseConstants.PACKAGE_INFO.PACKAGE_VISUAL_CLOUD_CORE_SERVICES : BaseConstants.PACKAGE_INFO.PACKAGE_AICORE_SERVICES;
    }
}

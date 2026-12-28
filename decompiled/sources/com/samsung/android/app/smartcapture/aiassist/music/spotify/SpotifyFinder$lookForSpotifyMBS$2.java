package com.samsung.android.app.smartcapture.aiassist.music.spotify;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "Lcom/samsung/android/app/smartcapture/aiassist/music/spotify/SpotifyFinder$ComponentProvider;", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.music.spotify.SpotifyFinder$lookForSpotifyMBS$2", m18691f = "SpotifyFinder.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class SpotifyFinder$lookForSpotifyMBS$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ SpotifyFinder f12121e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpotifyFinder$lookForSpotifyMBS$2(SpotifyFinder spotifyFinder, Continuation continuation) {
        super(2, continuation);
        this.f12121e = spotifyFinder;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new SpotifyFinder$lookForSpotifyMBS$2(this.f12121e, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SpotifyFinder$lookForSpotifyMBS$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        List<ResolveInfo> listQueryIntentServices = this.f12121e.f12118a.queryIntentServices(new Intent("android.media.browse.MediaBrowserService"), 64);
        AbstractC6405j.m14277e(listQueryIntentServices, "queryIntentServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listQueryIntentServices) {
            String packageName = ((ResolveInfo) obj2).serviceInfo.packageName;
            AbstractC6405j.m14277e(packageName, "packageName");
            if ("com.spotify.music.debug".equals(packageName) || "com.spotify.music".equals(packageName) || "com.spotify.music.canary".equals(packageName)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = ((ResolveInfo) it.next()).serviceInfo;
            arrayList2.add(new SpotifyFinder.ComponentProvider.FoundPackage(new ComponentName(serviceInfo.packageName, serviceInfo.name)));
        }
        SpotifyFinder.ComponentProvider.FoundPackage foundPackage = (SpotifyFinder.ComponentProvider.FoundPackage) AbstractC7332o.m15722J(arrayList2);
        return foundPackage != null ? foundPackage : SpotifyFinder.ComponentProvider.NotFound.f12120a;
    }
}

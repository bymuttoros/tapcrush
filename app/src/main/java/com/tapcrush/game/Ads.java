package com.tapcrush.game;
import android.os.SystemClock;
import android.widget.Toast;
import com.google.android.gms.ads.*;
import com.google.android.gms.ads.rewarded.*;
import com.google.android.gms.ads.interstitial.*;
import com.google.android.ump.*;

/** Development only: official Google demo IDs, never live revenue. */
final class Ads {
 private final MainActivity a;
 private final ConsentInformation consent;
 private RewardedAd reward;
 private InterstitialAd inter;
 private boolean initialized,loadingR,loadingI,showing,dead;
 private long lastInter;
 Ads(MainActivity a){this.a=a;consent=UserMessagingPlatform.getConsentInformation(a);}
 void start(){consent.requestConsentInfoUpdate(a,new ConsentRequestParameters.Builder().build(),()->UserMessagingPlatform.loadAndShowConsentFormIfRequired(a,e->init()),e->init());}
 private void init(){if(dead||initialized||!consent.canRequestAds())return;initialized=true;MobileAds.initialize(a,status->a.runOnUiThread(()->{loadR();loadI();}));}
 void privacy(){if(dead)return;if(consent.getPrivacyOptionsRequirementStatus()==ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED){UserMessagingPlatform.showPrivacyOptionsForm(a,e->{reward=null;inter=null;init();loadR();loadI();});}else toast(a.t("Gizlilik seçeneği şu anda gerekli değil.","Privacy options are not currently required."));}
 private boolean allowed(){return !dead&&initialized&&consent.canRequestAds();}
 private void loadR(){if(!allowed()||loadingR||reward!=null)return;loadingR=true;RewardedAd.load(a,"ca-app-pub-3940256099942544/5224354917",new AdRequest.Builder().build(),new RewardedAdLoadCallback(){public void onAdLoaded(RewardedAd ad){loadingR=false;if(!dead)reward=ad;}public void onAdFailedToLoad(LoadAdError e){loadingR=false;}});}
 private void loadI(){if(!allowed()||loadingI||inter!=null)return;loadingI=true;InterstitialAd.load(a,"ca-app-pub-3940256099942544/1033173712",new AdRequest.Builder().build(),new InterstitialAdLoadCallback(){public void onAdLoaded(InterstitialAd ad){loadingI=false;if(!dead)inter=ad;}public void onAdFailedToLoad(LoadAdError e){loadingI=false;}});}
 void reward(Runnable earned){reward(earned,()->{});}
 void reward(Runnable earned,Runnable closed){if(!allowed()||reward==null||showing){toast(a.t("Reklam hazır değil. Daha sonra dene.","Ad not ready. Try again later."));loadR();closed.run();return;}RewardedAd ad=reward;reward=null;showing=true;ad.setFullScreenContentCallback(new FullScreenContentCallback(){public void onAdDismissedFullScreenContent(){done();}public void onAdFailedToShowFullScreenContent(AdError e){done();}private void done(){showing=false;if(!dead){loadR();closed.run();}}});ad.show(a,item->{if(!dead)earned.run();});}
 void interstitial(){long now=SystemClock.elapsedRealtime();if(!allowed()||showing||inter==null||(lastInter!=0&&now-lastInter<120000)){loadI();return;}InterstitialAd ad=inter;inter=null;showing=true;lastInter=now;ad.setFullScreenContentCallback(new FullScreenContentCallback(){public void onAdDismissedFullScreenContent(){done();}public void onAdFailedToShowFullScreenContent(AdError e){done();}private void done(){showing=false;loadI();}});ad.show(a);}
 private void toast(String s){if(!dead)Toast.makeText(a,s,Toast.LENGTH_SHORT).show();}
 void destroy(){dead=true;reward=null;inter=null;}
}

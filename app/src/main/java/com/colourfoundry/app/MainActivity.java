package com.colourfoundry.app;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.webkit.*;
import android.widget.Toast;
import android.util.Base64;
import java.io.*;

public class MainActivity extends Activity {
    private WebView web;
    private ValueCallback<Uri[]> chooser;
    private byte[] pendingImage;
    private static final int PICK=10, SAVE=11;
    @Override public void onCreate(Bundle b){super.onCreate(b);web=new WebView(this);setContentView(web);
        WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(false);s.setAllowContentAccess(true);s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        web.addJavascriptInterface(new Bridge(),"Android");
        web.setWebViewClient(new WebViewClient(){
            @Override public WebResourceResponse shouldInterceptRequest(WebView v,WebResourceRequest req){Uri u=req.getUrl();if("https".equals(u.getScheme())&&"appassets.androidplatform.net".equals(u.getHost())&&"/index.html".equals(u.getPath())){try{return new WebResourceResponse("text/html","UTF-8",getAssets().open("index.html"));}catch(IOException e){return null;}}return new WebResourceResponse("text/plain","UTF-8",new ByteArrayInputStream(new byte[0]));}
            @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest req){return !"https://appassets.androidplatform.net/index.html".equals(req.getUrl().toString());}
        });
        web.setWebChromeClient(new WebChromeClient(){@Override public boolean onShowFileChooser(WebView view,ValueCallback<Uri[]> cb,FileChooserParams params){if(chooser!=null)chooser.onReceiveValue(null);chooser=cb;Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);String[] accepts=params.getAcceptTypes(); boolean json=false; if(accepts!=null)for(String a:accepts){if(a!=null&&(a.contains("json")||a.equals(".json")))json=true;} i.setType(json?"*/*":"image/*");i.addCategory(Intent.CATEGORY_OPENABLE);try{startActivityForResult(i,PICK);}catch(Exception e){chooser=null;cb.onReceiveValue(null);}return true;}});
        web.loadUrl("https://appassets.androidplatform.net/index.html");
    }
    public class Bridge {@JavascriptInterface public void saveImage(String name,String mime,String data){runOnUiThread(()->{try{pendingImage=Base64.decode(data,Base64.DEFAULT);Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.setType(mime);i.addCategory(Intent.CATEGORY_OPENABLE);i.putExtra(Intent.EXTRA_TITLE,name);startActivityForResult(i,SAVE);}catch(Exception e){pendingImage=null;Toast.makeText(MainActivity.this,"Export failed",Toast.LENGTH_LONG).show();}});}}
    @Override protected void onActivityResult(int request,int result,Intent data){super.onActivityResult(request,result,data);if(request==PICK){if(chooser!=null){chooser.onReceiveValue(result==RESULT_OK&&data!=null&&data.getData()!=null?new Uri[]{data.getData()}:null);chooser=null;}}else if(request==SAVE){if(result==RESULT_OK&&data!=null&&pendingImage!=null){try(OutputStream o=getContentResolver().openOutputStream(data.getData())){if(o==null)throw new IOException();o.write(pendingImage);Toast.makeText(this,"Artwork saved",Toast.LENGTH_SHORT).show();}catch(Exception e){Toast.makeText(this,"Unable to save artwork",Toast.LENGTH_LONG).show();}}pendingImage=null;}}
    @Override public void onBackPressed(){web.evaluateJavascript("var d=document.querySelector('dialog[open]');if(d){d.close('cancel')}else if(document.getElementById('game').style.display==='flex'){document.getElementById('back').click()}else{false}",null);}
}

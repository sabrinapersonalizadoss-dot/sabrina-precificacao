package br.com.sabrina.precificacao
import android.app.Activity
import android.os.Bundle
import android.webkit.*
import android.content.Intent
import android.graphics.Bitmap
import android.print.PrintManager
import android.content.Context
class MainActivity: Activity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
 val w=WebView(this); w.settings.javaScriptEnabled=true; w.settings.domStorageEnabled=true
 w.webChromeClient=WebChromeClient(); w.webViewClient=WebViewClient()
 w.addJavascriptInterface(Bridge(),"Android"); setContentView(w);w.loadUrl("file:///android_asset/index.html")
 }
 inner class Bridge{
 @JavascriptInterface fun shareText(txt:String){val i=Intent(Intent.ACTION_SEND);i.type="text/plain";i.putExtra(Intent.EXTRA_TEXT,txt);startActivity(Intent.createChooser(i,"Enviar orçamento"))}
 }
}
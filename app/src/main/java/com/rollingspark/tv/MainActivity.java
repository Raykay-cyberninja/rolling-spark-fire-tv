package com.rollingspark.tv;
import android.app.Activity;import android.os.Bundle;import android.view.KeyEvent;import android.view.View;import android.webkit.WebView;import android.graphics.Color;
public class MainActivity extends Activity {
 private WebView web;
 @Override public void onCreate(Bundle state){super.onCreate(state);web=new WebView(this);web.setBackgroundColor(Color.BLACK);web.getSettings().setJavaScriptEnabled(true);web.getSettings().setDomStorageEnabled(true);web.getSettings().setAllowContentAccess(false);setContentView(web);immersive();web.loadUrl("file:///android_asset/index.html");}
 private void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)immersive();}
 @Override public boolean dispatchKeyEvent(KeyEvent e){String k;switch(e.getKeyCode()){case KeyEvent.KEYCODE_DPAD_LEFT:k="ArrowLeft";break;case KeyEvent.KEYCODE_DPAD_RIGHT:k="ArrowRight";break;case KeyEvent.KEYCODE_DPAD_UP:k="ArrowUp";break;case KeyEvent.KEYCODE_DPAD_DOWN:k="ArrowDown";break;case KeyEvent.KEYCODE_DPAD_CENTER:case KeyEvent.KEYCODE_ENTER:case KeyEvent.KEYCODE_BUTTON_A:k="Enter";break;case KeyEvent.KEYCODE_BACK:k="Escape";break;default:return super.dispatchKeyEvent(e);}if(e.getRepeatCount()==0)web.evaluateJavascript("window.tvKey && window.tvKey('"+k+"',"+(e.getAction()==KeyEvent.ACTION_DOWN)+")",null);return true;}
 @Override protected void onPause(){super.onPause();web.evaluateJavascript("if(mode==='play'){mode='pause';menu=0;keys.clear()}",null);web.onPause();}
 @Override protected void onResume(){super.onResume();if(web!=null)web.onResume();}
}
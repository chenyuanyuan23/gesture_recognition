package com.wx.gesture_recognition;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.MethodChannel.MethodCallHandler;
import io.flutter.plugin.common.MethodChannel.Result;
//import io.flutter.plugin.common.PluginRegistry.Registrar;

/** GestureRecognitionPlugin */
public class GestureRecognitionPlugin implements FlutterPlugin,MethodCallHandler {

  private static MethodChannel channel;
  /** Plugin registration. */
//  public static void registerWith(Registrar registrar) {
//    // final MethodChannel channel = new MethodChannel(registrar.messenger(), "gesture_recognition");
//    // channel.setMethodCallHandler(new GestureRecognitionPlugin());
//      final GestureRecognitionPlugin instance = new GestureRecognitionPlugin();
//      instance.onAttachedToEngine(registrar.messenger());
//  }

  @Override
  public void onAttachedToEngine( FlutterPluginBinding binding) {
    // TODO: your plugin is now attached to a Flutter experience.
    onAttachedToEngine(binding.getBinaryMessenger());
    // this._vibrator = (Vibrator)bingding.getApplicationContext().getSystemService(Context.VIBRATOR_SERVICE);
  }
 
  private void onAttachedToEngine(BinaryMessenger messenger){
    channel = new MethodChannel(messenger, "gesture_recognition");
    channel.setMethodCallHandler(new GestureRecognitionPlugin());
  }

  @Override
  public void onDetachedFromEngine( FlutterPluginBinding binding) {
    // TODO: your plugin is no longer attached to a Flutter experience.
    channel.setMethodCallHandler(null);
  }

  @Override
  public void onMethodCall(MethodCall call, Result result) {
    if (call.method.equals("getPlatformVersion")) {
      result.success("Android " + android.os.Build.VERSION.RELEASE);
    } else {
      result.notImplemented();
    }
  }
}

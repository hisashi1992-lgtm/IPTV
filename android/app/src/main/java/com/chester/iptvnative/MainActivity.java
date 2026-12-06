package com.chester.iptvnative;

import android.app.Activity;
import android.app.PictureInPictureParams;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Build;
import android.util.Rational;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.*;
import android.content.Intent;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import org.json.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

@UnstableApi
public class MainActivity extends Activity {
 private static final int BG=0xff0b1018, PANEL=0xff171f2b, TEXT=0xfff2f6ff, MUTED=0xffaab9cc, ACCENT=0xffb3d7ff;
 private static final int IMPORT=51;
 private final List<Channel> channels=new ArrayList<>();
 private ExoPlayer player;
 private PlayerView video;
 private LinearLayout root, body, list, controls;
 private ScrollView scroll;
 private TextView heading, status, count;
 private int selected=0, backup=0;
 private boolean fullscreen=false, inPip=false;
 private static class Stream { String url,mime; Stream(String u,String m){url=u;mime=m;} }
 private static class Channel { String name; List<Stream> streams=new ArrayList<>(); Channel(String n){name=n;} }
 private int dp(float n){return Math.round(n*getResources().getDisplayMetrics().density);}
 private GradientDrawable surface(int color,int stroke){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(12));d.setStroke(dp(1),stroke);return d;}
 private TextView label(String s,int size,int color){TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(color);return v;}
 private Button button(String s,View.OnClickListener click){Button b=new Button(this);b.setText(s);b.setTextColor(TEXT);b.setTextSize(13);b.setAllCaps(false);b.setMinHeight(dp(48));b.setBackground(surface(PANEL,0xff35465a));b.setOnClickListener(click);return b;}
 private void add(LinearLayout l,View v,int w,int h,int margin){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h);p.setMargins(0,0,0,dp(margin));l.addView(v,p);}
 private String read(InputStream i)throws IOException{try(InputStream in=i;ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] b=new byte[4096];int n,total=0;while((n=in.read(b))!=-1){total+=n;if(total>2000000)throw new IOException("Playlist too large");out.write(b,0,n);}return out.toString(StandardCharsets.UTF_8.name());}}
 private void loadBundled(){try{JSONArray a=new JSONArray(read(getAssets().open("channels.json")));for(int i=0;i<a.length();i++){JSONObject obj=a.getJSONObject(i);Channel c=new Channel(obj.getString("name"));JSONArray ss=obj.getJSONArray("streams");for(int j=0;j<ss.length();j++){JSONObject st=ss.getJSONObject(j);c.streams.add(new Stream(st.getString("url"),st.getString("mime")));}channels.add(c);}}catch(Exception e){Toast.makeText(this,"頻道讀取失敗",Toast.LENGTH_LONG).show();}}
 @Override public void onCreate(Bundle state){super.onCreate(state);getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);loadBundled();
  player=new ExoPlayer.Builder(this).build();
  player.setAudioAttributes(androidx.media3.common.AudioAttributes.DEFAULT,true);
  player.addListener(new Player.Listener(){
   @Override public void onPlaybackStateChanged(int s){if(status==null)return;if(s==Player.STATE_BUFFERING)status.setText("正在連接…");else if(s==Player.STATE_READY)status.setText(player.getPlayWhenReady()?"播放就緒":"暫停");else if(s==Player.STATE_ENDED)status.setText("播放結束");}
   @Override public void onIsPlayingChanged(boolean playing){if(playing&&status!=null)status.setText("● LIVE");}
   @Override public void onPlayerError(PlaybackException e){if(status!=null)status.setText("播放失敗 · "+e.getErrorCodeName()+" · 可重試或選下一台");}
  });
  root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(BG);root.setPadding(dp(16),dp(12),dp(16),dp(12));setContentView(root);
  root.setOnApplyWindowInsetsListener((v,insets)->{int p=fullscreen||inPip?0:dp(16);root.setPadding(insets.getSystemWindowInsetLeft()+p,insets.getSystemWindowInsetTop()+(p==0?0:dp(12)),insets.getSystemWindowInsetRight()+p,insets.getSystemWindowInsetBottom()+(p==0?0:dp(12)));return insets;});
  heading=label("IPTV  /  MULTI-FORMAT",20,TEXT);heading.setTypeface(null,Typeface.BOLD);add(root,heading,-1,-2,12);
  body=new LinearLayout(this);body.setOrientation(LinearLayout.VERTICAL);root.addView(body,new LinearLayout.LayoutParams(-1,0,1));
  video=new PlayerView(this);video.setPlayer(player);video.setUseController(true);video.setShowBuffering(PlayerView.SHOW_BUFFERING_WHEN_PLAYING);video.setBackgroundColor(Color.BLACK);body.addView(video,new LinearLayout.LayoutParams(-1,dp(220)));
  status=label("選擇頻道",13,MUTED);add(body,status,-1,-2,8);
  controls=new LinearLayout(this);controls.setOrientation(LinearLayout.HORIZONTAL);add(body,controls,-1,-2,12);
  String[] labels={"播放 / 暫停","重試","下一台","全螢幕","浮窗"};
  View.OnClickListener[] actions={v->{if(player.isPlaying())player.pause();else if(player.getMediaItemCount()==0)play(selected,0);else player.play();},v->play(selected,backup),v->{if(!channels.isEmpty())play((selected+1)%channels.size(),0);},v->toggleFull(),v->pip()};
  for(int i=0;i<labels.length;i++){LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,-2,1);lp.setMargins(dp(2),0,dp(2),0);controls.addView(button(labels[i],actions[i]),lp);}
  count=label("",14,ACCENT);add(body,count,-1,-2,8);
  scroll=new ScrollView(this);list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);scroll.addView(list);body.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));
  Button imp=button("匯入已授權 M3U 清單",v->{Intent it=new Intent(Intent.ACTION_OPEN_DOCUMENT);it.setType("*/*");it.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(it,IMPORT);});add(body,imp,-1,-2,0);render();root.requestApplyInsets();
 }
 private void render(){list.removeAllViews();count.setText("SELECT CHANNEL  ·  "+channels.size()+" 個頻道");for(int i=0;i<channels.size();i++){final int n=i;Button b=button(channels.get(i).name+(selected==i?"  ●":""),v->play(n,0));b.setGravity(android.view.Gravity.CENTER_VERTICAL|android.view.Gravity.LEFT);b.setPadding(dp(14),0,dp(14),0);if(selected==i){b.setTextColor(ACCENT);b.setBackground(surface(0xff223247,ACCENT));}add(list,b,-1,dp(54),6);}}
 private void play(int n,int source){if(n<0||n>=channels.size())return;Channel c=channels.get(n);if(source>=c.streams.size())return;selected=n;backup=source;Stream stream=c.streams.get(source);MediaItem.Builder item=new MediaItem.Builder().setUri(stream.url);if(stream.mime!=null&&!stream.mime.isEmpty())item.setMimeType(stream.mime);player.setMediaItem(item.build());player.prepare();player.play();status.setText(c.name+" · 正在連接");render();}
 private void toggleFull(){fullscreen=!fullscreen;applyMode();}
 private void pip(){if(getPackageManager().hasSystemFeature("android.software.picture_in_picture"))try{enterPictureInPictureMode(new PictureInPictureParams.Builder().setAspectRatio(new Rational(16,9)).build());}catch(Exception e){Toast.makeText(this,"浮窗不可用",Toast.LENGTH_SHORT).show();}}
 private void applyMode(){boolean hide=fullscreen||inPip;for(int i=0;i<body.getChildCount();i++)body.getChildAt(i).setVisibility(i==0||!hide?View.VISIBLE:View.GONE);heading.setVisibility(hide?View.GONE:View.VISIBLE);video.setUseController(!inPip);video.setLayoutParams(hide?new LinearLayout.LayoutParams(-1,0,1):new LinearLayout.LayoutParams(-1,dp(220)));if(Build.VERSION.SDK_INT>=30){WindowInsetsController c=getWindow().getInsetsController();if(c!=null){if(fullscreen)c.hide(WindowInsets.Type.systemBars());else c.show(WindowInsets.Type.systemBars());}}root.requestApplyInsets();}
 @Override public void onPictureInPictureModeChanged(boolean mode,Configuration config){super.onPictureInPictureModeChanged(mode,config);inPip=mode;applyMode();}
 @Override public void onBackPressed(){if(fullscreen){toggleFull();return;}super.onBackPressed();}
 @Override protected void onStop(){super.onStop();if(!isInPictureInPictureMode()&&player!=null)player.pause();}
 @Override protected void onDestroy(){if(player!=null)player.release();super.onDestroy();}
 private String mime(String url){String p=Uri.parse(url).getPath();if(p==null)return null;p=p.toLowerCase(Locale.ROOT);if(p.endsWith(".m3u8")||p.endsWith(".m3u"))return MimeTypes.APPLICATION_M3U8;if(p.endsWith(".mpd"))return MimeTypes.APPLICATION_MPD;return null;}
 @Override protected void onActivityResult(int req,int result,Intent data){super.onActivityResult(req,result,data);if(req!=IMPORT||result!=RESULT_OK||data==null||data.getData()==null)return;try{String content=read(getContentResolver().openInputStream(data.getData()));String pending=null;int added=0;Set<String> names=new HashSet<>();for(Channel c:channels)names.add(c.name.toLowerCase(Locale.ROOT).replaceAll("\\s+",""));for(String l:content.split("\\r?\\n")){l=l.trim();if(l.startsWith("#EXTINF:")){int i=l.lastIndexOf(',');pending=i>=0?l.substring(i+1).trim():null;}else if(!l.isEmpty()&&!l.startsWith("#")&&pending!=null){String key=pending.toLowerCase(Locale.ROOT).replaceAll("\\s+","");Uri u=Uri.parse(l);if(("http".equals(u.getScheme())||"https".equals(u.getScheme()))&&u.getHost()!=null&&!names.contains(key)&&!key.contains("astroaod")&&!key.isEmpty()){Channel c=new Channel(pending);c.streams.add(new Stream(l,mime(l)));channels.add(c);names.add(key);added++;}pending=null;}}render();Toast.makeText(this,"已加入 "+added+" 個頻道（未驗證播放）",Toast.LENGTH_LONG).show();}catch(Exception e){Toast.makeText(this,"無法讀取清單",Toast.LENGTH_LONG).show();}}
}

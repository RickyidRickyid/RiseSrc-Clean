package rip.vantage.network.handler;

import java.net.URI;
import java.security.SecureRandom;
import java.util.concurrent.CountDownLatch;
import javax.websocket.ClientEndpoint;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import org.json.JSONObject;
import rise.local.config.ConfigRuntime;

@ClientEndpoint(
   configurator = a.class
)
public class c {
   private rip.vantage.network.core.a eVD;
   private Session eVE;
   public static rip.vantage.commons.util.time.a eVF;
   private static volatile boolean eVG;
   private static volatile long eVH;
   private static volatile long eVI;
   private static volatile long eVJ;
   private static final SecureRandom eVK;
   private volatile byte[] eVL;
   private volatile byte[] eVM;
   private volatile boolean eVN;
   private volatile CountDownLatch eVO;
   private static final long eVP = 2000L;
   private static volatile boolean eVQ;

   public c() {
      eVF = new rip.vantage.commons.util.time.a();
   }

   @OnOpen
   public void a(Session var1) {
   }

   @OnMessage
   public void kn(String var1) {
   }

   public void aLP() {
   }

   public void connect() {
   }

   private URI aLQ() {
      return null;
   }

   private void b(URI var1) {
   }

   private void aLR() {
   }

   private void ko(String var1) {
   }

   private boolean kp(String var1) {
      return false;
   }

   private void aLS() {
   }

   public void sendMessage(String var1) {
      ConfigRuntime.sendMessage(var1);
   }

   public void o(byte[] var1) {
   }

   private boolean b(JSONObject var1) {
      return false;
   }

   private void aLT() {
   }

   public void close() {
   }

   public Session aLU() {
      return null;
   }

   public static boolean aLV() {
      return false;
   }

   private static void aLW() {
   }

   private static boolean aLX() {
      return false;
   }

   private void aLY() {
   }

   public static long aLZ() {
      return 0L;
   }

   public static long aMa() {
      return 0L;
   }

   public static void aMb() {
   }
}

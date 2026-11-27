package com.alan.clients.util.account.auth;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import hackclient.rise.akr;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;

class MicrosoftLogin$Handler implements HttpHandler {
   MicrosoftLogin$Handler() {
   }

   @Override
   public void handle(HttpExchange var1) {
      if (var1.getRequestMethod().equals("GET")) {
         List<NameValuePair> var2 = URLEncodedUtils.parse(var1.getRequestURI(), StandardCharsets.UTF_8.name());
         boolean var3 = false;

         for (NameValuePair var5 : var2) {
            if (var5.getName().equals("code")) {
               this.bk(var5.getValue());
               var3 = true;
               break;
            }
         }

         if (!var3) {
            this.a(var1, "Cannot authenticate.");
         } else {
            this.a(var1, "<html>You may now close this page, if you didn't specify an account then clear your cookies to select an individual one.</html>");
         }
      }

      MicrosoftLogin.stopServer();
   }

   private void bk(String var1) {
      String var2 = akr.a(
         "https://login.live.com/oauth20_token.srf",
         "client_id=ba89e6e0-8490-4a26-8746-f389a0d3ccc7&code="
            + var1
            + "&client_secret="
            + MicrosoftLogin.getClientSecret()
            + "&grant_type=authorization_code&redirect_uri=http://localhost:8247",
         false
      );
      a var3 = (a)MicrosoftLogin.gson.fromJson(var2, a.class);
      if (var3 == null) {
         MicrosoftLogin.callback.accept(null);
      } else {
         MicrosoftLogin.callback.accept(var3.aIj);
      }
   }

   private void a(HttpExchange var1, String var2) {
      try {
      OutputStream var3 = var1.getResponseBody();
      var1.getResponseHeaders().add("Content-Type", "text/html; charset=utf-8");
      var1.sendResponseHeaders(200, (long)var2.length());
      var3.write(var2.getBytes(StandardCharsets.UTF_8));
      var3.flush();
      var3.close();
   
      } catch (Throwable _st) {
         throw _sneakyThrow(_st);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException _sneakyThrow(Throwable var0) throws T {
      throw (T)var0;
   }
}

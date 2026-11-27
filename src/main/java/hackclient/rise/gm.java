package hackclient.rise;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface gm {
   Category category();

   boolean autoEnabled() default false;

   boolean allowDisable() default true;

   String description();

   String[] aliases();

   int keyBind() default 0;
}

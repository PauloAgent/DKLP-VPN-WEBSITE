package com.clayawky.sso.config;
import com.clayawky.sso.User.oauth2.Oauth2Filter;
import org.apache.shiro.cache.CacheManager;
import org.apache.shiro.cache.MemoryConstrainedCacheManager;
import org.apache.shiro.mgt.RememberMeManager;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.realm.Realm;
import org.apache.shiro.session.mgt.SessionManager;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.CookieRememberMeManager;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.apache.shiro.web.servlet.SimpleCookie;
import org.apache.shiro.web.session.mgt.DefaultWebSessionManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.servlet.Filter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
public class ShiroConfig {
@Bean
    public SessionManager sessionManager(){
    DefaultWebSessionManager sessionManager=new DefaultWebSessionManager();
    sessionManager.setSessionValidationSchedulerEnabled(false);
    sessionManager.setSessionIdUrlRewritingEnabled(false);
    sessionManager.setGlobalSessionTimeout(60*60*1000);
    return  sessionManager;
}


@Bean
public RememberMeManager rememberMeManager(){
    CookieRememberMeManager cManger=new CookieRememberMeManager();
    SimpleCookie cookie =new SimpleCookie("remenberMe");
    cookie.setMaxAge(7*24*60*60);
    cManger.setCookie(cookie);
    return  cManger;
}

@Bean
public  CacheManager shiroCacheManager(){
    return  new MemoryConstrainedCacheManager();
}
    @Bean("shiroFilter")
    public ShiroFilterFactoryBean shirFilter(SecurityManager securityManager) {
        ShiroFilterFactoryBean shiroFilter = new ShiroFilterFactoryBean();
        shiroFilter.setSecurityManager(securityManager);
        Map<String, Filter> filters = new HashMap<>();
        filters.put("oauth2", new Oauth2Filter());
        shiroFilter.setFilters(filters);
        Map<String, String> filterMap = new LinkedHashMap<>();
        filterMap.put("/user/login", "anon");
        filterMap.put("/user/regist", "anon");
        filterMap.put("/user/testoken", "anon");
        filterMap.put("/swagger-ui/**", "anon");
        filterMap.put("/v2/**", "anon");
        filterMap.put("/doc.html", "anon");
        filterMap.put("/swagger-ui.html", "anon");
        filterMap.put("/webjars/**", "anon");
        filterMap.put("/management", "perms[user:admin]");
        filterMap.put("/swagger-resources/**", "anon");
//        filterMap.put("/**", "oauth2");
        shiroFilter.setFilterChainDefinitionMap(filterMap);
        shiroFilter.setUnauthorizedUrl("/noauth");

        return shiroFilter;
    }

@Bean
public SecurityManager securityManager(Realm realm,
                                       CacheManager cacheManager,
                                       RememberMeManager rememberMeManager,
                                       SessionManager sessionManager){
    DefaultWebSecurityManager securityManager = new DefaultWebSecurityManager();
    securityManager.setRealm(realm);
    securityManager.setSessionManager(sessionManager);
    securityManager.setCacheManager(cacheManager);
    securityManager.setRememberMeManager(rememberMeManager);
    return securityManager;
}
}



package com.apps.archive.AppConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity

public class configSec {
    @Bean
	public UserDetailsService getUserDetailsService() {
		return new UserDetailServiceImpl();
	}
    @Bean
    public BCryptPasswordEncoder getPasswordEncoder(){
        return new BCryptPasswordEncoder();
    }
    @Bean
	public DaoAuthenticationProvider getDaoAuthProvider() {
		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
        daoAuthenticationProvider.setUserDetailsService(getUserDetailsService());
      daoAuthenticationProvider.setPasswordEncoder(getPasswordEncoder());
      return daoAuthenticationProvider;

    }
    protected void  configure(AuthenticationManagerBuilder auth){
        auth.authenticationProvider(getDaoAuthProvider());

    }
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
      return   http.csrf().disable()
        .authorizeRequests().antMatchers("/archive/**").hasRole("USER").antMatchers("/**")
        .permitAll().and().formLogin().loginPage("/Singin").loginProcessingUrl("/login")
        .defaultSuccessUrl("/archive/").and().build();
    }
}
 
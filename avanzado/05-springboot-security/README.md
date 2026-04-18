# Spring Security

## Índice
1. [¿Qué es Spring Security?](#qué-es-spring-security)
2. [Configuración básica](#configuración-básica)
3. [Autenticación](#autenticación)
4. [Autorización](#autorización)
5. [Security Filter Chain](#security-filter-chain)
6. [Con JWT](#con-jwt)
7. [Ejemplo completo](#ejemplo-completo)

---

## ¿Qué es Spring Security?

**Spring Security** es el framework de seguridad de Spring. Proporciona:
- Autenticación (quién eres)
- Autorización (qué puedes hacer)
- Protección contra ataques

```
┌─────────────────────────────────────────────────────┐
│           SPRING SECURITY                           │
├─────────────────────────────────────────────────────┤
│                                                     │
│  AUTENTICACIÓN      → Verificar identidad           │
│  AUTORIZACIÓN      → Verificar permisos            │
│  ENCRIPTACIÓN     → Proteger contraseñas         │
│  CSRF Protection  → Proteger formularios         │
│  CORS             → Cross-Origin requests        │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## Configuración básica

### Dependencia Maven

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
```

### SecurityFilterChain

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/publico/**").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .formLogin(withDefaults())
            .httpBasic(withDefaults());
        
        return http.build();
    }
}
```

---

## Autenticación

### InMemoryUserDetailsManager

```java
@Bean
public UserDetailsService users() {
    UserDetails user = User.builder()
        .username("user")
        .password("{noop}password")
        .roles("USER")
        .build();
    
    UserDetails admin = User.builder()
        .username("admin")
        .password("{noop}admin123")
        .roles("USER", "ADMIN")
        .build();
    
    return new InMemoryUserDetailsManager(user, admin);
}
```

### JDBC UserDetails

```java
@Bean
public UserDetailsService users(DataSource dataSource) {
    UserDetails user = User.builder()
        .username("user")
        .password("{noop}password")
        .roles("USER")
        .build();
    
    return new JdbcUserDetailsManager(dataSource);
}
```

---

## Autorización

### Roles y permisos

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filtro(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Público
                .requestMatchers("/", "/login", "/error").permitAll()
                // Solo ADMIN
                .requestMatchers("/admin/**").hasRole("ADMIN")
                // USER o ADMIN
                .requestMatchers("/usuario/**").hasAnyRole("USER", "ADMIN")
                // Cualquier autenticado
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/home", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );
        
        return http.build();
    }
}
```

---

## Security Filter Chain

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/publico/**").permitAll()
                .requestMatchers("/api/privado/**").authenticated()
                .anyRequest().permitAll()
            )
            .httpBasic(withDefaults());
        
        return http.build();
    }
}
```

---

## Con JWT

### Dependencias

```xml
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.11.5</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.11.5</version>
    <scope>runtime</scope>
</dependency>
```

### JwtUtil

```java
@Component
public class JwtUtil {
    
    @Value("${jwt.secret}")
    private String secret;
    
    public String generateToken(String username) {
        return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + 86400000))
            .signWith(SignatureAlgorithm.HS512, secret)
            .compact();
    }
    
    public String extractUsername(String token) {
        return Jwts.parserBuilder()
            .setSigningKey(secret)
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    }
    
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}
```

### JwtAuthenticationFilter

```java
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Autowired
    private UserDetailsService userDetailsService;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                   HttpServletResponse response, 
                                   FilterChain filterChain)
            throws ServletException, IOException {
        
        String authHeader = request.getHeader("Authorization");
        String token = authHeader != null ? authHeader.substring(7) : null;
        
        if (token != null) {
            String username = jwtUtil.extractUsername(token);
            
            if (username != null) {
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                
                if (jwtUtil.validateToken(token, userDetails)) {
                    UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        }
        
        filterChain.doFilter(request, response);
    }
}
```

---

## Ejemplo completo

### Entidad Usuario

```java
@Entity
public class Usuario {
    @Id
    @GeneratedValue
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    
    private String rol;  // ROLE_USER, ROLE_ADMIN
    
    // Getters y setters
}
```

### SecurityConfig

```java
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    
    private final UserDetailsService userDetailsService;
    private final JwtAuthenticationFilter jwtFilter;
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
            .httpBasic(withDefaults());
        
        return http.build();
    }
}
```

### Controlador Auth

```java
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    @Autowired
    private AuthenticationManager authManager;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(), request.getPassword()));
        
        String token = jwtUtil.generateToken(request.getUsername());
        
        return ResponseEntity.ok(new TokenResponse(token));
    }
}
```

---

## Resumen

- **Spring Security**: Framework de seguridad
- **Autenticación**: Verificar identidad
- **Autorización**: Verificar permisos
- **JWT**: Tokens para APIs stateless
- **BCrypt**: Encriptar contraseñas

---

## Siguiente Tema

Ahora harás el **[Proyecto Grande: API REST Completa](../06-proyecto-grande/README.md)**.
package com.tienda.servicio;
import com.tienda.modelo.*; import com.tienda.repositorio.*; import org.springframework.stereotype.Service; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.transaction.annotation.Transactional;
@Service public class UsuarioService {
 private final UsuarioRepository usuarios; private final RolRepository roles; private final PasswordEncoder encoder;
 public UsuarioService(UsuarioRepository u,RolRepository r,PasswordEncoder e){usuarios=u;roles=r;encoder=e;}
 // La contraseña nunca se almacena como texto plano.
 @Transactional public void guardar(Long id,String username,String nombre,String correo,String clave,String rol,boolean activo){
 Usuario u=id==null?new Usuario():usuarios.findById(id).orElseThrow();
 if(username.isBlank() || (id==null && clave.length()<8)) throw new IllegalArgumentException("Usuario y clave de al menos 8 caracteres requeridos");
 u.setUsername(username.trim());u.setNombre(nombre);u.setCorreo(correo);u.setActivo(activo);
 if(!clave.isBlank()){if(clave.length()<8)throw new IllegalArgumentException("Clave demasiado corta");u.setPassword(encoder.encode(clave));}
 u.getRoles().clear();u.getRoles().add(roles.findByRol(rol).orElseThrow());usuarios.save(u);
 }
}
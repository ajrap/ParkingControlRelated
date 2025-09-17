package com.api.parkingcontrolrelated.controllers;


import com.api.parkingcontrolrelated.exception.ResourceNotFoundException;
import com.api.parkingcontrolrelated.models.Role;
import com.api.parkingcontrolrelated.models.User;
import com.api.parkingcontrolrelated.repositories.RoleRepository;
import com.api.parkingcontrolrelated.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.module.ResolutionException;
import java.nio.file.ReadOnlyFileSystemException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;

@CrossOrigin(origins = "http://localhost:8081")
@RestController
@RequestMapping("/apiRole")
public class RoleController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/allRoles")
    public ResponseEntity<List<Role>> getAllRoles() {
        List<Role> roles = new ArrayList<Role>();

        roleRepository.findAll().forEach(roles::add);

        if (roles.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        return new ResponseEntity<>(roles, HttpStatus.OK);
    }

//    @GetMapping("/tutorials/{tutorialId}/tags")
//    public ResponseEntity<List<Tag>> getAllTagsByTutorialId(@PathVariable(value = "tutorialId") Long tutorialId) {
//        if (!tutorialRepository.existsById(tutorialId)) {
//            throw new ResourceNotFoundException("Not found Tutorial with id = " + tutorialId);
//        }
//


    @GetMapping("/users/{userId}/roles")
    public ResponseEntity<List<Role>> getAllRolesByUserId(@PathVariable("userId") UUID userId) throws ResourceNotFoundException {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("Not found role with id = " + userId);
        }

        List<Role> roles = roleRepository.findRolesByUsersId(userId);

        return new ResponseEntity<>(roles, HttpStatus.OK);
    }


    @GetMapping("/role/{roleId}")
    public ResponseEntity<Object> getRoleById(@PathVariable("roleId") UUID roleId) throws ResourceNotFoundException {

        Optional<Role> role = Optional.ofNullable(roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("")));

        return new ResponseEntity<>(role, HttpStatus.OK);
    }


    @GetMapping("/role/{roleId}/users")
    public ResponseEntity<List<User>> getAllUsersByRoleId(@PathVariable("roleId") UUID roleId) throws ResourceNotFoundException {

        if (!roleRepository.existsById(roleId)) {
            throw new ResourceNotFoundException("Not found user with id = " + roleId);
        }

        List<User> users = userRepository.findUsersByRolesId(roleId);

        return new ResponseEntity<>(users, HttpStatus.OK);
    }

//    @PostMapping("/tutorials/{tutorialId}/tags")
//    public ResponseEntity<Tag> addTag(@PathVariable(value = "tutorialId") Long tutorialId, @RequestBody Tag tagRequest) {
//        Tag tag = tutorialRepository.findById(tutorialId).map(tutorial -> {
//            long tagId = tagRequest.getId();
//
//            // tag is existed
//            if (tagId != 0L) {
//                Tag _tag = tagRepository.findById(tagId)
//                        .orElseThrow(() -> new ResourceNotFoundException("Not found Tag with id = " + tagId));
//                tutorial.addTag(_tag);
//                tutorialRepository.save(tutorial);
//                return _tag;
//            }
//
//            // add and create new Tag
//            tutorial.addTag(tagRequest);
//            return tagRepository.save(tagRequest);
//        }).orElseThrow(() -> new ResourceNotFoundException("Not found Tutorial with id = " + tutorialId));
//
//        return new ResponseEntity<>(tag, HttpStatus.CREATED);
//    }


//    Optional<Customer> optionalCustomer = this.findById(id);
//    Customer customer = optionalCustomer.orElseThrow(() -> new ResourceNotFoundException(""));


    //Adicionar uma role para um usuário existente
    @PostMapping("users/{userId}/roles")
    @Transactional
    public ResponseEntity<Role> addRole(@PathVariable("userId") UUID userId, @RequestBody Role roleRequest) throws ResourceNotFoundException {

        Optional<Role> role = Optional.ofNullable(userRepository.findById(userId).map(usuario -> {
            UUID roleId = roleRequest.getId();

            // acertar o post.
            // existe a situação de persistencia em duas situações
            //a primeira vc adiciona a role e relaciona, uma vez que a role nao existe
            //a segunda é vc desconsiderar adicionar a role, por ela já existir, e apenas relacionar essa role com o usuário novo.
            //do jeito que está, vai sempre violar a chave na tabela role, uma vez que ao final ele está adicionando uma role sempre.

            if (roleId != null) {

                Optional<Role> roleOptional = roleRepository.findById(roleId); //busco de fato o objeto role

                try {
                    Role _role = roleOptional.orElseThrow(() -> new ResourceNotFoundException("Role Not Found! Verify your Request Body!"));
                    usuario.addRole(_role); //adiciono a role ao usuário que também foi fornecido
                    userRepository.save(usuario);
                    return _role;
                } catch (ResourceNotFoundException e) {
                    throw new RuntimeException(e);
                }

            }

            usuario.addRole(roleRequest);
            return roleRepository.save(roleRequest);

        }).orElseThrow(() -> new ResourceNotFoundException("User Not Found!")));

        Role r = role.orElseThrow(() -> new ResourceNotFoundException("Erro desconhecido!"));
        return new ResponseEntity<>(r, HttpStatus.CREATED);

    }

    //Não vai funcionar pq temos um enum que possui os valores fixos, INCLUSIVE O HIBERNATE CRIA UMA CONSTRAINT QUE NÃO PERMITE ADICIONAR OUTRO TIPO
    @PutMapping("/roles/{roleId}")
    public ResponseEntity<Role> updateRole(@PathVariable("roleId") UUID roleId, @RequestBody Role roleRequest) throws ResourceNotFoundException {

        Optional<Role> roleOptional = roleRepository.findById(roleId);
        Role role = roleOptional.orElseThrow(() -> new ResourceNotFoundException("Role Not Found!"));

        role.setRoleName(roleRequest.getRoleName());
        return new ResponseEntity<>(roleRepository.save(role), HttpStatus.OK);
    }

    //Deletar uma role de um determinado usuário
    @DeleteMapping("/users/{userId}/roles/{roleId}")
    public ResponseEntity<HttpStatus> deleteRoleByUser(@PathVariable("userId") UUID userId, @PathVariable("roleId") UUID roleId) throws ResourceNotFoundException {

        Optional<User> userOptional = userRepository.findById(userId); //.orElseThrow(() -> new ResourceNotFoundException("User not found!"));
        Optional<Role> roleOptional = roleRepository.findById(roleId); //.orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        User user = userOptional.orElseThrow(() -> new ResourceNotFoundException("User not found!"));
        Role role = roleOptional.orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        //tem que validar se existe a determinada role para esse usuário.
        user.removeRole(role.getId());
        userRepository.save(user);

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

// Usando map
//        Optional<User> user = Optional.of(userRepository.findById(userId).map(usuario -> {
//
//            try {
//
//                Optional<Role> roleOptional = Optional.ofNullable(roleRepository.findById(roleId).orElseThrow(() -> new ResourceNotFoundException("Role not found!")));
//                usuario.removeRole(roleOptional.get().getId());
//
//                return userRepository.save(usuario);
//
//            } catch (ResourceNotFoundException e) {
//                throw new RuntimeException(e.getMessage());
//            }
//
//        })).orElseThrow(() -> new
//
//                ResourceNotFoundException("Usuário  " + userId + " not found!"));


    }

}



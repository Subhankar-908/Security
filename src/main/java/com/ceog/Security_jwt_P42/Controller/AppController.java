package com.ceog.Security_jwt_P42.Controller;

import com.ceog.Security_jwt_P42.Dto.UserRequestDto;
import com.ceog.Security_jwt_P42.Service.WebService;
import com.ceog.Security_jwt_P42.Util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AppController {
    @Autowired
    private WebService service;
    @Autowired
    private JwtUtil jwtUtil;



    //sign-in
    @PostMapping("/sign-in")
    public ResponseEntity<String> adduser(@RequestBody List<UserRequestDto> userRequestDto){
        service.addUser(userRequestDto);
        return ResponseEntity.ok(" Sign-in Successfully ");
    }


    //log-in
    @PostMapping("/Log-in")
    public ResponseEntity<String> loginMethod(@RequestParam String username,@RequestParam String password){
        if(service.verifyUser(username,password)){
            String token=jwtUtil.GenerateToken(username);
            return ResponseEntity.ok("User log-in Successfully And user Access Token is :"+token);
        }else{
            return ResponseEntity.ok("User not found");
        }

    }


    //secure api
    @GetMapping("/fund")
    public ResponseEntity<String> fandTransfer(@RequestHeader(value="Authorization",required = false)String AuthorizationHeader){
        if(jwtUtil.EditeValidToken(AuthorizationHeader)){

            return ResponseEntity.ok("funding sear successfully ");
        }
        else{
            return ResponseEntity.ok("Wrong username or password");
        }
    }

    //secure api
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteUser(@RequestHeader(value="Authorization",required = false)String AuthorizationHeader,@RequestParam String username,@RequestParam String roles){
//
        if(jwtUtil.EditeValidToken(AuthorizationHeader)){
            service.deleteUser(username, roles);
            return ResponseEntity.ok(" User deleted");
        }
        else{
            return ResponseEntity.ok("Wrong username or password");
        }
    }

    //secure api
    @GetMapping("/user")
    public ResponseEntity<String> user(@RequestHeader(value="Authorization",required = false)String AuthorizationHeader){
        if(jwtUtil.EditeValidToken(AuthorizationHeader)){

            return ResponseEntity.ok(" User Corner");
        }
        else{
            return ResponseEntity.ok("Wrong username or password");
        }

    }

    //secure api
    @GetMapping("/admin")
    public ResponseEntity<String> admin(@RequestHeader(value="Authorization",required = false)String AuthorizationHeader){
        if(jwtUtil.EditeValidToken(AuthorizationHeader)){

            return ResponseEntity.ok(" admin corner");
        }
        else{
            return ResponseEntity.ok("Wrong username or password");
        }

    }

    //local api
    @GetMapping("/about")
    public ResponseEntity<String> about(){
        return ResponseEntity.ok(" about Corner");
    }
}

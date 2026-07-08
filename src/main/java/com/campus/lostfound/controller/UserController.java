package com.campus.lostfound.controller;
import com.campus.lostfound.entity.User;
import com.campus.lostfound.service.UserService;
import com.campus.lostfound.util.JwtUtil;
import com.campus.lostfound.util.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private UserService userService;
    @Resource
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public Result<?> login(@RequestBody User loginUser){
        User user = userService.getOneByUsername(loginUser.getUsername());
        if(user == null || !user.getPassword().equals(loginUser.getPassword())){
            return Result.fail("账号或密码错误");
        }
        String token = jwtUtil.generateToken(user.getId().toString(),user.getRole());
        Map<String,Object> map = new HashMap<>();
        map.put("token",token);
        map.put("user",user);
        return Result.ok(map);
    }

    @PostMapping("/register")
    public Result<?> register(@RequestBody User registerUser){
        if(registerUser.getUsername() == null || registerUser.getUsername().trim().isEmpty()){
            return Result.fail("用户名不能为空");
        }
        if(registerUser.getPassword() == null || registerUser.getPassword().trim().isEmpty()){
            return Result.fail("密码不能为空");
        }
        User existUser = userService.getOneByUsername(registerUser.getUsername());
        if(existUser != null){
            return Result.fail("用户名已存在");
        }
        registerUser.setRole("student");
        userService.save(registerUser);
        return Result.ok();
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody User user){
        userService.save(user);
        return Result.ok();
    }

    @GetMapping("/page")
    public Result<IPage<User>> page(@RequestParam(defaultValue = "1") Long pageNum,
                                    @RequestParam(defaultValue = "10") Long pageSize){
        IPage<User> page = new Page<>(pageNum, pageSize);
        IPage<User> pageData = userService.page(page);
        return Result.ok(pageData);
    }

    @DeleteMapping("/del/{id}")
    public Result<?> del(@PathVariable Long id){
        userService.removeById(id);
        return Result.ok();
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody User user){
        userService.updateById(user);
        return Result.ok();
    }

    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id){
        User user = userService.getById(id);
        return Result.ok(user);
    }
}

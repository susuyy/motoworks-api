package com.ht.feignapi.auth.client;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ht.auth2.controller.TongLianUserController;
import com.ht.auth2.controller.UserGroupsController;
import com.ht.auth2.controller.UserMapGroupRoleController;
import com.ht.auth2.controller.UserMapRoleMenuController;
import com.ht.auth2.controller.UserMapUserGroupController;
import com.ht.auth2.controller.UserMenuController;
import com.ht.auth2.controller.UserRolesController;
import com.ht.auth2.controller.UserUsersController;
import com.ht.auth2.entity.*;
import com.ht.auth2.result.Result;

import com.ht.feignapi.appconstant.AppConstant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;


@Service
public class AuthClientService {

    @Autowired
    private UserUsersController userUsersController;

    @Autowired
    private UserGroupsController userGroupsController;

    @Autowired
    private UserMapGroupRoleController userMapGroupRoleController;

    @Autowired
    private UserMapRoleMenuController userMapRoleMenuController;

    @Autowired
    private UserMapUserGroupController userMapUserGroupController;

    @Autowired
    private UserMenuController userMenuController;

    @Autowired
    private UserRolesController userRolesController;

    @Autowired
    private TongLianUserController tongLianUserController;


    /**
     * auth2 用户信息
     * @param user
     * @return
     */
    public Result user(Principal user){
        return userUsersController.user(user);
    }

    /**
     * auth2 服务 登录
     */
    public Result login(LoginData loginData){
        return userUsersController.login(loginData);
    }

    /**
     * 微信用户登录 openid登录
     * @param loginData
     * @return
     */
    public Result loginOpenid( LoginData loginData){
        return userUsersController.loginOpenid(loginData);
    }

    /**
     * AUTH2 服务用户注册
     * @param userUsers
     */
    public RetServiceData register(UserUsers userUsers){
        return userUsersController.register(userUsers);
    }


    /**
     * 获取分组树形结构
     * @return
     * @param appCode
     */
    public List<UserGroupsTree> groupList(String appCode){
        return userGroupsController.groupList(appCode);
    }

    /**
     * 根据 账号查询 用户信息
     * @param account
     * @param appCode
     * @return
     */
    public UserUsers queryUserByAccount(String account, String appCode){
        return userUsersController.getUserByAccount(account,appCode);
    }

    /**
     * 添加分组
     * @param userGroups
     */
    public void addUserGroups(UserGroups userGroups){
        userGroupsController.add(userGroups);
    }

    /**
     * 添加分组 与 角色关联关系
     * @param userMapGroupRole
     */
    public void addUserMapGroupRole(UserMapGroupRole userMapGroupRole){
        userMapGroupRoleController.add(userMapGroupRole);
    }

    /**
     * 添加角色与菜单关联关系
     * @param userMapRoleMenu
     */
    public void createUserMapRoleMenu( UserMapRoleMenu userMapRoleMenu){
        userMapRoleMenuController.add(userMapRoleMenu);
    }

    /**
     * 添加用户与分组关联关系
     * @param userMapUserGroup
     */

    public void addUserGroup( UserMapUserGroup userMapUserGroup){
        userMapUserGroupController.mapUser(userMapUserGroup);
    }

    /**
     * 增加菜单
     * @param userMenu
     */
    public void addUserMenu( UserMenu userMenu){
        userMenuController.add(userMenu);
    }

    /**
     * 删除菜单
     * @param id
     */
    public void deleteMenuById( String id){
        userMenuController.delete(id);
    }

    /**
     * 新增角色
     * @param userRoles
     */
    public  void addUserRoles( UserRoles userRoles){
        userRolesController.add(userRoles);
    }

    /**
     * 根据id 删除角色
     * @param id
     */
    public void deleteRoleById(String id){
        userRolesController.deleteById(id);
    }

    /**
     * 查询所有角色列表
     * @return
     */
    public IPage getRoleList( SearchData searchData){
        return userRolesController.getRoleList(searchData);
    }

    /**
     * 查询菜单树形结构
     * @param appCode
     * @param userId
     * @param account
     * @return
     */
    public List<UserMenuTree> queryMenuTreeListByAppCode(String appCode, String userId , String account){
        return userMenuController.queryMenuTreeListByAppCode(appCode, userId, account);
    }

    /**
     * 根据条件 分页筛选分组列表
     * @param searchData
     * @return
     */
    public IPage getGroupList( SearchData searchData){
        return userGroupsController.getGroupList(searchData);
    }

    /**
     * 根据查询条件 分页筛选 菜单列表
     * @param searchData
     * @return
     */
    public IPage getMenuListBySearchData( SearchData searchData){
        return userMenuController.getMenuListBySearchData(searchData);
    }

    /**
     * 根据查询条件获取用户列表 筛选 分页
     * @param searchData
     * @return
     */
    public IPage<UserUsers> getUserListSearchData( SearchData searchData){
        return userUsersController.getUserListSearch(searchData);
    }

    /**
     * 修改用户数据
     * @param userUsers
     */
    public void updateUser( UserUsers userUsers){
        userUsersController.updateUser(userUsers);

        //校验是否删除日报统计

        if (AppConstant.IF_STAFF_FLAG_YES.equals(userUsers.getStatFlag())){

        }else if (AppConstant.IF_STAFF_FLAG_NO.equals(userUsers.getStatFlag())){

        }
    }

    /**
     * 根据id 查询用户信息
     * @param id
     * @return
     */
    public UserUsers getUserById(String id){
        return userUsersController.getUserById(id);
    }

    /**
     * 修改分组数据
     * @param userGroups
     */
    public void updateUserGroups( UserGroups userGroups){
        userGroupsController.updateUserGroups(userGroups);
    }

    /**
     * 根据id 查询分组信息
     * @param id
     * @return
     */
    public UserGroups getUserGroupsById(String id){
        return userGroupsController.getUserGroupsById(id);
    }

    /**
     * 更新 角色 信息
     * @param userRoles
     */
    public void updateUserRole( UserRoles userRoles){
        userRolesController.updateUserRole(userRoles);
    }

    /**
     * 根据id查询角色信息
     * @param id
     * @return
     */
    public UserRoles getUserRoleById( String id){
        return userRolesController.getUserRoleById(id);
    }

    /**
     * 修改 菜单数据
     * @param userMenu
     */
    public void updateMenu( UserMenu userMenu){
        userMenuController.updateMenu(userMenu);
    }

    /**
     * 根据id 查询菜单信息
     * @param id
     * @return
     */
    public UserMenu getMenuById( String id){
        return userMenuController.getMenuById(id);
    }

    /**
     * 分配 角色和菜单集 对应
     * @param addRoleMenuList
     * @return
     */
    public void addRoleMenuList(AddRoleMenuList addRoleMenuList){
        userMapRoleMenuController.addRoleMenuList(addRoleMenuList);
    }

    /**
     * 根据用户id 修改密码
     * @param userUsers
     */
    public void updatePasswordByUserId( UserUsers userUsers){
        userUsersController.updatePasswordByUserId(userUsers);
    }

    //以下通联接口

    /**
     * 根据用户id 修改密码 ()
     * @param userUsers
     */
    public void updatePasswordByUserIdTL( UserUsers userUsers){
        tongLianUserController.updatePasswordByUserId(userUsers);
    }

    /**
     * 根据用户id更新openid
     * @param userId
     * @param openid
     */
    public void updateOpenidById(Long userId, String openid){
        tongLianUserController.updateOpenidById(userId,openid);
    }

    /**
     * 更新或保存用户 数据
     * @param userUsers
     */
    public Long saveOrUpdateUser( UserUsers userUsers){
        return tongLianUserController.saveOrUpdateUser(userUsers);
    }

    /**
     * 根据openid修改用户密码
     * @param password
     * @param openid
     */
    public void updatePasswordByOpenid( String password, String openid){
        tongLianUserController.updatePasswordByOpenid(password,openid);
    }

    /**
     * 根据手机号修改密码
     * @param password
     * @param tel
     * @param appCode
     */
    public void updatePasswordByTel(String password, String tel,String appCode){
        tongLianUserController.updatePasswordByTel(password,tel,appCode);
    }

    /**
     * 根据openid查询用户信息
     * @param openid
     * @return
     */
    public UserUsers queryByOpenid(String openid){
        return tongLianUserController.queryByOpenid(openid);
    }

    /**
     * 根据手机号查询用户信息
     * @param phoneNum
     * @param appCode
     * @return
     */
    public UserUsers queryByTel( String phoneNum, String appCode){
        return tongLianUserController.queryByTel(phoneNum, appCode);
    }

    /**
     * 根据手机号查询用户信息
     * @param phoneNum
     * @param appCode
     * @return
     */
    public List<UserUsers> queryByTelList(String phoneNum, String appCode){
        return tongLianUserController.queryByTelList(phoneNum, appCode);
    }

    /**
     * 根据id 查询用户信息
     * @param id
     * @return
     */
    public UserUsers getUserByIdTL( String id){
        return tongLianUserController.getUserById(id);
    }

    /**
     * 修改用户数据通联用
     * @param userUsers
     */
    public void updateUserTL( UserUsers userUsers){
        tongLianUserController.updateUser(userUsers);
    }

    /**
     * 校验密码
     * @param userId 用户id
     * @param password 传入的密码
     */
    public Boolean checkPassword( Long userId,String password){
        return tongLianUserController.checkPassword(userId, password);
    }

}

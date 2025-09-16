package com.sajid.personal_finance_tracker.modal;

public class UserDTOMapper {
    public static UserDTO toDTO(UserEntity user){
        if (user == null) return null;
        return new UserDTO(
                user.getAge(),
                user.getName(),      // String -> name // int -> age
                user.getEmail(),     // String -> email
                user.getCurrency(),  // String -> currency
                user.getRoles()      // List<String> -> roles
        );
    }
}

package com.Test.Chan.DTO;


import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class MemberDTO {

    private Long id;

    @NotEmpty(message = "올바른 형식의 이메일을 입력해주세요.")
    private String email;

    @NotEmpty(message = "이름은 필수 입력 항목입니다.")
    private String name;

    @NotEmpty(message = "비밀번호를 입력해주세요.")
    private String pw;

}

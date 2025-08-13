package br.pucminas_accmanager.accountmanager;

import br.pucminas_accmanager.accountmanager.models.BasicInfo;
import br.pucminas_accmanager.accountmanager.models.User;
import br.pucminas_accmanager.accountmanager.models.dtos.BasicInfoDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.LoginDTO;
import br.pucminas_accmanager.accountmanager.models.dtos.UserCreateDTO;

public class TestUtils {

    private static final String EMAIL = "test@gmail.com";
    private static final String PASSWORD = "123456";

    /* User */

    public static User createUser(){
        return new User(
                createUserCreateDTO()
        );
    }

    public static UserCreateDTO createUserCreateDTO(){
        return new UserCreateDTO(
                "Test",
                EMAIL,
                PASSWORD,
                "test"
        );
    }

    /* BasicInfo */

    public static BasicInfo createBasicInfoWithoutUser(){
        return new BasicInfo();
    }

    public static BasicInfo createBasicInfoWithUser(){
        BasicInfo basicInfo = new BasicInfo();
        basicInfo.fillUsers(createBasicInfoDTOWithUser().user_creator());
        return basicInfo;
    }

    public static BasicInfoDTO createBasicInfoDTOWithUser(){
        return new BasicInfoDTO(createUser());
    }

    public static BasicInfoDTO createBasicInfoDTOWithoutUser(){
        return new BasicInfoDTO(null);
    }

    /* Login / Auth */

    public static LoginDTO createLoginDTO(){
        return new LoginDTO(EMAIL, PASSWORD);
    }
}

package br.pucminas_accmanager.accountmanager.factories;

import br.pucminas_accmanager.accountmanager.TestUtils;
import br.pucminas_accmanager.accountmanager.models.BasicInfo;
import br.pucminas_accmanager.accountmanager.models.dtos.BasicInfoDTO;
import br.pucminas_accmanager.accountmanager.repositories.BasicInfoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BasicInfoFactoryTest {

    @Mock
    private BasicInfoRepository repository;

    @InjectMocks
    private BasicInfoFactory factory;

    @Test
    void createBasicInfoWithUser(){

        BasicInfoDTO dto = TestUtils.createBasicInfoDTOWithUser();

        BasicInfo info_return = TestUtils.createBasicInfoWithUser();

        when(repository.save(any(BasicInfo.class))).thenReturn(info_return);

        BasicInfo info = factory.createObject(dto);

        assertNotNull(info);
    }


    @Test
    void createBasicInfoWithoutUser(){

        BasicInfoDTO dto = TestUtils.createBasicInfoDTOWithoutUser();

        BasicInfo info_return = TestUtils.createBasicInfoWithoutUser();

        when(repository.save(any(BasicInfo.class))).thenReturn(info_return);

        BasicInfo info = factory.createObject(dto);

        assertNotNull(info);
    }

}

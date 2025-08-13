package br.pucminas_accmanager.accountmanager.factories;

import br.pucminas_accmanager.accountmanager.models.BasicInfo;
import br.pucminas_accmanager.accountmanager.models.dtos.BasicInfoDTO;
import br.pucminas_accmanager.accountmanager.repositories.BasicInfoRepository;

public class BasicInfoFactory implements IFactory<BasicInfoDTO, BasicInfo> {

    private final BasicInfoRepository BASIC_INFO_REPOSITORY;

    public BasicInfoFactory(BasicInfoRepository basicInfoRepository){
        this.BASIC_INFO_REPOSITORY = basicInfoRepository;
    }

    @Override
    public BasicInfo createObject(BasicInfoDTO input) {

        BasicInfo basic_info = new BasicInfo();

        if(input.user_creator() != null) basic_info.fillUsers(input.user_creator());

        BASIC_INFO_REPOSITORY.save(basic_info);

        return basic_info;
    }
}

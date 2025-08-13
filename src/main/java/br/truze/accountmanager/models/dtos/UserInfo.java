package br.pucminas_accmanager.accountmanager.models.dtos;

import java.util.List;

public record UserInfo(
        String username,
        List<String> authorities
) {
}

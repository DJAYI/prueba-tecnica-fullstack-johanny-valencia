package com.johanny.valencia.sticker_prove_backend.features.empresas.config.di;

import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_id.QueryEmpresaById;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_nit.QueryEmpresaByNit;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresas_by_social_reason.QueryEmpresasBySocialReason;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmpresaDependencyInjection {

    @Bean
    QueryEmpresaById queryEmpresaById(
            IEmpresaRepository repository
    ) {
        return new QueryEmpresaById(repository);
    }

    @Bean
    QueryEmpresaByNit queryEmpresaByNit(
            IEmpresaRepository repository
    ) {
        return new QueryEmpresaByNit(repository);
    }

    @Bean
    QueryEmpresasBySocialReason queryEmpresaBySocialReason(
            IEmpresaRepository repository
    ) {
        return new QueryEmpresasBySocialReason(repository);
    }
}

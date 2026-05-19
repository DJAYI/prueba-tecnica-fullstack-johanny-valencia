package com.johanny.valencia.sticker_prove_backend.features.empleados.config.di;

import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.query_empleado_by_id.QueryEmpleadoById;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.query_empleados_by_empresa_id.QueryEmpleadosByEmpresaId;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado.RegisterNewEmpleado;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmpleadoDependencyInjection {
    @Bean
    public QueryEmpleadoById queryEmpleadoById(IEmpleadoRepository repository){
        return new QueryEmpleadoById(repository);
    }

    @Bean
    public QueryEmpleadosByEmpresaId queryEmpleadosByEmpresaId(IEmpleadoRepository repository){
        return new QueryEmpleadosByEmpresaId(repository);
    }

    @Bean
    public RegisterNewEmpleado registerNewEmpleado(IEmpleadoRepository repository){
        return new RegisterNewEmpleado(repository);
    }
}

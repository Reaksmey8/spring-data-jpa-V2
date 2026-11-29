package co.istad.reaksmey.ecommerce.features.auth;

import co.istad.reaksmey.ecommerce.features.auth.dto.RegisterRequest;
import co.istad.reaksmey.ecommerce.features.auth.dto.RegisterResponse;

public interface RegisterService {

    RegisterResponse register(RegisterRequest registerRequest);

}

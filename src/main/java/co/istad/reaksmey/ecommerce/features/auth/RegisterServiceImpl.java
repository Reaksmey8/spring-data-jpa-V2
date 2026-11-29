package co.istad.reaksmey.ecommerce.features.auth;

import co.istad.reaksmey.ecommerce.features.auth.dto.RegisterRequest;
import co.istad.reaksmey.ecommerce.features.auth.dto.RegisterResponse;
import co.istad.reaksmey.ecommerce.security.KeycloakProperties;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class RegisterServiceImpl implements RegisterService{

    private final Keycloak keycloak;
    private final KeycloakProperties keycloakProperties;

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {

        // Validation password and confirmPassword
        if (registerRequest.password() == null ||
                !registerRequest.password().equals(registerRequest.confirmPassword()))
        {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password do not match!!");
        }

        //TODO:
        // Create keycloak UserRepresentation
        UserRepresentation users = new UserRepresentation();
        users.setUsername(registerRequest.username());
        users.setEmail(registerRequest.email());
        users.setFirstName(registerRequest.firstName());
        users.setLastName(registerRequest.lastName());
        users.setEnabled(true);
        users.setEmailVerified(false);
        // prepare customized attribute (gender, biography)
        Map<String, List<String>> attribute  = new HashMap<>();
        attribute.put("gender", List.of(registerRequest.gender()));
        attribute.put("biography", List.of(registerRequest.biography()));
        attribute.put("phoneNumber", List.of(registerRequest.phoneNumber()));
        users.setAttributes(attribute);
        // set password
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(registerRequest.password());
        users.setCredentials(List.of(credential));
        // set realm -> UserResource
        UsersResource usersResource = keycloak
                .realm(keycloakProperties.getRealm())
                .users();
        // start saving into keycloak via API
        try (Response response = usersResource.create(users)) {
            log.info("Keycloak create status: {}", response.getStatus());

            if (response.getStatus() == HttpStatus.CREATED.value()){
                String path = response.getLocation().getPath();
                String userId = path.substring(path.lastIndexOf('/') + 1);

                UserRepresentation createUser = usersResource.get(userId).toRepresentation();
                log.info("Create User with ID: {}", createUser.getId());

                return RegisterResponse.builder()
                        .keycloakId(createUser.getId())
                        .username(createUser.getUsername())
                        .email(createUser.getEmail())
                        .firstName(createUser.getFirstName())
                        .lastName(createUser.getLastName())
                        .gender(createUser.firstAttribute("gender"))
                        .biography(createUser.firstAttribute("biography"))
                        .phoneNumber(createUser.firstAttribute("phoneNumber"))
                        .build();
            }

            // Keycloak did NOT return 201 Created! Extract error from Keycloak
            String errorDetail = response.readEntity(String.class);
            log.error("Failed to create user in Keycloak. Status: {}, Reason: {}, Body: {}",
                    response.getStatus(), response.getStatusInfo().getReasonPhrase(), errorDetail);

            if (response.getStatus() == HttpStatus.CONFLICT.value()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exists in Keycloak: " + errorDetail);
            }

            throw new ResponseStatusException(
                    HttpStatus.valueOf(response.getStatus()),
                    "Keycloak error (" + response.getStatus() + "): " + errorDetail
            );
        }
    }
}

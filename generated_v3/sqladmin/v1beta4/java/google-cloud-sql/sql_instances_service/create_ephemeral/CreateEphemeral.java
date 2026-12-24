// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.sql.v1beta4;

// [START sqladmin_v1beta4_sqlinstancesservice_ephemeral_create]
import com.google.cloud.sql.v1beta4.SqlInstancesCreateEphemeralCertRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SslCert;
import com.google.cloud.sql.v1beta4.SslCertsCreateEphemeralRequest;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.Base64;

public class CreateEphemeral {

  public static void main(String[] args) throws IOException, NoSuchAlgorithmException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    createEphemeral(projectId, instanceId);
  }

  /** Creates an ephemeral SSL certificate for a Cloud SQL instance. */
  public static void createEphemeral(String projectId, String instanceId)
      throws IOException, NoSuchAlgorithmException {
    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
    keyPairGenerator.initialize(2048);
    KeyPair keyPair = keyPairGenerator.generateKeyPair();
    String publicKeyPem =
        "-----BEGIN PUBLIC KEY-----\n"
            + Base64.getMimeEncoder(64, "\n".getBytes(StandardCharsets.UTF_8))
                .encodeToString(keyPair.getPublic().getEncoded())
            + "\n-----END PUBLIC KEY-----";

    // Initialize the client with HTTP/JSON transport and Application Default Credentials
    SqlInstancesServiceSettings settings = SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SslCertsCreateEphemeralRequest body =
          SslCertsCreateEphemeralRequest.newBuilder().setPublicKey(publicKeyPem).build();

      SqlInstancesCreateEphemeralCertRequest request =
          SqlInstancesCreateEphemeralCertRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      SslCert response = client.createEphemeral(request);
      System.out.println("Cert Serial Number: " + response.getCertSerialNumber());
      System.out.println("Common Name: " + response.getCommonName());
      System.out.println(
          "Create Time: "
              + Instant.ofEpochSecond(
                  response.getCreateTime().getSeconds(), response.getCreateTime().getNanos()));
      System.out.println(
          "Expiration Time: "
              + Instant.ofEpochSecond(
                  response.getExpirationTime().getSeconds(),
                  response.getExpirationTime().getNanos()));
      System.out.println("SHA1 Fingerprint: " + response.getSha1Fingerprint());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_ephemeral_create]
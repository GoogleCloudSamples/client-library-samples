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

package com.google.cloud.alloydb.v1;

// [START alloydb_v1_alloydbadmin_generate_client_certificate]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1.GenerateClientCertificateRequest;
import com.google.cloud.alloydb.v1.GenerateClientCertificateResponse;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class GenerateClientCertificate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    generateClientCertificate(projectId, locationId, clusterId);
  }

  /**
   * Generates a client certificate signed by the AlloyDB cluster CA.
   */
  public static void generateClientCertificate(
      String projectId, String locationId, String clusterId) throws Exception {
    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
    keyPairGenerator.initialize(2048);
    KeyPair keyPair = keyPairGenerator.generateKeyPair();
    String publicKeyPem =
        "-----BEGIN PUBLIC KEY-----\n"
            + Base64.getMimeEncoder(64, new byte[] {'\n'})
                .encodeToString(keyPair.getPublic().getEncoded())
            + "\n-----END PUBLIC KEY-----";

    try (AlloyDBAdminClient client =
        AlloyDBAdminClient.create(AlloyDBAdminSettings.newHttpJsonBuilder().build())) {
      String parent =
          String.format("projects/%s/locations/%s/clusters/%s", projectId, locationId, clusterId);

      GenerateClientCertificateRequest request =
          GenerateClientCertificateRequest.newBuilder()
              .setParent(parent)
              .setPublicKey(publicKeyPem)
              .build();

      GenerateClientCertificateResponse response = client.generateClientCertificate(request);
      System.out.println("CA Certificate: " + response.getCaCert());
      System.out.println(
          "PEM Certificate Chain Count: " + response.getPemCertificateChainCount());
    }
  }
}
// [END alloydb_v1_alloydbadmin_generate_client_certificate]
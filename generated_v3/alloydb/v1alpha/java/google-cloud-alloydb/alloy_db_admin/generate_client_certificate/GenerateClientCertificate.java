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

package com.google.cloud.alloydb.v1alpha;

// [START alloydb_v1alpha_alloydbadmin_generate_client_certificate]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.GenerateClientCertificateRequest;
import com.google.cloud.alloydb.v1alpha.GenerateClientCertificateResponse;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class GenerateClientCertificate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    generateClientCertificate(projectId, locationId, clusterId);
  }

  /** Generates a client certificate signed by the AlloyDB cluster CA. */
  public static void generateClientCertificate(
      String projectId, String locationId, String clusterId) throws Exception {
    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
    keyPairGenerator.initialize(2048);
    KeyPair keyPair = keyPairGenerator.generateKeyPair();
    String encodedPublicKey =
        Base64.getMimeEncoder(64, new byte[] {'\n'}).encodeToString(keyPair.getPublic().getEncoded());
    String publicKeyPem =
        "-----BEGIN PUBLIC KEY-----\n" + encodedPublicKey + "\n-----END PUBLIC KEY-----\n";

    // Initialize client that will be automatically closed at the end of the try block.
    try (AlloyDBAdminClient client =
        AlloyDBAdminClient.create(AlloyDBAdminSettings.newHttpJsonBuilder().build())) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();

      GenerateClientCertificateRequest request =
          GenerateClientCertificateRequest.newBuilder()
              .setParent(parent)
              .setPublicKey(publicKeyPem)
              .build();

      GenerateClientCertificateResponse response = client.generateClientCertificate(request);
      System.out.println("Client certificate generated successfully for cluster: " + parent);
      System.out.println("CA certificate: " + response.getCaCert());
      System.out.println("Certificate chain count: " + response.getPemCertificateChainCount());
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_generate_client_certificate]
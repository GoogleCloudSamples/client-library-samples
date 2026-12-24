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

package com.google.cloud.security.publicca.v1;

// [START publicca_v1_publiccertificateauthorityservice_externalaccountkey_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.security.publicca.v1.ExternalAccountKey;
import com.google.cloud.security.publicca.v1.PublicCertificateAuthorityServiceClient;
import java.io.IOException;

public class CreateExternalAccountKey {

  public static void main(String[] args) throws Exception {
    // The Public Certificate Authority service currently supports the 'global' location.
    String projectId = "example-project-id";
    String locationId = "global";
    createExternalAccountKey(projectId, locationId);
  }

  public static void createExternalAccountKey(String projectId, String locationId)
      throws Exception {
    try (PublicCertificateAuthorityServiceClient client =
        PublicCertificateAuthorityServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ExternalAccountKey externalAccountKey = ExternalAccountKey.newBuilder().build();

      ExternalAccountKey response = client.createExternalAccountKey(parent, externalAccountKey);
      System.out.println("Created external account key: " + response.getName());
      System.out.println("Key ID: " + response.getKeyId());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateExternalAccountKey request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Client creation failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END publicca_v1_publiccertificateauthorityservice_externalaccountkey_create]
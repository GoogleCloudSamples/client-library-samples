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

package com.google.cloud.iam.admin.v1;

// [START iam-admin_v1_iam_serviceaccountkey_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.GetServiceAccountKeyRequest;
import com.google.iam.admin.v1.ServiceAccountKey;
import com.google.iam.admin.v1.ServiceAccountPublicKeyType;
import java.io.IOException;

public class GetServiceAccountKey {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account-id";
    String keyId = "example-key-id";
    getServiceAccountKey(projectId, serviceAccountId, keyId);
  }

  public static void getServiceAccountKey(
      String projectId, String serviceAccountId, String keyId) throws Exception {
    try (IAMClient client = IAMClient.create()) {
      String name =
          String.format(
              "projects/%s/serviceAccounts/%s/keys/%s", projectId, serviceAccountId, keyId);
      ServiceAccountPublicKeyType publicKeyType = ServiceAccountPublicKeyType.TYPE_X509_PEM_FILE;

      GetServiceAccountKeyRequest request =
          GetServiceAccountKeyRequest.newBuilder()
              .setName(name)
              .setPublicKeyType(publicKeyType)
              .build();

      ServiceAccountKey key = client.getServiceAccountKey(request);
      System.out.println("Retrieved service account key: " + key.getName());
      System.out.println("Key algorithm: " + key.getKeyAlgorithm());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetServiceAccountKey request failed for key "
              + keyId
              + " of service account "
              + serviceAccountId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END iam-admin_v1_iam_serviceaccountkey_get]
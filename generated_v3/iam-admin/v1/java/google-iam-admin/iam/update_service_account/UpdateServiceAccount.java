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

// [START iam-admin_v1_iam_serviceaccount_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.ServiceAccount;
import java.io.IOException;

public class UpdateServiceAccount {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account@example-project-id.iam.gserviceaccount.com";
    updateServiceAccount(projectId, serviceAccountId);
  }

  public static void updateServiceAccount(String projectId, String serviceAccountId)
      throws IOException {
    try (IAMClient client = IAMClient.create()) {
      String name = String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId);
      ServiceAccount existingAccount = client.getServiceAccount(name);

      // Perform a read-modify-write operation to preserve existing fields and etag
      ServiceAccount serviceAccount =
          existingAccount.toBuilder()
              .setDisplayName("Updated Service Account Display Name")
              .build();

      ServiceAccount response = client.updateServiceAccount(serviceAccount);
      System.out.println("Updated service account: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateServiceAccount request failed for service account %s in project %s: %s",
              serviceAccountId, projectId, e.getMessage()));
    }
  }
}
// [END iam-admin_v1_iam_serviceaccount_update]
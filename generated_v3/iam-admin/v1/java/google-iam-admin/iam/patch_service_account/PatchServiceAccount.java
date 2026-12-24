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

// [START iam_admin_v1_iam_serviceaccount_patch]
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.PatchServiceAccountRequest;
import com.google.iam.admin.v1.ServiceAccount;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class PatchServiceAccount {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account-id";
    patchServiceAccount(projectId, serviceAccountId);
  }

  public static void patchServiceAccount(String projectId, String serviceAccountId)
      throws IOException {
    try (IAMClient client = IAMClient.create()) {
      // Define the updated service account metadata
      ServiceAccount serviceAccount =
          ServiceAccount.newBuilder()
              .setName(String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId))
              .setDescription("Updated service account description")
              .build();

      // Specify which fields to update
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      PatchServiceAccountRequest request =
          PatchServiceAccountRequest.newBuilder()
              .setServiceAccount(serviceAccount)
              .setUpdateMask(updateMask)
              .build();

      ServiceAccount response = client.patchServiceAccount(request);
      System.out.println("Updated service account: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END iam_admin_v1_iam_serviceaccount_patch]
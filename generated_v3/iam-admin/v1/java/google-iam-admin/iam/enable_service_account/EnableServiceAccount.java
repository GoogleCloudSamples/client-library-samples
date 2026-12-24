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

// [START iam-admin_v1_iam_enable_service_account]
package com.google.cloud.iam.admin.v1;

import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.EnableServiceAccountRequest;
import java.io.IOException;

public class EnableServiceAccount {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account-id";
    enableServiceAccount(projectId, serviceAccountId);
  }

  public static void enableServiceAccount(String projectId, String serviceAccountId)
      throws IOException {
    try (IAMClient client = IAMClient.create()) {
      // Construct the service account resource name required by the IAM API.
      String serviceAccountPath =
          String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId);

      EnableServiceAccountRequest request =
          EnableServiceAccountRequest.newBuilder()
              .setName(serviceAccountPath)
              .build();

      client.enableServiceAccount(request);
      System.out.printf("Enabled service account: %s%n", serviceAccountPath);
    }
  }
}
// [END iam-admin_v1_iam_enable_service_account]
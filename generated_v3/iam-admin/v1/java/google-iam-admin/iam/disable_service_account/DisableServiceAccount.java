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

// [START iam_admin_v1_iam_disable_service_account]
package com.google.cloud.iam.admin.v1;

import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.DisableServiceAccountRequest;
import java.io.IOException;

public class DisableServiceAccount {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account-id";
    disableServiceAccount(projectId, serviceAccountId);
  }

  public static void disableServiceAccount(String projectId, String serviceAccountId)
      throws IOException {
    // Initialize the client that sends requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (IAMClient client = IAMClient.create()) {
      // Construct the service account resource name.
      String name = String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId);

      DisableServiceAccountRequest request =
          DisableServiceAccountRequest.newBuilder().setName(name).build();

      client.disableServiceAccount(request);
      System.out.println("Disabled service account: " + name);
    }
  }
}
// [END iam_admin_v1_iam_disable_service_account]
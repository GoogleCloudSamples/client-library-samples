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

// [START iam-admin_v1_iam_serviceaccount_get]
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.ServiceAccount;
import java.io.IOException;

public class GetServiceAccount {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account-id";
    getServiceAccount(projectId, serviceAccountId);
  }

  public static void getServiceAccount(String projectId, String serviceAccountId)
      throws IOException {
    try (IAMClient client = IAMClient.create()) {
      // Format the service account resource name
      String name = String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId);

      // Retrieve the service account metadata
      ServiceAccount response = client.getServiceAccount(name);

      System.out.println("Service Account Name: " + response.getName());
      System.out.println("Email: " + response.getEmail());
      System.out.println("Display Name: " + response.getDisplayName());
      System.out.println("Unique ID: " + response.getUniqueId());
    }
  }
}
// [END iam-admin_v1_iam_serviceaccount_get]
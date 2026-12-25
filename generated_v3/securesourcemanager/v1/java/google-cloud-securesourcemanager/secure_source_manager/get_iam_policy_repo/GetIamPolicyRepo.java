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

package com.google.cloud.securesourcemanager.v1;

// [START securesourcemanager_v1_securesourcemanager_iampolicyrepo_get]
import com.google.cloud.securesourcemanager.v1.RepositoryName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import com.google.iam.v1.Binding;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;

public class GetIamPolicyRepo {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    getIamPolicyRepo(projectId, locationId, repositoryId);
  }

  /** Retrieves the IAM policy for a Secure Source Manager repository. */
  public static void getIamPolicyRepo(String projectId, String locationId, String repositoryId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String resource = RepositoryName.of(projectId, locationId, repositoryId).toString();

      GetIamPolicyRequest request = GetIamPolicyRequest.newBuilder()
          .setResource(resource)
          .build();

      Policy response = client.getIamPolicyRepo(request);

      System.out.printf("Repository IAM policy retrieved: %s%n", resource);
      for (Binding binding : response.getBindingsList()) {
        System.out.printf("Role: %s, Members: %s%n", binding.getRole(), binding.getMembersList());
      }
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_iampolicyrepo_get]
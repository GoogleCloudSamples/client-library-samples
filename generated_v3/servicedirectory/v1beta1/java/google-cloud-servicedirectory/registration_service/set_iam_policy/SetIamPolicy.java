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

package com.google.cloud.servicedirectory.v1beta1;

// [START servicedirectory_v1beta1_registrationservice_set_iam_policy]
import com.google.cloud.servicedirectory.v1beta1.RegistrationServiceClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.Policy;
import com.google.iam.v1.SetIamPolicyRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class SetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String namespaceId = "example-namespace_id";
    setIamPolicy(projectId, locationId, namespaceId);
  }

  public static void setIamPolicy(String projectId, String locationId, String namespaceId)
      throws Exception {
    try (RegistrationServiceClient client = RegistrationServiceClient.create()) {
      String resource =
          String.format(
              "projects/%s/locations/%s/namespaces/%s", projectId, locationId, namespaceId);

      // Define a binding assigning the viewer role to an identity
      Binding binding =
          Binding.newBuilder()
              .setRole("roles/servicedirectory.viewer")
              .addMembers(String.format("serviceAccount:%s@appspot.gserviceaccount.com", projectId))
              .build();

      Policy policy = Policy.newBuilder().addBindings(binding).build();

      // Limit the update operation to the bindings field
      FieldMask updateMask = FieldMask.newBuilder().addPaths("bindings").build();

      SetIamPolicyRequest request =
          SetIamPolicyRequest.newBuilder()
              .setResource(resource)
              .setPolicy(policy)
              .setUpdateMask(updateMask)
              .build();

      Policy response = client.setIamPolicy(request);
      System.out.println("Set IAM policy successfully for resource: " + resource);
      System.out.println("Updated policy version: " + response.getVersion());
    }
  }
}
// [END servicedirectory_v1beta1_registrationservice_set_iam_policy]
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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtableinstanceadmin_set_iam_policy]
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.Policy;
import java.io.IOException;

public class SetIamPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    setIamPolicy(projectId, instanceId);
  }

  public static void setIamPolicy(String projectId, String instanceId) throws Exception {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String resource = String.format("projects/%s/instances/%s", projectId, instanceId);

      // Retrieve the current policy to ensure the existing etag and bindings are preserved.
      Policy existingPolicy = client.getIamPolicy(resource);

      Binding binding =
          Binding.newBuilder()
              .setRole("roles/bigtable.reader")
              .addMembers(
                  String.format(
                      "serviceAccount:%s@appspot.gserviceaccount.com", projectId))
              .build();

      Policy policy =
          Policy.newBuilder()
              .mergeFrom(existingPolicy)
              .addBindings(binding)
              .build();

      Policy updatedPolicy = client.setIamPolicy(resource, policy);
      System.out.printf("Set IAM policy successfully for resource: %s%n", resource);
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_set_iam_policy]
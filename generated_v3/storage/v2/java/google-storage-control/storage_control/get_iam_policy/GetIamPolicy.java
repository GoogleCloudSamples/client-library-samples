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

package com.google.cloud.storage.v2;

// [START storage_v2_storagecontrol_iampolicy_get]
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import com.google.storage.control.v2.StorageControlClient;
import java.io.IOException;

public class GetIamPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String bucketId = "example-bucket-id";
    getIamPolicy(projectId, bucketId);
  }

  public static void getIamPolicy(String projectId, String bucketId) throws IOException {
    try (StorageControlClient client = StorageControlClient.create()) {
      String resource = String.format("projects/_/buckets/%s", bucketId);
      GetIamPolicyRequest request =
          GetIamPolicyRequest.newBuilder().setResource(resource).build();
      Policy policy = client.getIamPolicy(request);

      System.out.printf("IAM policy retrieved for resource: %s%n", resource);
      System.out.printf("Policy version: %d%n", policy.getVersion());
      System.out.printf("Number of bindings: %d%n", policy.getBindingsCount());
    }
  }
}
// [END storage_v2_storagecontrol_iampolicy_get]
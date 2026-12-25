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

// [START storage_v2_storagecontrol_test_iam_permissions]
import com.google.storage.control.v2.StorageControlClient;
import com.google.iam.v1.TestIamPermissionsRequest;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;

public class TestIamPermissions {

  public static void main(String[] args) throws IOException {
    String bucketId = "example-bucket-id";
    testIamPermissions(bucketId);
  }

  public static void testIamPermissions(String bucketId) throws IOException {
    try (StorageControlClient client = StorageControlClient.create()) {
      String permissions = "storage.buckets.get";
      String resource = "projects/_/buckets/" + bucketId;

      TestIamPermissionsRequest request =
          TestIamPermissionsRequest.newBuilder()
              .setResource(resource)
              .addPermissions(permissions)
              .addPermissions("storage.buckets.update")
              .build();

      TestIamPermissionsResponse response = client.testIamPermissions(request);
      System.out.println("Permissions granted: " + response.getPermissionsList());
    }
  }
}
// [END storage_v2_storagecontrol_test_iam_permissions]
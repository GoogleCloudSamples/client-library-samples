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

// [START securesourcemanager_v1_securesourcemanager_hook_update]
import com.google.cloud.securesourcemanager.v1.Hook;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import com.google.protobuf.FieldMask;

public class UpdateHook {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String hookId = "example-hook_id";
    updateHook(projectId, locationId, repositoryId, hookId);
  }

  /** Updates a Secure Source Manager webhook to disable traffic delivery. */
  public static void updateHook(
      String projectId, String locationId, String repositoryId, String hookId) throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newBuilder()
            .setEndpoint(
                String.format("securesourcemanager.%s.rep.googleapis.com:443", locationId))
            .build();

    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      Hook hook =
          Hook.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/repositories/%s/hooks/%s",
                      projectId, locationId, repositoryId, hookId))
              .setDisabled(true)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("disabled").build();

      Hook response = client.updateHookAsync(hook, updateMask).get();
      System.out.println("Hook Name: " + response.getName());
      System.out.println("UID: " + response.getUid());
      System.out.println("Create Time: " + response.getCreateTime());
      System.out.println("Disabled: " + response.getDisabled());
      System.out.println("Target URI: " + response.getTargetUri());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_hook_update]
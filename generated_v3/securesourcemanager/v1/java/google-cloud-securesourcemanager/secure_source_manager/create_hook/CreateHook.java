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

// [START securesourcemanager_v1_securesourcemanager_hook_create]
import com.google.cloud.securesourcemanager.v1.Hook;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.util.concurrent.TimeUnit;

public class CreateHook {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String projectId = "example-project_id";
    String repositoryId = "example-repository_id";
    String hookId = "example-hook_id";
    createHook(locationId, projectId, repositoryId, hookId);
  }

  /** Creates a webhook in a Secure Source Manager repository. */
  public static void createHook(
      String locationId, String projectId, String repositoryId, String hookId) throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s", projectId, locationId, repositoryId);
      Hook hook =
          Hook.newBuilder()
              .setTargetUri("https://example.com/webhook")
              .addEvents(Hook.HookEventType.PUSH)
              .build();

      Hook response = client.createHookAsync(parent, hook, hookId).get(5, TimeUnit.MINUTES);
      System.out.println("Created hook: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_hook_create]
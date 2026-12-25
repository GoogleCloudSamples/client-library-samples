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

// [START securesourcemanager_v1_securesourcemanager_hook_delete]
import com.google.cloud.securesourcemanager.v1.HookName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteHook {

  public static void main(String[] args) throws Exception {
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String hookId = "example-hook-id";
    String projectId = "example-project-id";
    deleteHook(locationId, repositoryId, hookId, projectId);
  }

  /** Deletes a hook from a Secure Source Manager repository. */
  public static void deleteHook(
      String locationId, String repositoryId, String hookId, String projectId) throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String name = HookName.of(projectId, locationId, repositoryId, hookId).toString();

      // DeleteHook is a long-running operation; wait for it to complete.
      client.deleteHookAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Deleted hook: " + name);
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_hook_delete]
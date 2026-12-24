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

// [START bigtable_v2_bigtableinstanceadmin_appprofile_create]
import com.google.bigtable.admin.v2.AppProfile;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import java.io.IOException;

public class CreateAppProfile {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String appProfileId = "example-app-profile-id";
    createAppProfile(projectId, instanceId, appProfileId);
  }

  public static void createAppProfile(String projectId, String instanceId, String appProfileId)
      throws IOException {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String parent = String.format("projects/%s/instances/%s", projectId, instanceId);
      AppProfile appProfile =
          AppProfile.newBuilder()
              .setDescription("Application profile configured for multi-cluster routing")
              .setMultiClusterRoutingUseAny(
                  AppProfile.MultiClusterRoutingUseAny.newBuilder().build())
              .build();

      AppProfile response = client.createAppProfile(parent, appProfileId, appProfile);
      System.out.println("Created app profile: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_appprofile_create]
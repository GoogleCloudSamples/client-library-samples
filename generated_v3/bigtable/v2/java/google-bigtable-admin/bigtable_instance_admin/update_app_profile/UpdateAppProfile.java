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

// [START bigtable_v2_bigtableinstanceadmin_appprofile_update]
import com.google.bigtable.admin.v2.AppProfile;
import com.google.bigtable.admin.v2.AppProfileName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateAppProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String appProfileId = "example-app-profile-id";
    updateAppProfile(projectId, instanceId, appProfileId);
  }

  /** Updates the description of an existing Bigtable app profile. */
  public static void updateAppProfile(String projectId, String instanceId, String appProfileId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      AppProfile appProfile =
          AppProfile.newBuilder()
              .setName(AppProfileName.of(projectId, instanceId, appProfileId).toString())
              .setDescription("Updated app profile description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Wait for the long-running operation to complete.
      AppProfile updatedProfile =
          client.updateAppProfileAsync(appProfile, updateMask).get(5, TimeUnit.MINUTES);

      System.out.printf("Updated app profile: %s%n", updatedProfile.getName());
      System.out.printf("Description: %s%n", updatedProfile.getDescription());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_appprofile_update]
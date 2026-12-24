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

// [START bigtable_v2_bigtableinstanceadmin_appprofile_get]
import com.google.bigtable.admin.v2.AppProfile;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminSettings;
import java.io.IOException;

public class GetAppProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String instanceId = "example-instance_id";
    String appProfileId = "example-app_profile_id";
    getAppProfile(projectId, instanceId, appProfileId);
  }

  public static void getAppProfile(String projectId, String instanceId, String appProfileId)
      throws Exception {
    BigtableInstanceAdminSettings settings =
        BigtableInstanceAdminSettings.newBuilder().setProjectId(projectId).build();
    try (BigtableInstanceAdminClient client = BigtableInstanceAdminClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/instances/%s/appProfiles/%s", projectId, instanceId, appProfileId);

      AppProfile appProfile = client.getBaseClient().getAppProfile(name);
      System.out.println("App profile name: " + appProfile.getName());
      System.out.println("Description: " + appProfile.getDescription());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_appprofile_get]
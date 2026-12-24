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

package com.google.cloud.migrationcenter.v1;

// [START migrationcenter_v1_migrationcenter_settings_update]
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateSettings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String preferenceSetId = "example-preference-set-id";
    updateSettings(projectId, locationId, preferenceSetId);
  }

  public static void updateSettings(String projectId, String locationId, String preferenceSetId)
      throws Exception {
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("preference_set").build();
      Settings settings =
          Settings.newBuilder()
              .setName(String.format("projects/%s/locations/%s/settings", projectId, locationId))
              .setPreferenceSet(
                  String.format(
                      "projects/%s/locations/%s/preferenceSets/%s",
                      projectId, locationId, preferenceSetId))
              .build();

      // Initiate the update and wait for the long-running operation to complete
      Settings response =
          client.updateSettingsAsync(settings, updateMask).get(2, TimeUnit.MINUTES);

      System.out.println("Updated settings: " + response.getName());
      System.out.println("Default preference set: " + response.getPreferenceSet());
    }
  }
}
// [END migrationcenter_v1_migrationcenter_settings_update]
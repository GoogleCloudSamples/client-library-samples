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

// [START migrationcenter_v1_migrationcenter_preferencesets_list]
import com.google.cloud.migrationcenter.v1.MigrationCenterClient;
import com.google.cloud.migrationcenter.v1.PreferenceSet;
import java.io.IOException;

public class ListPreferenceSets {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    listPreferenceSets(projectId, locationId);
  }

  public static void listPreferenceSets(String projectId, String locationId) throws Exception {
    // Initialize client that will be used to send requests.
    try (MigrationCenterClient client = MigrationCenterClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (PreferenceSet preferenceSet : client.listPreferenceSets(parent).iterateAll()) {
        System.out.printf("Preference set: %s%n", preferenceSet.getName());
      }
    }
  }
}
// [END migrationcenter_v1_migrationcenter_preferencesets_list]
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

package com.google.cloud.alloydb.v1alpha;

// [START alloydb_v1alpha_alloydbadmin_backups_list]
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.Backup;
import java.io.IOException;

public class ListBackups {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listBackups(projectId, locationId);
  }

  public static void listBackups(String projectId, String locationId) throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (Backup backup : client.listBackups(parent).iterateAll()) {
        System.out.println("Backup: " + backup.getName());
        System.out.println("State: " + backup.getState());
      }
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_backups_list]
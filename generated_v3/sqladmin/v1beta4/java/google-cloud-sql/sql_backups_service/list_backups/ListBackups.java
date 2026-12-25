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

package com.google.cloud.sqladmin.v1beta4;

// [START sqladmin_v1beta4_sqlbackupsservice_backups_list]
import com.google.cloud.sql.v1beta4.Backup;
import com.google.cloud.sql.v1beta4.SqlBackupsServiceClient;
import com.google.cloud.sql.v1beta4.SqlBackupsServiceSettings;
import java.io.IOException;

public class ListBackups {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listBackups(projectId);
  }

  // Lists Cloud SQL backups for the specified project.
  public static void listBackups(String projectId) throws IOException {
    SqlBackupsServiceSettings settings = SqlBackupsServiceSettings.newHttpJsonBuilder().build();
    try (SqlBackupsServiceClient client = SqlBackupsServiceClient.create(settings)) {
      String parent = String.format("projects/%s", projectId);

      boolean found = false;
      for (Backup backup : client.listBackups(parent).iterateAll()) {
        System.out.println("Backup name: " + backup.getName());
        found = true;
      }
      if (!found) {
        System.out.println("No backups found for project: " + projectId);
      }
    }
  }
}
// [END sqladmin_v1beta4_sqlbackupsservice_backups_list]
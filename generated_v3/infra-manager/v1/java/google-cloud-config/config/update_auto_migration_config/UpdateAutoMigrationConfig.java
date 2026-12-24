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

// [START infra-manager_v1_config_automigrationconfig_update]
import com.google.cloud.config.v1.AutoMigrationConfig;
import com.google.cloud.config.v1.ConfigClient;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateAutoMigrationConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    updateAutoMigrationConfig(projectId, locationId);
  }

  public static void updateAutoMigrationConfig(String projectId, String locationId)
      throws Exception {
    try (ConfigClient client = ConfigClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/autoMigrationConfig", projectId, locationId);
      AutoMigrationConfig autoMigrationConfig =
          AutoMigrationConfig.newBuilder()
              .setName(name)
              .setAutoMigrationEnabled(true)
              .build();
      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("auto_migration_enabled").build();

      // UpdateAutoMigrationConfig is a long-running operation; wait for it to complete.
      AutoMigrationConfig response =
          client
              .updateAutoMigrationConfigAsync(autoMigrationConfig, updateMask)
              .get(5, TimeUnit.MINUTES);

      System.out.printf("Updated AutoMigrationConfig: %s%n", response.getName());
      System.out.printf("Auto migration enabled: %s%n", response.getAutoMigrationEnabled());
    }
  }
}
// [END infra-manager_v1_config_automigrationconfig_update]
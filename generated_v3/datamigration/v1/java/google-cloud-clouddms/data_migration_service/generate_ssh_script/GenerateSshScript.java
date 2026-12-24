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

package com.google.cloud.datamigration.v1;

// [START datamigration_v1_datamigrationservice_generate_ssh_script]
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.GenerateSshScriptRequest;
import com.google.cloud.clouddms.v1.MigrationJobName;
import com.google.cloud.clouddms.v1.SshScript;
import com.google.cloud.clouddms.v1.VmSelectionConfig;

public class GenerateSshScript {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String migrationJobId = "example-migration-job-id";
    String vm = "example-vm";
    generateSshScript(projectId, locationId, migrationJobId, vm);
  }

  /** Generates a reverse SSH configuration script for a Database Migration Service migration job. */
  public static void generateSshScript(
      String projectId, String locationId, String migrationJobId, String vm) throws Exception {
    // Initialize the client that handles API interactions.
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      // Configure the zone where the bastion VM instance resides.
      VmSelectionConfig vmSelectionConfig =
          VmSelectionConfig.newBuilder().setVmZone(locationId + "-a").build();

      String migrationJob = MigrationJobName.of(projectId, locationId, migrationJobId).toString();

      GenerateSshScriptRequest request =
          GenerateSshScriptRequest.newBuilder()
              .setMigrationJob(migrationJob)
              .setVm(vm)
              .setVmSelectionConfig(vmSelectionConfig)
              .build();

      SshScript response = client.generateSshScript(request);
      String script = response.getScript();
      String firstLine = script.lines().findFirst().orElse("");
      System.out.println("Generated SSH Script First Line: " + firstLine);
      System.out.println("Generated SSH Script Length: " + script.length());
    }
  }
}
// [END datamigration_v1_datamigrationservice_generate_ssh_script]
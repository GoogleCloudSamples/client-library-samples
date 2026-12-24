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

// [START datamigration_v1_datamigrationservice_describe_database_entities]
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.DatabaseEntity;
import com.google.cloud.clouddms.v1.DescribeDatabaseEntitiesRequest;
import com.google.cloud.clouddms.v1.DescribeDatabaseEntitiesRequest.DBTreeType;

public class DescribeDatabaseEntities {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String conversionWorkspaceId = "example-conversion_workspace_id";
    describeDatabaseEntities(projectId, locationId, conversionWorkspaceId);
  }

  public static void describeDatabaseEntities(
      String projectId, String locationId, String conversionWorkspaceId) throws Exception {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      String conversionWorkspace =
          String.format(
              "projects/%s/locations/%s/conversionWorkspaces/%s",
              projectId, locationId, conversionWorkspaceId);
      DBTreeType tree = DBTreeType.SOURCE_TREE;

      DescribeDatabaseEntitiesRequest request =
          DescribeDatabaseEntitiesRequest.newBuilder()
              .setConversionWorkspace(conversionWorkspace)
              .setTree(tree)
              .build();

      int entityCount = 0;
      for (DatabaseEntity entity : client.describeDatabaseEntities(request).iterateAll()) {
        System.out.println("Database entity: " + entity.getShortName());
        entityCount++;
      }
      System.out.println(
          "Described "
              + entityCount
              + " database entities for conversion workspace: "
              + conversionWorkspace);
    }
  }
}
// [END datamigration_v1_datamigrationservice_describe_database_entities]
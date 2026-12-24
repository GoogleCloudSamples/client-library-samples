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

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_metadataservice_partition_create]
import com.google.cloud.dataplex.v1.EntityName;
import com.google.cloud.dataplex.v1.MetadataServiceClient;
import com.google.cloud.dataplex.v1.Partition;

public class CreatePartition {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String lakeId = "example-lake_id";
    String zoneId = "example-zone_id";
    String entityId = "example-entity_id";
    String projectId = "example-project_id";
    createPartition(locationId, lakeId, zoneId, entityId, projectId);
  }

  public static void createPartition(
      String locationId, String lakeId, String zoneId, String entityId, String projectId)
      throws Exception {
    try (MetadataServiceClient client = MetadataServiceClient.create()) {
      String parent =
          EntityName.of(projectId, locationId, lakeId, zoneId, entityId).toString();
      Partition partition =
          Partition.newBuilder()
              .addValues("2026-01-01")
              .setLocation("gs://example-bucket/path/to/partition")
              .build();

      Partition response = client.createPartition(parent, partition);
      System.out.println("Partition created: " + response.getName());
    }
  }
}
// [END dataplex_v1_metadataservice_partition_create]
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

// [START dataplex_v1_metadataservice_partition_get]
import com.google.cloud.dataplex.v1.MetadataServiceClient;
import com.google.cloud.dataplex.v1.Partition;
import com.google.cloud.dataplex.v1.PartitionName;

public class GetPartition {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String lakeId = "example-lake_id";
    String zoneId = "example-zone_id";
    String entityId = "example-entity_id";
    String partitionId = "example-partition_id";
    String projectId = "example-project_id";
    getPartition(locationId, lakeId, zoneId, entityId, partitionId, projectId);
  }

  public static void getPartition(
      String locationId,
      String lakeId,
      String zoneId,
      String entityId,
      String partitionId,
      String projectId)
      throws Exception {
    // Initialize client that will be closed when the try-with-resources block exits.
    try (MetadataServiceClient client = MetadataServiceClient.create()) {
      String name =
          PartitionName.of(projectId, locationId, lakeId, zoneId, entityId, partitionId)
              .toString();

      Partition partition = client.getPartition(name);

      System.out.println("Partition retrieved successfully: " + partition.getName());
      System.out.println("Partition location: " + partition.getLocation());
      System.out.println("Partition values: " + partition.getValuesList());
    }
  }
}
// [END dataplex_v1_metadataservice_partition_get]
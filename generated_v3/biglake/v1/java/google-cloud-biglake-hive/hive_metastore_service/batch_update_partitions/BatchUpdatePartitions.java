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

package com.google.cloud.biglake.hive.v1;

// [START biglake_v1_hivemetastoreservice_partitions_batchupdate]
import com.google.cloud.biglake.hive.v1.BatchUpdatePartitionsRequest;
import com.google.cloud.biglake.hive.v1.BatchUpdatePartitionsResponse;
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import com.google.cloud.biglake.hive.v1.Partition;
import com.google.cloud.biglake.hive.v1.UpdatePartitionRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class BatchUpdatePartitions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String tableId = "example-table-id";
    batchUpdatePartitions(projectId, catalogId, databaseId, tableId);
  }

  /** Updates partitions in a BigLake Hive table in a single batch request. */
  public static void batchUpdatePartitions(
      String projectId, String catalogId, String databaseId, String tableId) throws IOException {
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/catalogs/%s/databases/%s/tables/%s",
              projectId, catalogId, databaseId, tableId);

      // Define the partition update request with updated parameters and field mask.
      UpdatePartitionRequest updatePartitionRequest =
          UpdatePartitionRequest.newBuilder()
              .setPartition(
                  Partition.newBuilder()
                      .addValues("2025-01-01")
                      .putParameters("status", "updated")
                      .build())
              .setUpdateMask(FieldMask.newBuilder().addPaths("parameters").build())
              .build();

      List<UpdatePartitionRequest> requests = Collections.singletonList(updatePartitionRequest);

      BatchUpdatePartitionsRequest request =
          BatchUpdatePartitionsRequest.newBuilder()
              .setParent(parent)
              .addAllRequests(requests)
              .build();

      BatchUpdatePartitionsResponse response = client.batchUpdatePartitions(request);
      System.out.println("Batch updated " + response.getPartitionsCount() + " partition(s).");
      for (Partition partition : response.getPartitionsList()) {
        if (partition.hasCreateTime()) {
          System.out.println("Creation Date: " + partition.getCreateTime());
        }
        System.out.println("Parameters: " + partition.getParametersMap());
        System.out.println("Partition Values: " + partition.getValuesList());
      }
    }
  }
}
// [END biglake_v1_hivemetastoreservice_partitions_batchupdate]
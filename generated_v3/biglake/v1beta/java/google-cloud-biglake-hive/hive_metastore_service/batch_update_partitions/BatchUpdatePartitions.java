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

package com.google.cloud.biglake.v1beta;

// [START biglake_v1beta_hivemetastoreservice_partitions_batchupdate]
import com.google.cloud.biglake.hive.v1beta.BatchUpdatePartitionsRequest;
import com.google.cloud.biglake.hive.v1beta.BatchUpdatePartitionsResponse;
import com.google.cloud.biglake.hive.v1beta.HiveMetastoreServiceClient;
import com.google.cloud.biglake.hive.v1beta.Partition;
import com.google.cloud.biglake.hive.v1beta.UpdatePartitionRequest;
import com.google.protobuf.FieldMask;
import java.util.Collections;
import java.util.List;

public class BatchUpdatePartitions {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String tableId = "example-table-id";
    batchUpdatePartitions(projectId, catalogId, databaseId, tableId);
  }

  /** Updates partitions in a BigLake Hive table. */
  public static void batchUpdatePartitions(
      String projectId, String catalogId, String databaseId, String tableId) throws Exception {
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/catalogs/%s/databases/%s/tables/%s",
              projectId, catalogId, databaseId, tableId);

      Partition partition =
          Partition.newBuilder()
              .addValues("2025-01-01")
              .putParameters("updated", "true")
              .build();

      UpdatePartitionRequest updatePartitionRequest =
          UpdatePartitionRequest.newBuilder()
              .setPartition(partition)
              .setUpdateMask(FieldMask.newBuilder().addPaths("parameters").build())
              .build();

      List<UpdatePartitionRequest> requests = Collections.singletonList(updatePartitionRequest);

      BatchUpdatePartitionsRequest request =
          BatchUpdatePartitionsRequest.newBuilder()
              .setParent(parent)
              .addAllRequests(requests)
              .build();

      BatchUpdatePartitionsResponse response = client.batchUpdatePartitions(request);

      System.out.println("Batch updated " + response.getPartitionsCount() + " partition(s):");
      for (Partition updatedPartition : response.getPartitionsList()) {
        System.out.println("Partition values: " + updatedPartition.getValuesList());
      }
    }
  }
}
// [END biglake_v1beta_hivemetastoreservice_partitions_batchupdate]
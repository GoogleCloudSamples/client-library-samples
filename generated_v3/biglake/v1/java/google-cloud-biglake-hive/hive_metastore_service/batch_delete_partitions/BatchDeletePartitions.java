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

package com.google.cloud.biglake.v1;

// [START biglake_v1_hivemetastoreservice_partitions_batchdelete]
import com.google.cloud.biglake.hive.v1.BatchDeletePartitionsRequest;
import com.google.cloud.biglake.hive.v1.HiveMetastoreServiceClient;
import com.google.cloud.biglake.hive.v1.PartitionValues;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class BatchDeletePartitions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String catalogId = "example-catalog-id";
    String databaseId = "example-database-id";
    String tableId = "example-table-id";
    batchDeletePartitions(projectId, catalogId, databaseId, tableId);
  }

  /** Deletes partitions from a Hive table in BigLake. */
  public static void batchDeletePartitions(
      String projectId, String catalogId, String databaseId, String tableId) throws IOException {
    // Initialize the client.
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/catalogs/%s/databases/%s/tables/%s",
              projectId, catalogId, databaseId, tableId);

      // Define partition values matching target table partition keys.
      List<PartitionValues> partitionValues =
          Arrays.asList(PartitionValues.newBuilder().addValues("2025-01-01").build());

      BatchDeletePartitionsRequest request =
          BatchDeletePartitionsRequest.newBuilder()
              .setParent(parent)
              .addAllPartitionValues(partitionValues)
              .build();

      client.batchDeletePartitions(request);
      System.out.println("Partitions deleted successfully.");
    }
  }
}
// [END biglake_v1_hivemetastoreservice_partitions_batchdelete]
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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtabletableadmin_generate_consistency_token]
import com.google.bigtable.admin.v2.GenerateConsistencyTokenResponse;
import com.google.bigtable.admin.v2.TableName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminSettings;
import java.io.IOException;

public class GenerateConsistencyToken {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    generateConsistencyToken(projectId, instanceId, tableId);
  }

  public static void generateConsistencyToken(String projectId, String instanceId, String tableId)
      throws IOException {
    BigtableTableAdminSettings settings =
        BigtableTableAdminSettings.newBuilder()
            .setProjectId(projectId)
            .setInstanceId(instanceId)
            .build();
    try (BigtableTableAdminClient adminClient = BigtableTableAdminClient.create(settings)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      String name = TableName.of(projectId, instanceId, tableId).toString();
      GenerateConsistencyTokenResponse response = client.generateConsistencyToken(name);
      System.out.println("Generated consistency token: " + response.getConsistencyToken());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_generate_consistency_token]
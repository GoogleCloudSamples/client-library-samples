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

// [START biglake_v1beta_hivemetastoreservice_hivecatalog_update]
import com.google.cloud.biglake.hive.v1beta.HiveCatalog;
import com.google.cloud.biglake.hive.v1beta.HiveMetastoreServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateHiveCatalog {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String catalogId = "example-catalog-id";
    updateHiveCatalog(projectId, catalogId);
  }

  public static void updateHiveCatalog(String projectId, String catalogId) throws IOException {
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      HiveCatalog hiveCatalog =
          HiveCatalog.newBuilder()
              .setName(String.format("projects/%s/catalogs/%s", projectId, catalogId))
              .setDescription("Updated description for Hive catalog")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      HiveCatalog response = client.updateHiveCatalog(hiveCatalog, updateMask);
      System.out.println("Updated Hive catalog: " + response.getName());
    }
  }
}
// [END biglake_v1beta_hivemetastoreservice_hivecatalog_update]
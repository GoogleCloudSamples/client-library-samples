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

// [START biglake_v1beta_hivemetastoreservice_hivecatalogs_list]
import com.google.cloud.biglake.hive.v1beta.HiveCatalog;
import com.google.cloud.biglake.hive.v1beta.HiveMetastoreServiceClient;
import java.io.IOException;

public class ListHiveCatalogs {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listHiveCatalogs(projectId);
  }

  /** Lists Hive catalogs in the specified Google Cloud project. */
  public static void listHiveCatalogs(String projectId) throws IOException {
    try (HiveMetastoreServiceClient client = HiveMetastoreServiceClient.create()) {
      String parent = String.format("projects/%s", projectId);
      for (HiveCatalog hiveCatalog : client.listHiveCatalogs(parent).iterateAll()) {
        System.out.println("Hive catalog: " + hiveCatalog.getName());
      }
    }
  }
}
// [END biglake_v1beta_hivemetastoreservice_hivecatalogs_list]